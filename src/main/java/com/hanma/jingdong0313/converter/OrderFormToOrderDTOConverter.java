package com.hanma.jingdong0313.converter;

import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.pojo.OrderDetail;
import com.hanma.jingdong0313.pojo.dto.OrderDTO;
import com.hanma.jingdong0313.pojo.form.OrderForm;
import lombok.extern.slf4j.Slf4j;

/**
 * 订单转换器
 *
 * NOTE:JSONObject
 *  put(String key, Object value)：存值；
 *  getString(String key)：取字符串值；
 *  getInteger(String key)：取整数值；
 *  parseObject(String jsonStr)：解析 JSON 字符串；
 *  toJSONString()：转 JSON 字符串。
 *  <dependency>
 *             <groupId>com.alibaba</groupId>
 *             <artifactId>fastjson</artifactId>
 *             <version>2.0.6</version>
 *  </dependency>
 * */
@Slf4j
public class OrderFormToOrderDTOConverter {
    public static OrderDTO converter(OrderForm orderForm){
        OrderDTO orderDTO = new OrderDTO();
        orderDTO.setUserId(orderForm.getUser_id());
        orderDTO.setUserName(orderForm.getName());
        orderDTO.setUserPhone(orderForm.getPhone());
        orderDTO.setUserAddress(orderForm.getAddress());
        orderDTO.setUserOpenid(orderForm.getOpenid());
        orderDTO.setShopId(orderForm.getShop_id());
        orderDTO.setShopName(orderForm.getShop_name());
        // 解析Json 数据;
        orderDTO.setOrderDetailList(JSONObject.parseArray(orderForm.getProducts(), OrderDetail.class));
        return orderDTO;
    }
}
