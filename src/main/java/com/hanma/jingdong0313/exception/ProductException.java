package com.hanma.jingdong0313.exception;
/**
 * 自定义异常类
 * 产品
 *
 * */

public class ProductException extends RuntimeException{
    ProductException(){super();}

    public ProductException(String message) {
        super(message);
    }
}
