package com.hanma.jingdong0313.exception;
/**
 * 自定义异常类
 * 订单列表
 *
 * */
public class OrderException extends RuntimeException{
    OrderException(){super();}
    public OrderException(String message) {
        super(message);
    }
}
