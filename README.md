## 根据EasyPay进行版本升级-便捷易用的Android平台聚合支付框架

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](https://opensource.org/licenses/mit-license.php)
[原项目GitHub链接](https://github.com/kingofglory/EasyPay)
[原项目文档说明](https://github.com/kingofglory/EasyPay/blob/master/README.md)

## Vision (愿景)

EasyPay(易支付)集成并高度封装了Android平台的微信支付，支付宝支付以及银联支付。使用此库，开发者可以使用简单轻松方便的
Api 实现支付功能，大量节省集成配置时间。
成为 Android 平台最便捷易用的支付框架

## 改动-2024年10月20日

1. minSdk由14提升至21,targetSdk compileSdk由28提升至35
2. gradle版本由5.4.1提升至8.7,agp由3.2.1提升至8.6.1,jdk版本由1.8提升至17
3. 更新项目结构适配高版本gradle
4. 更新支付宝微信云闪付的jar至最新,更新混淆文件
5. 支付宝添加沙箱环境调起沙箱支付宝 alipayInfoImpli.setEnvEnum(EnvUtils.EnvEnum.SANDBOX);
6. 修复微信云闪付项目targetSdk超30引起的无法调起App问题

## 引用-2024年10月20日
```java
    //添加到全局引用库
    maven {
        credentials {
            username '5fa89b0618c17e7748e01db9'
            password '-B(beQV]m2Ia'
        }
        url 'https://packages.aliyun.com/63abf83b5d24b0d14de6363f/maven/2317867-snapshot-8x2xf4'
    }
        
    //添加到实际引用
    implementation 'com.wing.pay:easypay:1.0.1'
    implementation 'com.wing.pay:wechatpay:1.0.1'
    implementation 'com.wing.pay:unionpay:1.0.1'
    implementation 'com.wing.pay:alipay:1.0.1'
```


#### 微信支付（共两步）

##### 1）配置

在项目主App模块的build.gradle文件的android{}块->defaultConfig{}块中配置applicationId,具体如下：

```java
        manifestPlaceholders = [APPLICATION_ID: applicationId]
```

##### 2）api调用

``` java
    private void wxpay(){
        //实例化微信支付策略
        WXPay wxPay = WXPay.getInstance();
        //构造微信订单实体。一般都是由服务端直接返回。
        WXPayInfoImpli wxPayInfoImpli = new WXPayInfoImpli();
        wxPayInfoImpli.setTimestamp("");
        wxPayInfoImpli.setSign("");
        wxPayInfoImpli.setPrepayId("");
        wxPayInfoImpli.setPartnerid("");
        wxPayInfoImpli.setAppid("");
        wxPayInfoImpli.setNonceStr("");
        wxPayInfoImpli.setPackageValue("");
        //策略场景类调起支付方法开始支付，以及接收回调。
        EasyPay.pay(wxPay, this, wxPayInfoImpli, new IPayCallback() {
            @Override
            public void success() {
                toast("支付成功");
            }

            @Override
            public void failed(int code, String msg) {
                toast("支付失败");
            }

            @Override
            public void cancel() {
                toast("支付取消");
            }
        });
    }
```

微信支付到此结束

#### 支付宝支付（共一步）

``` java
    private void alipay(){
        //实例化支付宝支付策略
        AliPay aliPay = new AliPay();
        //构造支付宝订单实体。一般都是由服务端直接返回。
        AlipayInfoImpli alipayInfoImpli = new AlipayInfoImpli();
        alipayInfoImpli.setOrderInfo("填入信息");
        //测试时可以用SANDBOX,发布时用ONLINE
        alipayInfoImpli.setEnvEnum(EnvUtils.EnvEnum.SANDBOX);
        //策略场景类调起支付方法开始支付，以及接收回调。
        EasyPay.pay(aliPay, this, alipayInfoImpli, new IPayCallback() {
            @Override
            public void success() {
                toast("支付成功");
            }

            @Override
            public void failed(int code, String msg) {
                toast("支付失败");
            }

            @Override
            public void cancel() {
                toast("支付取消");
            }
        });
    }
```

支付宝支付到此结束

#### 银联支付（共一步）

``` java
    private void unionpay(){
        //实例化银联支付策略
        UnionPay unionPay = new UnionPay();
        //构造银联订单实体。一般都是由服务端直接返回。测试时可以用Mode.TEST,发布时用Mode.RELEASE。
        UnionPayInfoImpli unionPayInfoImpli = new UnionPayInfoImpli();
        unionPayInfoImpli.setTn("814144587819703061900");
        //测试时可以用Mode.TEST,发布时用Mode.RELEASE
        unionPayInfoImpli.setMode(Mode.TEST);
        //策略场景类调起支付方法开始支付，以及接收回调。
        EasyPay.pay(unionPay, this, unionPayInfoImpli, new IPayCallback() {
            @Override
            public void success() {
                toast("支付成功");
            }

            @Override
            public void failed(int code, String msg) {
                toast("支付失败");
            }

            @Override
            public void cancel() {
                toast("支付取消");
            }
        });
    }
```

银联支付到此结束

## License

	MIT License

	Copyright (c) 2024 gzllSnail

	Permission is hereby granted, free of charge, to any person obtaining 
    a copy of this software and associated documentation files (the “Software”), 
    to deal in the Software without restriction, including without limitation 
    the rights to use, copy, modify, merge, publish, distribute, sublicense, 
    and/or sell copies of the Software, and to permit persons to whom the 
    Software is furnished to do so, subject to the following conditions:

	The above copyright notice and this permission notice shall be 
    included in all copies or substantial portions of the Software.

	THE SOFTWARE IS PROVIDED “AS IS”, WITHOUT WARRANTY OF ANY KIND, 
    EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, 
    FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE 
    AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, 
    WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, 
    OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
