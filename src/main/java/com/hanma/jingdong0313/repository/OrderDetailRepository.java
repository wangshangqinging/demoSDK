package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail,String> {

    /**
     * 用户端/服务端：
     * 根据订单号查询订单详情（对应下面的买的东西列表）
     * */
    List<OrderDetail> findByOrderNo(String orderNo);
    /**
     * 服务端：
     * 通过订单号查询订单详情数量
     *
     * */
    long  countByOrderNo(String orderNo);
    /**
     * 服务端：
     * 通过订单号删除对应订单详情
     *
     * */
    void deleteByOrderNo(String orderNo);
}

