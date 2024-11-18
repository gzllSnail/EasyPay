/*
 ******************************* Copyright (c)*********************************\
 **
 **                 (c) Copyright 2017, King, china
 **                          All Rights Reserved
 **
 **                              By(King)
 **
 **------------------------------------------------------------------------------
 */
package com.wing.pay.alipay;


import com.alipay.sdk.app.EnvUtils;
import com.wing.pay.easypay.base.IPayInfo;

/**
 * 文 件 名: AlipayInfoImpli
 * 创建日期: 2024/11/13 17:05
 * 描述 ：包含支付宝支付类型和支付信息
 */
public class AlipayInfoImpli implements IPayInfo {

    private EnvUtils.EnvEnum envEnum;

    private String orderInfo;

    public String getOrderInfo() {
        return orderInfo;
    }

    public void setOrderInfo(String orderInfo) {
        this.orderInfo = orderInfo;
    }

    public EnvUtils.EnvEnum getEnvEnum() {
        return envEnum;
    }

    public void setEnvEnum(EnvUtils.EnvEnum envEnum) {
        this.envEnum = envEnum;
    }
}
