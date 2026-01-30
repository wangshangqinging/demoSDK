package com.hanma.jingdong0313.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
/**
 * 微信的接收数据配置类
 * 1. @Configuration 本质是特殊的 @Component
 *    @Configuration 注解的源码中包含 @Component，因此：
 *    配置类会被 @ComponentScan 自动扫描到（无需额外标注 @Component）；
 *    配置类本身也会被注册为 Spring Bean。
 *
 * */
@Configuration
@Component
@ConfigurationProperties(prefix = "wechat")//和dev.yml中对应
@Data
public class WechatAccountConfig {

    //微信授权对象
    private String mpAppId;
    private String mpAppSecret;
    private String mpUserInfoUrl;

    //微信支付对象
    private String mchId;//商户id
    private String mchKey;//商户秘钥
    private String keyPath;//商户地址
    private String notifyUrl;//回调地址

    // 新增：退款回调地址（可选，也可在代码中基于notifyUrl拼接）
    private String refundNotifyUrl;
//      #微信授权
//    mpAppId: wx32b98899abc39751
//    mpAppSecret: da9b44f3ecf3b7b9b76626fd0c4bc928
//    mpUserInfoUrl: http://qiaomai.natapp4.cc/jingdong/wechat/userInfo
//    mchId: 1572824121
//       #微信支付
//    mchkey: c56d0e9a7ccec67b4ea131655038d604
//    keyPath: D:/wxpay/WXCertUtil/cert/apiclient_cert.p12
//    notifyUrl: http://qiaomai.natapp4.cc/jingdong/pay/notify

}
