package com.hanma.jingdong0313.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
/**
 * 1.@ControllerAdvice:全局异常处理的核心注解，标记这个类是「全局异常处理器」，能捕获所有 Controller 层的异常
 * 2.指定该方法处理「哪种异常」—— 这里只处理 LoginException（自定义的登录异常）
 *
 *
 * */
@ControllerAdvice
@Slf4j
public class HeaderException {

    @ExceptionHandler(LoginException.class)
    public ModelAndView login(LoginException e){
        log.error(e.getMessage());
        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("login");
        return modelAndView;
    }
}
