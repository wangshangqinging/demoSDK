package com.hanma.jingdong0313.exception;

import com.hanma.jingdong0313.emums.ResultEnum;

/**
 * 需要继承RuntimeException，才能让事务产生回滚，直接继承Exception没有回滚
 */

public class SellException extends RuntimeException{
    private Integer code;

    public SellException(ResultEnum resultEnum) {
        super(resultEnum.getMessage());
        this.code = resultEnum.getCode();
    }

    //首先SellException下创建新的构造方法，如
    public SellException(Integer code,String message) {
        super(message);
        this.code = code;
    }
}
