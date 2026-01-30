package com.hanma.jingdong0313.exception;

import jdk.jshell.spi.ExecutionControl;
import org.springframework.stereotype.Component;

/**
 * 自定义异常类
 * 店铺列表
 *
 * */
@Component
public class ShopException extends RuntimeException {
    ShopException(){super();}

    public ShopException(String message) {
        super(message);
    }
}
