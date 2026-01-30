package com.hanma.jingdong0313.aspect;

import com.hanma.jingdong0313.exception.LoginException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@Aspect
public class SellerAuthorizeAspect {

    @Autowired
    private HttpServletRequest request;
    @Autowired
    private RedisTemplate<String, String> redisTemplate; // 注入Redis模板


    @Pointcut("execution(* com.hanma.jingdong0313.controller.AddressController.*(..)) ||"+
              "execution(* com.hanma.jingdong0313.controller.SellMainController.*(..))"
              +"&& !execution(* com.hanma.jingdong0313.controller.LoginController.*(..))"
               )
    public void verify(){

    }
    @Before("verify()")
    public void before(){

        // 1. 初始化变量
        String token = null;
        Cookie[] cookies = request.getCookies();

        // 2. 从Cookie中获取token（先判空，避免NPE）
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                // 注意：这里的Cookie名称要和登录接口中设置的一致（admin_token）
                if ("admin_token".equals(cookie.getName())) {
                    token = cookie.getValue();
                    break; // 找到token后终止循环
                }
            }
        }

        // 3. 第一步校验：Cookie中无token → 未登录
        if (token == null || token.trim().isEmpty()) {
            throw new LoginException("账号未登录！");
        }

        // 4. 第二步校验：Redis中查询token是否存在（匹配登录时的key前缀）
        String redisKey = "admin:token:" + token;
        String username = redisTemplate.opsForValue().get(redisKey);

        // 4.1 Redis中无该token → 登录过期/无效
        if (username == null) {
            throw new LoginException("登录已过期，请重新登录！");
        }

    }
}
