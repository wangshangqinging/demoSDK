package com.hanma.jingdong0313.exception;

import org.springframework.stereotype.Component;

/**
 * 自定义异常类
 * 产品分类列表
 *
 * */
@Component
public class ProductCategoryException extends RuntimeException{
    ProductCategoryException(){super();}

    public ProductCategoryException(String message) {
        super(message);
    }
}
