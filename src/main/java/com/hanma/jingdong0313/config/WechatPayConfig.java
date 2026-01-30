package com.hanma.jingdong0313.config;

import cn.binarywang.wx.miniapp.api.WxMaXPayService;
import com.github.binarywang.wxpay.config.WxPayConfig;
import com.github.binarywang.wxpay.service.WxPayService;
import com.github.binarywang.wxpay.service.impl.WxPayServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * WxPayService不是我们项目中的类，是第三方类，我们要使用的话，需要bean注入到容器中才行，然后才可以在控制层使用
 * 这个是用给支付的
 * */
@Configuration
public class WechatPayConfig {

    @Autowired
    private WechatAccountConfig accountConfig;


    @Bean
    public WxPayService wxPayService(){
        WxPayService wxPayService=new WxPayServiceImpl();
        wxPayService.setConfig( wxPayConfig());
        return wxPayService;
    }
    public WxPayConfig wxPayConfig(){
        WxPayConfig wxPayConfig=new WxPayConfig();
        wxPayConfig.setAppId(accountConfig.getMpAppId());
        wxPayConfig.setMchId(accountConfig.getMchId());
        wxPayConfig.setMchKey(accountConfig.getMchKey());
        wxPayConfig.setKeyPath(accountConfig.getKeyPath());
        wxPayConfig.setNotifyUrl(accountConfig.getNotifyUrl());

        return wxPayConfig;
    }

}
