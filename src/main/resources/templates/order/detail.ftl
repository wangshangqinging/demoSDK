<!DOCTYPE html>
<html lang="en">
    <#include "../common/header.ftl" />
<body>
    <div id="wrapper" class="toggled">
        <!-- 侧边栏 -->
        <#include "../common/nav.ftl" />
        <!-- 页面内容 -->
        <div class="container">
            <div class="row clearfix">
                <div class="col-md-12 column">
                    <table class="table">
                        <thead>
                        <tr>
                            <<th>订单ID</th>
                            <<th>订单总金额</th>
                        </tr>
                        </thead>
                        <tbody>
                        <tr>
                            <td>${orderDTO.orderNo}</td>
                            <td>${orderDTO.orderAmount}</td>
                        </tr>
                        </tbody>
                    </table>
                </div>
                <div class="col-md-12 column">
                    <table class="table">
                        <thead>
                        <tr>
                            <<th>商品ID</th>
                            <<th>商品名称</th>
                            <<th>数量</th>
                            <<th>总额</th>
                        </tr>
                        </thead>
                        <tbody>
                        <#list orderDTO.orderDetailList as order>
                            <tr>
                                <td>${order.productId}</td>
                                <td>${order.productName}</td>
                                <td>${order.productQuantity}</td>
                                <td>${order.productPrice}</td>
                            </tr>
                        </#list>
                        </tbody>
                    </table>
                </div>
                <div class="col-md-12 column">
                    <#if orderDTO.getOrderStatusEnum().message == "未支付">
                        <a href="/jingdong/seller/order/finish?orderNo=${orderDTO.orderNo}">
                            <button type="button" class="btn btn-default btn-primary">完结订单</button>
                        </a>
                        <a href="/jingdong/seller/order/cancel?orderId=${orderDTO.orderId}">
                            <button type="button" class="btn btn-default btn-danger">取消</button>
                        </a>
                    </#if>
                </div>
            </div>
        </div>
    </div>

</body>
</html>
