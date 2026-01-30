package com.hanma.jingdong0313.controller;

import com.hanma.jingdong0313.converter.OrderFormToOrderDTOConverter;
import com.hanma.jingdong0313.domin.Result;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.pojo.dto.OrderDTO;
import com.hanma.jingdong0313.pojo.form.OrderForm;
import com.hanma.jingdong0313.service.OrderService;
import com.hanma.jingdong0313.utils.ResultUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 买家订单控制层
 *
 * */
@RestController
@RequestMapping("/api/v1")
@Slf4j
public class BuyOrderController {
    @Autowired
    private OrderService orderService;

    /**
     * 用户端：
     * 创建订单
     */
    @PostMapping("/create")
    public Result<OrderDTO> create(@Validated OrderForm orderForm, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            log.error("[创建订单] 参数不正确，orderForm={}",orderForm);
            throw new SellException(ResultEnum.ORDER_PARAMS_ERROR.getCode(),bindingResult.getFieldError().getDefaultMessage());
        }
        OrderDTO orderDTO = OrderFormToOrderDTOConverter.converter(orderForm);
        if(CollectionUtils.isEmpty(orderDTO.getOrderDetailList())){
            log.error("[创建订单] 购物车不能为空");
            throw new SellException(ResultEnum.ORDER_CART_EMPTY);
        }
        OrderDTO result = orderService.create(orderDTO);
        return ResultUtil.success(result);
    }
    /**
     * 用户端：
     * 订单列表
     */
    @GetMapping("/orders")
    public Result<List<OrderDTO>> list(@RequestParam("openid") String openid,
                                       @RequestParam(value="page",defaultValue = "0") Integer page,
                                       @RequestParam(value="size",defaultValue = "10") Integer size){
        if(StringUtils.isEmpty(openid)){
            log.error("[查询订单列表] openid为空");
            throw new SellException(ResultEnum.ORDER_PARAMS_ERROR);
        }
        PageRequest request = PageRequest.of(page,size, Sort.by(Sort.Direction.DESC,"id"));
        Page<OrderDTO> orderDTOPage = orderService.findList(openid,request);
        return ResultUtil.success(orderDTOPage.getContent());
    }
    /**
     * 用户端：
     * 订单详情
     */
    @GetMapping("/detail")
    public Result<OrderDTO> detail(@RequestParam("orderNo") String orderNo){
        OrderDTO orderDTO = orderService.findOne(orderNo);
        return ResultUtil.success(orderDTO);
    }
    /**
     * 用户端：
     * 取消订单
     */
    @PostMapping("/cancel")
    public Result<OrderDTO> cancel(@RequestParam("orderNo") String orderNo){
        OrderDTO orderDTO = orderService.cancel(orderNo);
        return ResultUtil.success(orderDTO);
    }


}
