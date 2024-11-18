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
package com.wing.pay.easypay.base;

import android.app.Activity;

import com.wing.pay.easypay.callback.IPayCallback;

/**
 * 文 件 名: IPayStrategy
 * 创建日期: 2024/11/13 16:53
 * 描述 ：统一支付接口。策略模式中统一算法接口。
 */
public interface IPayStrategy<T extends IPayInfo> {
    void pay(Activity activity, T payInfo, IPayCallback payCallback);
}
