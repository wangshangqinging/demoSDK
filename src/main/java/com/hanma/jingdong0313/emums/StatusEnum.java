package com.hanma.jingdong0313.emums;
/**
 *
 *
 * */
public enum StatusEnum {
    // NOTE 4.定义枚举；
    STATUS_NO(0,"审核"),
    STATUS_YES(1,"正常");
    // NOTE 1.定义变量；
    Integer code;
    String message;
    // NOTE 2.全参构造；
    StatusEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    // NOTE 3.拿到变量的get/set方法；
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
