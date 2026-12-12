package com.itxinfei.social.pay.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 注册支付中心配置项。
 */
@Configuration
@EnableConfigurationProperties(TradeCenterProperties.class)
public class PayCenterConfig {
}
