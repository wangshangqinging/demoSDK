package com.hanma.jingdong0313.controller;

import com.github.binarywang.wxpay.bean.notify.WxPayNotifyResponse;
import com.github.binarywang.wxpay.bean.notify.WxPayOrderNotifyResult;
import com.github.binarywang.wxpay.bean.request.BaseWxPayRequest;
import com.github.binarywang.wxpay.bean.request.WxPayRefundRequest;
import com.github.binarywang.wxpay.bean.request.WxPayUnifiedOrderRequest;
import com.github.binarywang.wxpay.bean.result.BaseWxPayResult;
import com.github.binarywang.wxpay.bean.result.WxPayRefundResult;
import com.github.binarywang.wxpay.constant.WxPayConstants;
import com.github.binarywang.wxpay.service.WxPayService;
import com.hanma.jingdong0313.pojo.dto.OrderDTO;
import com.hanma.jingdong0313.service.OrderService;
import com.hanma.jingdong0313.utils.IPUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
/**
 * 微信支付类
 * 访问地址(注意订单号每次需要变一下<订单与订单详情都需要变>)：http://hanma.natapp1.cc/jingdong/pay/create?orderNo=1628750413478755111
 * */
@Controller
@RequestMapping("pay")
@Slf4j
public class WechatPayController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private WxPayService wxPayService;
    /**
     * 调取统一下单接口
     * 注意：微信授权的时候需要拿到用户的 openId会放在用户表里面，我们去构建订单的时候，会一起放到订单里面
     *      用于支付，需要和发起支付的openid一致，不然不能支付！
     *
     * */
    @GetMapping("create")
    public ModelAndView create(String orderNo, HttpServletRequest request){

        ModelAndView modelAndView=new ModelAndView();


        try {
            //NOTE 订单详情极其订单
            OrderDTO orderDTO=orderService.findOne(orderNo);
            //NOTE 微信请求
            WxPayUnifiedOrderRequest orderRequest = new WxPayUnifiedOrderRequest();
            orderRequest.setBody(orderDTO.getShopName());
            orderRequest.setOutTradeNo(orderDTO.getOrderNo());
            orderRequest.setTotalFee(BaseWxPayRequest.yuanToFen(orderDTO.getOrderAmount().toString()));//元转成分
            //NOTE  ip地址放错位置了，ip放在了openid上面了
            orderRequest.setOpenid(orderDTO.getUserOpenid());
            orderRequest.setSpbillCreateIp(IPUtils.getIpAddr(request));
            //NOTE 请求类型
            orderRequest.setTradeType(WxPayConstants.TradeType.JSAPI);

            log.info("微信请求参数："+orderRequest.toString());
            //NOTE 返回结果
            Object order = wxPayService.createOrder(orderRequest);
            log.info("结果："+order);
            //NOTE 放入数据
            modelAndView.addObject("wxPayMpOrderResult",order);
            //NOTE 调取支付页面（固定的，但是里面的数据需要做接收处理）
            modelAndView.setViewName("pay/payOrder");
            return modelAndView;
        } catch (Exception e) {
            log.error("微信支付失败！订单号：{},原因:{}", orderNo, e.getMessage());
            e.printStackTrace();
            return modelAndView;
        }
    }
    /**
     * 处理支付的异步请求，支付成功与支付失败的结果返回
     * 如果没有返回会有提示
     *
     * */
    @ResponseBody
    @PostMapping ("notify")
    public String notifys(HttpServletRequest request, HttpServletResponse response){
        try {
            String xmlResult = IOUtils.toString(request.getInputStream(), request.getCharacterEncoding());
            WxPayOrderNotifyResult result = wxPayService.parseOrderNotifyResult(xmlResult);

            // 加入自己处理订单的业务逻辑，需要判断订单是否已经支付过，否则可能会重复调用
            log.info("异步处理");

            String orderId = result.getOutTradeNo();
            String tradeNo = result.getTransactionId();
            String totalFee = BaseWxPayResult.fenToYuan(result.getTotalFee());
            return WxPayNotifyResponse.success("处理成功!");
        } catch (Exception e) {
            log.error("微信回调结果异常,异常原因{}", e.getMessage());
            return WxPayNotifyResponse.fail(e.getMessage());
        }
    }

    // ========== 新增退款核心方法（无需注入配置类） ==========

    /**
     * 微信退款接口（只要订单支付过即可退款）
     * @param orderNo 商户订单号
     * @param refundAmount 退款金额（元）
     * @return 退款结果
     */
    @ResponseBody
    @GetMapping("refund")
    public String refund(
            @RequestParam String orderNo,
            @RequestParam String refundAmount,
            HttpServletRequest request) {
        try {
            // 查询订单（仅验证订单存在，默认支付过即可退款）
            OrderDTO orderDTO = orderService.findOne(orderNo);
            if (orderDTO == null) {
                return "退款失败：订单不存在";
            }

            // 构建退款请求
            WxPayRefundRequest refundRequest = new WxPayRefundRequest();
            refundRequest.setOutTradeNo(orderNo);
            refundRequest.setOutRefundNo("REFUND_" + System.currentTimeMillis());
            refundRequest.setTotalFee(BaseWxPayRequest.yuanToFen(orderDTO.getOrderAmount().toString()));
            refundRequest.setRefundFee(BaseWxPayRequest.yuanToFen(refundAmount));
            refundRequest.setNotifyUrl("http://hanma.natapp1.cc/jingdong/pay/refund/notify");

            // 调用退款接口
            WxPayRefundResult refundResult = wxPayService.refund(refundRequest);
            return "退款成功！退款单号：" + refundResult.getRefundId();
        } catch (Exception e) {
            log.error("退款失败：{}", e.getMessage());
            return "退款失败：" + e.getMessage();
        }
    }

    /**
     * 退款回调（仅返回成功，无额外业务逻辑）
     */
    @ResponseBody
    @PostMapping("refund/notify")
    public String refundNotify(HttpServletRequest request) {
        try {
            String xmlResult = IOUtils.toString(request.getInputStream(), request.getCharacterEncoding());
            wxPayService.parseOrderNotifyResult(xmlResult);
            return WxPayNotifyResponse.success("处理成功");
        } catch (Exception e) {
            return WxPayNotifyResponse.fail(e.getMessage());
        }
    }

}
