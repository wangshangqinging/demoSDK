package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.config.WechatAccountConfig;
import com.hanma.jingdong0313.domin.Result;
import com.hanma.jingdong0313.utils.ResultUtil;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.api.WxConsts;
import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
import me.chanjar.weixin.common.bean.oauth2.WxOAuth2AccessToken;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

import static javax.sound.sampled.AudioFileFormat.Type.AU;
/**
 * 微信授权类
 * 访问：http://hanma.natapp1.cc/jingdong/wechat/getCode?returnUrl=http://www.baidu.com
 * */
@Controller
@RequestMapping("wechat")
@Slf4j
public class WechatController {
    //配置路径
    @Autowired
    private WechatAccountConfig config;

    @Autowired
    private WxMpService wxMpService;

    @GetMapping("getCode")
    public String getCode(@RequestParam("returnUrl") String returnUrl) {
        // 仅新增：打印授权用的appid（核心！确认和支付appid是否一致）
        log.info("【授权核心参数】当前使用的appid = {}", config.getMpAppId());

        //  首先构造网页授权url，然后构成超链接让用户点击
        String url=config.getMpUserInfoUrl();
        String s=wxMpService.getOAuth2Service()
                .buildAuthorizationUrl(url, WxConsts.OAuth2Scope.SNSAPI_USERINFO, returnUrl);

        // 仅新增：打印最终授权URL里的appid（确认和配置一致）
        log.info("【授权URL】完整地址 = {}", s);
        return "redirect:"+s;

    }

    @GetMapping("userInfo")
    public String userInfo(String code,String state) throws WxErrorException {

        //给服务器code,获取用户的token(其中包含用户的openid等等)
        WxOAuth2AccessToken wxOAuth2AccessToken = wxMpService.getOAuth2Service().getAccessToken(code);
        String openId =wxOAuth2AccessToken.getOpenId();
        log.info("[微信网页授权] openid={}",openId);
        //有了token,我们就可以拉取用户的基本信息了
        WxOAuth2UserInfo wxMpUser = wxMpService.getOAuth2Service().getUserInfo(wxOAuth2AccessToken, null);

        System.out.println(wxMpUser);
        return "redirect:"+state+"?openid="+openId;
    }


}
