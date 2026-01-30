package com.hanma.jingdong0313.config;

import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.api.impl.WxMpServiceImpl;
import me.chanjar.weixin.mp.config.WxMpConfigStorage;
import me.chanjar.weixin.mp.config.impl.WxMpDefaultConfigImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * WxPayService不是我们项目中的类，是第三方类，我们要使用的话，需要bean注入到容器中才行，然后才可以在控制层使用
 * 这个是用给开发平台
 * */
@Configuration
public class WechatConfig {
    @Autowired  //按照类型匹配注入
    private WechatAccountConfig config;


    //注入三方类到IOC容器中，说明这个是微信开放平台依赖导入提供的类
    @Bean
    public WxMpService wxMpService(){
        WxMpService wxMpService=new WxMpServiceImpl();//创建一个实现类；本身就有
        wxMpService.setWxMpConfigStorage(wxMpConfigStorage());
        return wxMpService;
    };
    @Bean
    public WxMpConfigStorage wxMpConfigStorage(){
        WxMpDefaultConfigImpl wxMpDefaultConfig=new WxMpDefaultConfigImpl();
        wxMpDefaultConfig.setAppId(config.getMpAppId());
        wxMpDefaultConfig.setSecret(config.getMpAppSecret());
        return wxMpDefaultConfig;
    }
}
