package com.hanma.jingdong0313.service;


import com.hanma.jingdong0313.pojo.Order;
import com.hanma.jingdong0313.pojo.OrderDetail;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.pojo.dto.CartDTO;
import com.hanma.jingdong0313.pojo.dto.OrderDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


public interface OrderService {

    /**
     * 根据订单号查询所有详情
     *
     */
    public List<OrderDetail> findByOrderNo(String orderNo);
    /**
     * 根据订单号找到订单并且组装
     *
     * */
    OrderDTO findOne(String orderNo);
    /**
     * 创建订单
     * */
    OrderDTO create(OrderDTO orderDTO);
    /**
     * 查询个人订单列表
     * */
    Page<OrderDTO> findList(String userOpenid, Pageable pageable);
    /**
     * 取消订单
     * */
    OrderDTO cancel(String orderNo);
    /**
     * 完结订单
     * */
    OrderDTO finish(String orderNo);
    /**
     * 支付订单
     * */
    OrderDTO paid(String orderNo);
    /**
     * 服务端(旧)：
     * 获取所有用户订单
     * */
    Page<OrderDTO> findAll(Pageable pageable);
    /**
     * 服务端(新)：
     * 获取所有用户订单
     *
     * */
    public Page<Order> findAllList(Integer page, Integer size);

    /**
     * 服务端
     * 删除订单（仅允许删除未支付/已完成订单）
     * @param orderNo 订单号
     */
    public void deleteOrder(String orderNo);
    /**
     * 服务端：
     * 模糊查询
     *
     */
    List<Order> findByLikeOrderNo(String orderNo);



}
