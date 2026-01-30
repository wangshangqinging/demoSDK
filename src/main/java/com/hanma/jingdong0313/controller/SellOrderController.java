package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.pojo.Order;
import com.hanma.jingdong0313.pojo.OrderDetail;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.dto.OrderDTO;
import com.hanma.jingdong0313.service.OrderService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.List;

/**
 * 卖家订单层
 *
 * */
@RestController
@RequestMapping("/order")
@Slf4j
public class SellOrderController {
    @Autowired
    private OrderService orderService;


    /**
     * 服务端：
     * 模糊查询(边输入边查找)
     */
    @GetMapping("findLike")
    public void findLike(String orderNo,HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");

        List<Order> byLikeName=orderService.findByLikeOrderNo(orderNo);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("code",200);
        jsonObject.put("msg",byLikeName);

        response.getWriter().write(jsonObject.toString());
    }
    /**
     * 服务端：
     * 根据订单号查询详情列表
     */
    @GetMapping("/detailList")
    public List<OrderDetail> detailList(@RequestParam String orderNo) {
        return orderService.findByOrderNo(orderNo);
    }

    /**
     * 订单删除接口：仅允许删除【未支付】/【已完成】订单
     * 全程复用ResultEnum枚举，保持全局返回码统一
     */
    @GetMapping("delete")
    public void delete(@RequestParam(required = false) String orderNo, HttpServletResponse response) throws IOException {
        // 统一响应格式
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            // 1. 校验订单号非空
            if (orderNo == null || orderNo.trim().isEmpty()) {
                throw new IllegalArgumentException(ResultEnum.ORDER_PARAMS_ERROR.getMessage());
            }

            // 2. 调用Service执行删除
            orderService.deleteOrder(orderNo);

            // 3. 删除成功
            jsonObject.put("code", ResultEnum.SUCCESS.getCode());
            jsonObject.put("msg", "订单删除成功！");
        } catch (IllegalArgumentException e) {
            // 参数错误/订单不存在（匹配枚举码）
            log.error("删除订单失败：{}", e.getMessage());
            jsonObject.put("code", getEnumCodeByMsg(e.getMessage()));
            jsonObject.put("msg", e.getMessage());
        } catch (RuntimeException e) {
            // 订单状态错误/支付状态错误（业务异常）
            log.error("删除订单失败：{}", e.getMessage());
            jsonObject.put("code", getEnumCodeByMsg(e.getMessage()));
            jsonObject.put("msg", e.getMessage() + "（仅允许删除未支付/已完成订单）");
        } catch (Exception e) {
            // 系统异常
            log.error("删除订单异常", e);
            jsonObject.put("code", ResultEnum.SYSTEM_ERROR.getCode());
            jsonObject.put("msg", ResultEnum.SYSTEM_ERROR.getMessage());
        }

        // 输出JSON响应
        response.getWriter().write(jsonObject.toString());
    }

    /**
     * 辅助方法：根据异常消息匹配ResultEnum的code
     */
    private Integer getEnumCodeByMsg(String msg) {
        for (ResultEnum enumItem : ResultEnum.values()) {
            if (enumItem.getMessage().equals(msg)) {
                return enumItem.getCode();
            }
        }
        // 未匹配到则返回通用参数错误码
        return ResultEnum.ORDER_PARAMS_ERROR.getCode();
    }




    @GetMapping("/listCE")
    public String list(){
        return "list";
    }
    /**
     * 所有用户订单（旧）
     *
     * */
    @GetMapping("/list")
    public ModelAndView list(@RequestParam(value = "page",defaultValue = "1") Integer page,
                             @RequestParam(value = "size",defaultValue = "10") Integer size){
        PageRequest request = PageRequest.of(page-1,size);
        Page<OrderDTO> orderDTOPage = orderService.findAll(request);
        ModelAndView mv = new ModelAndView();
        mv.addObject("orderDTOPage",orderDTOPage);
        mv.addObject("page",page); // 当前页
        mv.addObject("totalPage",orderDTOPage.getTotalPages()); // 总页数
        mv.setViewName("order");
        return mv;
    }
    /**
     * 订单取消（旧）
     *
     * */
    @GetMapping("/cancel")
    public ModelAndView cancel(@RequestParam("orderId") String orderId){
        ModelAndView mv = new ModelAndView();
        mv.addObject("url","/jingdong/seller/order/list");
        try{
            OrderDTO orderDTO = orderService.findOne(orderId);
            orderService.cancel(orderDTO.getOrderNo());
        } catch (Exception e){
            log.error("[卖家端取消订单] 发生异常{}",e);
            mv.addObject("msg",e.getMessage());
            mv.setViewName("common/error");
            return mv;
        }
        mv.addObject("msg", ResultEnum.ORDER_CANCEL_SUCCESS.getMessage());
        mv.setViewName("common/success");
        return mv;
    }
    /**
     * 订单详情(旧)
     * */
    @GetMapping("/detail")
    public ModelAndView detail(@RequestParam("orderNo") String orderNo){
        ModelAndView mv = new ModelAndView();
        mv.addObject("url","/jingdong/seller/order/list");
        OrderDTO orderDTO = new OrderDTO();
        try {
            orderDTO = orderService.findOne(orderNo);
        } catch (SellException e) {
            log.error("[卖家端查询订单详情] 发生异常{}",e);
            mv.addObject("msg",e.getMessage());
            mv.setViewName("common/error");
            return mv;
        }
        mv.addObject("orderDTO",orderDTO);
        mv.setViewName("order/detail");
        return mv;
    }
    /**
     * 订单完结（旧）
     * */
    @GetMapping("/finish")
    public ModelAndView finish(@RequestParam("orderNo") String orderNo){
        ModelAndView mv = new ModelAndView();
        mv.addObject("url","/jingdong/seller/order/list");
        try {
            OrderDTO orderDTO = orderService.findOne(orderNo);
            orderService.finish(orderDTO.getOrderNo());
        } catch (SellException e) {
            log.error("[卖家端完结订单] 发生异常{}",e);
            mv.addObject("msg",e.getMessage());
            mv.setViewName("common/error");
            return mv;
        }
        mv.addObject("msg",ResultEnum.ORDER_FINISH_SUCCESS.getMessage());
        mv.setViewName("common/success");
        return mv;
    }
}
