package com.hanma.jingdong0313.controller;

import com.hanma.jingdong0313.exception.LoginException;
import com.hanma.jingdong0313.pojo.Admin;
import com.hanma.jingdong0313.pojo.User;
import com.hanma.jingdong0313.service.AdminService;
import com.hanma.jingdong0313.service.UserService;
import com.hanma.jingdong0313.utils.SaltUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.TimeUnit;


/**
 * 登录
 *
 **/

@Controller
@Slf4j
public class LoginController {
    @Autowired
    private HttpServletRequest request;

    @Autowired
    private HttpServletResponse response;

    @Autowired
    private AdminService adminService;

    @Autowired
    private RedisTemplate<String, String> redisTemplate; // 注入Redis模板
    /**
     * 1. 处理 GET 请求：仅显示登录页面（无业务逻辑）
     */
    @GetMapping("login")
    public String showLoginPage() {
        // 直接返回登录页模板名，不做任何校验
        return "login";
    }
    /**
     * 2. 处理 GET 请求：仅显示注册页面（无业务逻辑）
     */
    @GetMapping("register")
    public String showRegisterPage() {
        return "register";
    }
    /**
     * 登录控制层接口
     *
     */

    @PostMapping("login")
    public String login(String username,String password){
        if (username==null){
            throw new LoginException("管理者账号不能为空！");
        }
        //1.根据用户名查密码
        Admin admin=adminService.findUserByName(username);
        if (admin==null){
            throw new LoginException("账号不存在！");
        }
        //2.对输入的密码进行md5加密，加密之后的数据与数据库中加密存储的数据进行对比
        //NOTE:采用「MD5 + 随机盐」的方式加密，保证密码不可逆且防彩虹表破解MD5：
        String salt = admin.getSalt(); // 关键：取出数据库中该用户的盐
        //3. 存入数据库（密码+盐都存）
        // 密码 + 盐 拼接后做MD5加密（核心修改点）
        String encryptPwd = DigestUtils.md5DigestAsHex((password + salt).getBytes());
        if (!encryptPwd.equals(admin.getPassword())) {
            throw new LoginException("密码不正确！");
        }

//        String s= DigestUtils.md5DigestAsHex(password.getBytes());
//        if (!s.equals(admin.getPassword())){
//            throw new LoginException("密码不正确！");
//        }

        // 3. 生成UUID作为token:JDK自带UUID
        String token = UUID.randomUUID().toString().replace("-", ""); // 去掉横线，更简洁

        // 4. 将token存入Redis：key=token，value=username，过期时间2小时
        redisTemplate.opsForValue().set(
                "admin:token:" + token, // Redis key（加前缀，避免冲突）
                username,               // Redis value（存储用户名，也可存adminId）
                2,                      // 过期时间数值
                TimeUnit.HOURS          // 过期时间单位（小时）
        );
        Cookie cookie=new Cookie("admin_token", token);
        cookie.setMaxAge(2 * 60 * 60); // 2小时=7200秒（和Redis一致）
        response.addCookie(cookie);

        return "redirect:"+ "/sell/admin";
    }
    /**
     * 注册控制层接口
     *
     */
    @PostMapping("register")
    public String register(String username, String password) {
        // 1. 基础参数校验（和登录接口校验逻辑对齐）
        if (username == null || username.trim().isEmpty()) {
            throw new LoginException("管理者账号不能为空！");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new LoginException("密码不能为空！");
        }
        // 可选：密码复杂度校验（增强安全性）
        if (password.length() < 6) {
            throw new LoginException("密码长度不能少于6位！");
        }

        // 2. 调用AdminService完成注册（核心：Service层已实现加盐加密+入库）
        adminService.registerAdmin(username, password);

        // 3. 注册成功后跳转登录页（和你的业务跳转逻辑一致）
        return "redirect:"+"/login";
    }

}
