package com.itxinfei.social.pay.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.social.service.pojo.PayOrder;

/**
 * 支付订单 Mapper（tb_pay_order 由 pay-service 独占）
 */
public interface PayOrderMapper extends BaseMapper<PayOrder> {
}