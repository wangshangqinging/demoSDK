package com.hanma.jingdong0313.emums;
/**
 * 热门店铺状态枚举类
 *
 * */
public enum StateEnum {
    STATE_NO(0,"正常"),
    STATE_YES(1,"推荐")
    ;

    Integer code;
    String message;

    StateEnum(Integer code, String message) {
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
