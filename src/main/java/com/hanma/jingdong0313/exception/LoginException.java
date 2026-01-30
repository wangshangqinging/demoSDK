package com.hanma.jingdong0313.exception;

import org.springframework.stereotype.Component;
/**
 * 自定义异常类
 * 登录
 *
 * */
@Component
public class LoginException extends RuntimeException{

    LoginException(){
        super();
    }

    public LoginException(String message){
        super(message);
    }
}
