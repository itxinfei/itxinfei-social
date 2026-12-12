package com.itxinfei.social.pay.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.itxinfei.social.pay.config.TradeCenterProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;

/**
 * 支付中心客户端：itxinfei-social 唯一的渠道入口。
 * <p>
 * 下单走 {@code /inner/native}（扫码），查单走
 * {@code /inner/tradings/findTradResultByTradingOrderNo}。
 * 内部接口失败时错误在响应头 {@code INNER_ERROR}（Base64 的 code|message）。
 */
@Slf4j
@Component
public class TradeCenterClient {

    private final TradeCenterProperties properties;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    public TradeCenterClient(TradeCenterProperties properties) {
        this.properties = properties;
        // Spring Boot 4 默认 Jackson 3，不再自动提供 ObjectMapper bean，这里自带一个实例
        this.objectMapper = new ObjectMapper();
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(Math.max(1, properties.getTimeoutSeconds())))
                .build();
    }

    /**
     * 扫码下单，返回支付中心响应（tradingOrderNo / qrCode / tradingChannel）。
     */
    public JsonNode createNative(long productOrderNo, BigDecimal amount, String memo) {
        ObjectNode body = objectMapper.createObjectNode();
        body.put("enterpriseId", properties.getEnterpriseId());
        body.put("productAppId", properties.getProductAppId());
        body.put("productOrderNo", productOrderNo);
        body.put("tradingChannel", properties.getChannel());
        body.put("tradingAmount", amount);
        body.put("memo", memo);
        body.put("changeChannel", false);

        String url = baseUrl() + "/inner/native";
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(Math.max(1, properties.getTimeoutSeconds())))
                .header("Content-Type", "application/json;charset=utf-8")
                .POST(HttpRequest.BodyPublishers.ofString(body.toString(), StandardCharsets.UTF_8))
                .build();
        return execute(request, url);
    }

    /**
     * 查询交易单状态：2 待付款 / 4 已付款 / 5 已取消，查询失败返回 -1。
     */
    public int queryTradingState(Long tradingOrderNo) {
        String url = baseUrl() + "/inner/tradings/findTradResultByTradingOrderNo?tradingOrderNo=" + tradingOrderNo;
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(Math.max(1, properties.getTimeoutSeconds())))
                .GET()
                .build();
        JsonNode result = execute(request, url);
        return result == null ? -1 : result.path("tradingState").asInt(-1);
    }

    private String baseUrl() {
        String base = properties.getBaseUrl();
        return base != null && base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
    }

    private JsonNode execute(HttpRequest request, String url) {
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                String detail = decodeInnerError(response.headers().firstValue("INNER_ERROR").orElse(null));
                String message = detail != null ? detail : response.body();
                log.error("支付中心调用失败 url={} status={} detail={}", url, response.statusCode(), message);
                throw new IllegalStateException("支付中心调用失败(" + response.statusCode() + ")：" + message);
            }
            return objectMapper.readTree(response.body());
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            log.error("支付中心请求异常 url={}", url, e);
            throw new IllegalStateException("支付中心请求异常：" + e.getMessage(), e);
        }
    }

    private String decodeInnerError(String header) {
        if (header == null || header.isEmpty()) {
            return null;
        }
        try {
            String decoded = new String(Base64.getDecoder().decode(header), StandardCharsets.UTF_8);
            int split = decoded.indexOf('|');
            return split >= 0 ? decoded.substring(split + 1) : decoded;
        } catch (IllegalArgumentException e) {
            log.warn("INNER_ERROR 头解析失败: {}", header);
            return null;
        }
    }
}
