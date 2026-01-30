package com.hanma.jingdong0313.converter;

import com.hanma.jingdong0313.pojo.Order;
import com.hanma.jingdong0313.pojo.dto.OrderDTO;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 需要把orderMaster分页数据转换成orderDTO数据
 *
 * */
public class OrderToOrderDTOConverter {
    // 订单单数据
    public static OrderDTO converter(Order order){
        OrderDTO orderDTO = new OrderDTO();
        BeanUtils.copyProperties(order,orderDTO);
        return orderDTO;
    }
    // 订单集合
    //NOTE:
    //     .stream()：把普通集合转换成 Stream 流（Java 8 新增的流式处理工具），
    //     目的是用更简洁的方式遍历、处理集合中的元素，替代传统的 for/foreach 循环。
    //NOTE:
    //      .map()：Stream 流的核心方法之一，作用是 “转换” —— 把流中的每一个元素映射（转换）成另一个元素；
    //      e：是流中的每一个元素（比如这里是一个 Order 类型的订单对象，e 只是变量名，换成 order 更易读）；
    //      简化写法：map(this::converter)
    //NOTE:
    //      .collect(Collectors.toList())
    //      .collect()：Stream 流的 “终止操作”，作用是把处理完的流转换成最终的集合 / 数据结构；
    //       Collectors.toList()：指定收集结果的类型为 List，即把所有转换后的元素打包成一个新的 List 返回。
    public static List<OrderDTO> converter(List<Order> orders){
        return orders.stream().map(e-> converter(e)).collect(Collectors.toList());
    }
}
