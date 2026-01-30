package com.hanma.jingdong0313.exception;

import org.springframework.stereotype.Component;

/**
 * 自定义异常类
 * 店铺分类
 *
 * */
@Component
public class ShopCategoryException extends RuntimeException{

    ShopCategoryException(){super();}

    public ShopCategoryException(String message) {
        super(message);
    }
}
