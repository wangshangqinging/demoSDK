package com.hanma.jingdong0313.service.impl;


import com.hanma.jingdong0313.converter.OrderToOrderDTOConverter;
import com.hanma.jingdong0313.emums.OrderStatusEnum;
import com.hanma.jingdong0313.emums.PayStatusEnum;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.pojo.Order;
import com.hanma.jingdong0313.pojo.OrderDetail;
import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.dto.CartDTO;
import com.hanma.jingdong0313.pojo.dto.OrderDTO;
import com.hanma.jingdong0313.repository.OrderDetailRepository;
import com.hanma.jingdong0313.repository.OrderRepository;
import com.hanma.jingdong0313.service.OrderService;
import com.hanma.jingdong0313.service.ProductService;
import com.hanma.jingdong0313.utils.KeyUtil;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private ProductService productService;

    // 订单状态常量（根据你的实际业务值调整！）
    private static final Integer ORDER_STATUS_UNPAID = 0;     // 未支付
    private static final Integer ORDER_STATUS_COMPLETED = 1; // 已完成
    private static final Integer PAY_STATUS_PAID = 1;        // 已支付
    private static final Integer PAY_STATUS_UNPAID = 0;      // 未支付

    private Boolean checkOrderOwner(String openid, String orderNo){
        Order order = orderRepository.findByOrderNo(orderNo);
        if(order == null){
            return false;
        }
        // 校验是否是自己的订单（忽略大小写）
        if(!order.getUserOpenid().equalsIgnoreCase(openid)){
            return false;
        }
        return true;
    }
    private OrderDTO converter(Order order){
        List<OrderDetail> orderDetailList =
                orderDetailRepository.findByOrderNo(order.getOrderNo());
        if(orderDetailList.isEmpty()){
            throw new SellException(ResultEnum.ORDERDETAIL_NOT_EXIST);
        }
        //组装orderDTO数据
        OrderDTO orderDTO = new OrderDTO();
        BeanUtils.copyProperties(order,orderDTO);
        orderDTO.setOrderDetailList(orderDetailList);
        return orderDTO;
    }

    @Override
    public List<OrderDetail> findByOrderNo(String orderNo) {
        return orderDetailRepository.findByOrderNo(orderNo);
    }

    @Override
    public OrderDTO findOne(String orderNo){
        //查询订单信息
        Order order = orderRepository.findByOrderNo(orderNo);
        if(order == null){
            throw new SellException(ResultEnum.ORDER_NOT_EXIST);
        }
        //查询订单详情，下面这段多次使用可以优化
        List<OrderDetail> orderDetailList =
                orderDetailRepository.findByOrderNo(order.getOrderNo());
        if(orderDetailList.isEmpty()){
            throw new SellException(ResultEnum.ORDERDETAIL_NOT_EXIST);
        }
        //组装orderDTO数据
        OrderDTO orderDTO = new OrderDTO();
        BeanUtils.copyProperties(order,orderDTO);
        orderDTO.setOrderDetailList(orderDetailList);
        return orderDTO;
    }

    @Override
    @Transactional
    public OrderDTO create(OrderDTO orderDTO) {
        //TODO这里需要跟你做userId和openId是否一致
        //设置订单号
        String orderNo = KeyUtil.getUniqueKey();
        //计算总价
        BigDecimal orderAmount = new BigDecimal(BigInteger.ZERO);
        for(OrderDetail orderDetail : orderDTO.getOrderDetailList()){
            //判断商品是否存在
            Product product = productService.findOne(orderDetail.getProductId());
            if(product == null){
                throw new SellException(ResultEnum.PRODUCT_NOT_EXIST);
            }
            //开始计算
            //java.math.BigInteger.multiply(BigInteger val) 返回一个BigInteger，其值是(this * val)
            orderAmount = product.getPrice().multiply(new BigDecimal(orderDetail.getQuantity())).add(orderAmount);
            //订单详情入库
            orderDetail.setDetailId(KeyUtil.getUniqueKey());
            orderDetail.setOrderNo(orderNo);
            BeanUtils.copyProperties(product,orderDetail);
            orderDetailRepository.save(orderDetail);
        }
        //保存订单入库
        Order order = new Order();
        BeanUtils.copyProperties(orderDTO,order);
        order.setOrderNo(orderNo);
        order.setOrderAmount(orderAmount);
        order.setOrderStatus(OrderStatusEnum.NEW.getCode());
        order.setPayStatus(PayStatusEnum.WAIT.getCode());
        orderRepository.save(order);
        //NOTE 减库存CartDTO
        List<CartDTO> cartDTOList = orderDTO.getOrderDetailList().stream()
                .map(e->new CartDTO(e.getProductId(),e.getQuantity())).collect(Collectors.toList());
        productService.decreaseStock(cartDTOList);
        //返回的结果需要补全
        BeanUtils.copyProperties(order,orderDTO);
        return orderDTO;
    }

    @Override
    public Page<OrderDTO> findList(String userOpenid, Pageable pageable) {
        Page<Order> orders = orderRepository.findByUserOpenid(userOpenid,pageable);
        //需要把orders 分页数据转换成orderDTO的数据
        List<OrderDTO> orderDTOS = orders.stream().map(e->
                converter(e)).collect(Collectors.toList());
        return new PageImpl<>(orderDTOS, pageable, orders.getTotalElements());
    }

    @Override
    @Transactional
    public OrderDTO cancel(String orderNo) {
        //NOTE查询订单是否存在,后期自己判断是否是当前用户的
        Order order = orderRepository.findByOrderNo(orderNo);
        if(order == null){
            throw new SellException(ResultEnum.ORDER_NOT_EXIST);
        }
        //判断订单状态
        if(!order.getOrderStatus().equals(OrderStatusEnum.NEW.getCode())){
            throw new SellException(ResultEnum.ORDER_STATUS_ERROR);
        }
        //修改订单状态
        order.setOrderStatus(OrderStatusEnum.CANCEL.getCode());
        Order updateResult = orderRepository.save(order);
        if(updateResult == null){
            throw new SellException(ResultEnum.ORDER_UPDATE_FAIL);
        }
        //返回库存
        OrderDTO orderDTO = converter(order);
        if(CollectionUtils.isEmpty(orderDTO.getOrderDetailList())){
            throw new SellException(ResultEnum.ORDER_DETAIL_EMPTY);
        }
        List<CartDTO> cartDTOList = orderDTO.getOrderDetailList().stream().map(e->new
                CartDTO(e.getProductId(),e.getQuantity())).collect(Collectors.toList());
        productService.increaseStock(cartDTOList);
        return orderDTO;
    }

    @Override
    @Transactional
    public OrderDTO finish(String orderNo) {
        //NOTE 查询订单是否存在，后期自己判断是否是当前用户的
        Order order = orderRepository.findByOrderNo(orderNo);
        if(order == null){
            throw new SellException(ResultEnum.ORDER_NOT_EXIST);
        }
        //判断订单状态
        if(!order.getOrderStatus().equals(OrderStatusEnum.FINISHED.getCode())){
            throw new SellException(ResultEnum.ORDER_STATUS_ERROR);
        }
        //修改订单状态
        order.setOrderStatus(OrderStatusEnum.SEND_YES.getCode());
        Order updateResult = orderRepository.save(order);
        if(updateResult == null){
            throw new SellException(ResultEnum.ORDER_UPDATE_FAIL);
        }
        return converter(order);
    }

    @Override
    @Transactional
    public OrderDTO paid(String orderNo) {
        //NOTE查询订单是否存在，后期自己判断是否是当前用户的
        Order order = orderRepository.findByOrderNo(orderNo);
        if(order == null){
            throw new SellException(ResultEnum.ORDER_NOT_EXIST);
        }
        //判断订单状态
        if(!order.getOrderStatus().equals(OrderStatusEnum.NEW.getCode())){
            throw new SellException(ResultEnum.ORDER_STATUS_ERROR);
        }
        //判断支付状态
        if(!order.getPayStatus().equals(PayStatusEnum.WAIT.getCode())){
            throw new SellException(ResultEnum.ORDER_PAY_STATUS_ERROR);
        }
        //修改订单状态
        order.setOrderStatus(OrderStatusEnum.FINISHED.getCode());
        order.setPayStatus(PayStatusEnum.SUCCESS.getCode());
        Order updateResult = orderRepository.save(order);
        if(updateResult == null){
            throw new SellException(ResultEnum.ORDER_UPDATE_FAIL);
        }
        return converter(order);
    }

    @Override
    public Page<OrderDTO> findAll(Pageable pageable) {
        Page<Order> orderPage = orderRepository.findAll(pageable);
        // 需要把 orderMasters 分页数据转换成orderDTO的数据, 高建立 OrderToOrderDTOConverter
        List<OrderDTO> orderDTOS = OrderToOrderDTOConverter.converter(orderPage.getContent());
        return new PageImpl<OrderDTO>(orderDTOS, pageable, orderPage.getTotalElements());
    }

    @Override
    public Page<Order> findAllList(Integer page, Integer size) {
        Page<Order> orderPage= orderRepository.findAll(PageRequest.of(page-1,size));

        return orderPage;
    }

    @Override
    public void deleteOrder(String orderNo) {
        // 1. 校验订单号非空（提前拦截空值）
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException(ResultEnum.ORDER_PARAMS_ERROR.getMessage());
        }

        // 2. 查询订单是否存在
        Order order = orderRepository.findByOrderNo(orderNo);
        if (order == null) {
            throw new IllegalArgumentException(ResultEnum.ORDER_NOT_EXIST.getMessage());
        }

        // 3. 核心调整：校验订单状态 + 支付状态（允许删除的场景）
        Integer orderStatus = order.getOrderStatus();
        Integer payStatus = order.getPayStatus();

        // 允许删除的条件：
        // 场景1：未支付（无论订单状态是否完成，只要未支付就可删）
        // 场景2：已支付 + 订单完成（已支付且完结的订单可删）
        boolean canDelete = (PAY_STATUS_UNPAID.equals(payStatus))
                || (PAY_STATUS_PAID.equals(payStatus) && ORDER_STATUS_COMPLETED.equals(orderStatus));

        if (!canDelete) {
            // 不满足删除条件则抛出状态错误异常
            throw new RuntimeException(ResultEnum.ORDER_STATUS_ERROR.getMessage());
        }

        // 4. 关联删除：先删订单详情，再删主订单
        long detailCount = orderDetailRepository.countByOrderNo(orderNo);
        if (detailCount == 0) {
            log.warn(ResultEnum.ORDER_DETAIL_EMPTY.getMessage() + "，订单号：{}", orderNo);
        }
        orderDetailRepository.deleteByOrderNo(orderNo); // 删除订单详情
        orderRepository.delete(order); // 删除主订单
    }

    @Override
    public List<Order> findByLikeOrderNo(String orderNo) {
        List<Order> order=orderRepository.findByOrderNoContaining(orderNo);
        return order;
    }

}
