package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.Order;
import com.hanma.jingdong0313.pojo.Shop;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,String> {
    /**
     * 服务端：
     * 根据订单号查询订单
     */
    Order findByOrOrderNo(String orderNo);

    /**
     * 用户端：
     * 根据订单号查询
     */
    Order findByOrderNo(String orderNo);
    /**
     * 用户端：
     * 根据openid查询分页
     */
    Page<Order> findByUserOpenid(String openid, Pageable pageable);

    /**
     * 服务端：
     * 模糊查询
     */
    List<Order> findByOrderNoContaining(String orderNo);
}
