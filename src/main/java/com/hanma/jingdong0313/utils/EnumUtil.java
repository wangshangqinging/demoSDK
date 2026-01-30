package com.hanma.jingdong0313.utils;

import com.hanma.jingdong0313.emums.CodeEnum;

/**
 * 订单支付状态枚举工具类
 *
 *
 * */
public class EnumUtil {
    /**
     * getEnumConstants 用于返回枚举常量数组，换句话说，可以说此方法用于返回此枚举类的元素。
     * 该数组包含由此Class 对象按其声明的顺序表示的枚举类的值。
     * 如果此Class 对象不表示枚举类型，则返回 null。
     * @param code
     * @param enumClass
     * @param <T>
     * @return
     */
    public static <T extends CodeEnum> T getByCode(Integer code, Class<T> enumClass){
        for (T each:enumClass.getEnumConstants()){
            if(code.equals(each.getCode())){
                return each;
            }
        }
        return null;
    }
}
