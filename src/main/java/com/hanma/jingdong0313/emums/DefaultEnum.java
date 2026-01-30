package com.hanma.jingdong0313.emums;
/**
 * 用户地址枚举类
 *
 * */
public enum DefaultEnum {
    DEFAULT_NO(0,"非默认"),
    DEFAULT_YES(1,"默认");

    Integer code;
    String message;

    DefaultEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
