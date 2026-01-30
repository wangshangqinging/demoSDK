<!DOCTYPE html>
<html lang="en">

    <#include "../common/header.ftl" />
<body>
    <div id="wrapper" class="toggled">
        <!-- 侧边栏 -->
        <#include "../common/nav.ftl" />
        <!-- 主要内容 -->
        <div class="container-fluid">
            <div class="row clearfix">
                <div class="col-md-12 column">
                    <table class="table">
                        <thead>
                        <tr>
                            <th>订单ID</th>
                            <th>姓名</th>
                            <th>手机号</th>
                            <th>地址</th>
                            <th>店铺</th>
                            <th>金额</th>
                            <th>订单状态</th>
                            <th>支付状态</th>
                            <th>操作</th>
                        </tr>
                        </thead>
                        <tbody>
                        <#list orderDTOPage.content as orderDTO>
                            <tr>
                                <td>${orderDTO.orderNo}</td>
                                <td>${orderDTO.userName}</td>
                                <td>${orderDTO.userPhone}</td>
                                <td>${orderDTO.userAddress}</td>
                                <td>${orderDTO.shopName}</td>
                                <td>${orderDTO.orderAmount}</td>
                                <td>${orderDTO.getOrderStatusEnum().message}</td>
                                <td>${orderDTO.getPayStatusEnum().message}</td>
                                <td>
                                    <a href="">详情</a>
                                    &nbsp;&nbsp; <!-- 空格分隔，优化视觉 -->

                                    <!-- 取消订单按钮（核心）：带条件判断 -->
                                    <#if orderDTO.getOrderStatusEnum().message != "已支付">
                                        <a href="/jingdong/seller/order/detail?orderNo=${orderDTO.orderNo}">取消</a>
                                    <#else>
                                        <a href="javascript:void(0);" style="color:#999;">已取消</a>
                                    </#if>
                                </td>
                            </tr>
                        </#list>
                        </tbody>
                    </table>
                    <div class="col-md-12 column">
                        <ul class="pagination">
                            <li>
                                <a href="javascript:void(0);">共${totalPage}页</a>
                            </li>
                            <li>
                                <a href="javascript:void(0);">当前${page}页</a>
                            </li>
                            <li>
                                <a href="/jingdong/seller/order/list?page=1">首页</a>
                            </li>
                            <#if page lte 1>
                                <li class="disabled">
                                    <a href="javascript:void(0);">上一页</a>
                                </li>
                            <#else>
                                <li>
                                    <a href="/jingdong/seller/order/list?page=${page-1}">上一页</a>
                                </li>
                            </#if>
                            <#if page gte totalPage>
                                <li class="disabled">
                                    <a href="javascript:void(0);">下一页</a>
                                </li>
                            <#else>
                                <li>
                                    <a href="/jingdong/seller/order/list?page=${page+1}">下一页</a>
                                </li>
                            </#if>
                            <li>
                                <a href="/jingdong/seller/order/list?page=${totalPage}">尾页</a>
                            </li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>
