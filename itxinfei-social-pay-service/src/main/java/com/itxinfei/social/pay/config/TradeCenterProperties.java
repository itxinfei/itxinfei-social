package com.itxinfei.social.pay.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 支付中心（itxinfei-housekeeping-trade）配置。
 * <p>
 * itxinfei-social 不再直连微信/支付宝，渠道证书、验签、回调统一由支付中心维护。
 */
@Data
@ConfigurationProperties(prefix = "itxinfei-social.pay.trade-center")
public class TradeCenterProperties {

    /** 支付中心地址，例如 http://127.0.0.1:11505/trade */
    private String baseUrl = "http://127.0.0.1:11505/trade";

    /** 业务应用标识，支付中心按此归集订单来源 */
    private String productAppId = "itxinfei-social.app";

    /**
     * 收单渠道：MOCK（本地联调，不需要真实商户凭据）/ ALI_PAY / WECHAT_PAY。
     * 上线切真实渠道只需改这一项，再加对应 enterpriseId。
     */
    private String channel = "MOCK";

    /** 支付中心的商户标识，必须与该 channel 在 pay_channel 表的 enterprise_id 一致 */
    private Long enterpriseId = 1000002L;

    /** 调用超时，秒 */
    private int timeoutSeconds = 15;
}
