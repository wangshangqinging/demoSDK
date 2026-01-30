package com.hanma.jingdong0313.emums;
/**
 * 订单支付状态枚举类
 *
 * */
public enum OrderStatusEnum implements CodeEnum{
    NEW(0,"未支付"),
    FINISHED(1,"已支付"),
    CANCEL(2,"已取消"),
    SEND_NO(3,"未发货"),
    SEND_YES(4,"已发货"),
    ;

    private Integer code;
    private String message;

    OrderStatusEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
