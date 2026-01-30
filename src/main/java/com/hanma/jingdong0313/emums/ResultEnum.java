package com.hanma.jingdong0313.emums;
/**
 * 全局：对返回需求API,方便对错误信息的处理；
 * */

public enum ResultEnum {
    // 通用成功
    SUCCESS(200, "操作成功"),
    // 系统异常
    SYSTEM_ERROR(500, "服务器内部错误，请稍后重试！"),
    //订单
    ORDER_FINISH_SUCCESS(70,"订单完结成功"),
    ORDER_CANCEL_SUCCESS(69,"订单取消成功"),
    ORDER_OWNER_ERROR(68,"订单不属于当前用户"),
    ORDER_PARAMS_ERROR(60,"订单参数错误"),
    ORDER_CART_EMPTY(67,"订单购物车为空"),
    ORDER_STATUS_ERROR(63,"订单状态不正确"),
    ORDER_UPDATE_FAIL(64,"订单更新失败"),
    ORDER_DETAIL_EMPTY(65,"订单详情为空"),
    ORDER_PAY_STATUS_ERROR(66,"订单支付状态不正确"),
    ORDER_NOT_EXIST(61,"订单不存在"),
    ORDERDETAIL_NOT_EXIST(62,"订单详情不存在"),
    //库存
    PRODUCT_STOCK_ERROR(22,"更新库存错误"),
    //地址
    ADDRESS_EXISIT(50,"地址不存在"),
    ADDRESS_PARAMS_ERROR(52,"地址参数错误"),
    ADDRESS_ADD_ERROR(52,"地址添加失败"),
    ADDRESS_UPDATE_ERROR(53,"地址更新失败"),
    ADDRESS_USER_ERROR(54,"非法操作"),
    //用户登录
    USER_PARAMS_ERROR(31,"用户参数错误"),
    USER_PASSW0RD_DISCORDANT(32,"密码不一致"),
    USER_EXIST_YES(33,"该用户已经存在"),
    USER_REGISTER_ERROR(34,"用户注册失败"),
    USER_REQUEST_ERROR(35,"用户请求不合法"),
    USER_PASSWORD_ERROR(36,"用户密码不正确"),
    USER_EXIST_NO(37,"该用户不存在"),
    //商品
    PRODUCT_NOT_EXIST(21,"商品不存在"),
    PRODUCTCATEGORY_NOT_EXIST(20,"商品分类不存在"),
    //商铺
    //SHOP
    SHOPCATEGORY_NOT_EXIST(10,"店铺分类不存在"),
    SHOP_NOT_EXIST(11,"店铺不存在");

    private Integer code;
    private String message;

    ResultEnum(Integer code, String message) {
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
