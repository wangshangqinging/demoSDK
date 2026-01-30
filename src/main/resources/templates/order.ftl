<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理系统 - 订单列表</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">

    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                    },
                },
            }
        }
    </script>

    <style type="text/tailwindcss">
        @layer utilities {
            .transition-all-300 {
                @apply transition-all duration-300 ease-in-out;
            }
        }
    </style>

    <style>
        ::-webkit-scrollbar {
            width: 6px;
            height: 6px;
        }
        ::-webkit-scrollbar-track {
            background: #f1f1f1;
            border-radius: 3px;
        }
        ::-webkit-scrollbar-thumb {
            background: #c1c1c1;
            border-radius: 3px;
        }
        ::-webkit-scrollbar-thumb:hover {
            background: #a8a8a8;
        }
    </style>
</head>
<body class="bg-gray-50 font-sans antialiased text-gray-800 min-h-screen flex flex-col">
<!-- 顶部导航栏 -->
<header class="bg-white shadow-sm fixed top-0 left-0 right-0 z-30 transition-all-300">
    <div class="flex items-center justify-between px-4 py-3 lg:px-6">
        <div class="flex items-center">
            <button id="sidebar-toggle" class="mr-4 text-gray-500 hover:text-primary focus:outline-none lg:hidden">
                <i class="fa fa-bars text-xl"></i>
            </button>
            <span class="text-primary text-xl font-bold">仿京东卖家后台</span>
        </div>

        <div class="flex items-center space-x-4">
            <button class="text-gray-500 hover:text-primary focus:outline-none relative">
                <i class="fa fa-bell text-xl"></i>
                <span class="absolute top-0 right-0 w-2 h-2 bg-red-500 rounded-full"></span>
            </button>
            <div class="flex items-center space-x-2">
                <img src="https://picsum.photos/32/32" alt="用户头像" class="w-8 h-8 rounded-full object-cover border border-gray-200">
                <span class="text-sm font-medium hidden md:inline-block">管理员</span>
                <button class="text-gray-500 hover:text-primary focus:outline-none">
                    <i class="fa fa-caret-down"></i>
                </button>
            </div>
        </div>
    </div>
</header>

<div class="flex flex-1 pt-14">
    <!-- 侧边栏 -->
    <aside id="sidebar" class="bg-white shadow-sm fixed left-0 top-14 bottom-0 w-64 z-20 transform -translate-x-full lg:translate-x-0 transition-all-300 overflow-y-auto">
        <nav class="py-4 px-2">
            <ul class="space-y-1">
                <li>
                    <a href="/jingdong/sell/admin" class="flex items-center px-4 py-3 text-sm text-gray-700 rounded-lg hover:bg-gray-100 transition-all-300">
                        <i class="fa fa-tachometer w-5 text-center mr-3"></i>
                        <span>控制台</span>
                    </a>
                </li>
                <li>
                    <a href="/jingdong/sell/address" class="flex items-center px-4 py-3 text-sm text-gray-700 rounded-lg hover:bg-gray-100 transition-all-300">
                        <i class="fa fa-map-marker w-5 text-center mr-3"></i>
                        <span>用户地址管理</span>
                    </a>
                </li>
                <li>
                    <a href="/jingdong/sell/shop" class="flex items-center px-4 py-3 text-sm text-gray-700 rounded-lg hover:bg-gray-100 transition-all-300">
                        <i class="fa fa-th-list w-5 text-center mr-3"></i>
                        <span>店铺分类列表管理</span>
                    </a>
                </li>
                <li>
                    <a href="/jingdong/sell/shopList" class="flex items-center px-4 py-3 text-sm text-gray-700 rounded-lg hover:bg-gray-100 transition-all-300">
                        <i class="fa fa-shopping-bag w-5 text-center mr-3"></i>
                        <span>店铺列表管理</span>
                    </a>
                </li>
                <li>
                    <a href="/jingdong/sell/product" class="flex items-center px-4 py-3 text-sm text-gray-700 rounded-lg hover:bg-gray-100 transition-all-300">
                        <i class="fa fa-tags w-5 text-center mr-3"></i>
                        <span>商品分类列表管理</span>
                    </a>
                </li>
                <li>
                    <a href="/jingdong/sell/productList" class="flex items-center px-4 py-3 text-sm text-gray-700 rounded-lg hover:bg-gray-100 transition-all-300">
                        <i class="fa fa-tag w-5 text-center mr-3"></i>
                        <span>商品列表管理</span>
                    </a>
                </li>
                <li class="bg-primary/10 text-primary border-l-4 border-primary">
                    <a href="/jingdong/sell/order" class="flex items-center px-4 py-3 text-sm rounded-lg">
                        <i class="fa fa-shopping-cart w-5 text-center mr-3"></i>
                        <span>订单列表</span>
                    </a>
                </li>
            </ul>
        </nav>
    </aside>

    <!-- 遮罩层 -->
    <div id="sidebar-overlay" class="fixed inset-0 bg-black bg-opacity-50 z-10 hidden lg:hidden"></div>

    <!-- 主内容区域 -->
    <main class="flex-1 lg:ml-64 transition-all-300 p-4 lg:p-6">
        <div class="space-y-6">
            <div class="bg-white rounded-lg shadow-sm p-6">
                <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between mb-6">
                    <h1 class="text-2xl font-bold text-gray-800">订单列表</h1>
                </div>

                <!-- 搜索筛选区域 -->
                <div class="flex flex-col sm:flex-row gap-4 mb-6">
                    <div class="flex-1">
                        <input type="text" id="sousuo" placeholder="搜索订单编号" class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary/50 focus:border-primary">
                    </div>
                    <button type="button" onclick="resetSearch()" class="px-4 py-2 bg-gray-200 rounded">
                        <i class="fa fa-refresh"></i> 重置
                    </button>
                </div>
                <!-- 数据表格区域 -->
                <div class="border border-gray-200 rounded-lg overflow-hidden">
                    <div class="overflow-x-auto">
                        <table class="w-full table-fixed-layout">
                            <thead class="bg-gray-50">
                            <tr class="border-b border-gray-200">
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-20">订单编号</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-15">用户名</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-20">用户电话</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-25">用户地址</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-15">订单金额</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-15">支付状态</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-15">订单状态</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-35">操作</th>
                            </tr>
                            </thead>
                            <tbody id="tbody">
                            <#if orderPage?? && orderPage.content?? && (orderPage.content?size > 0)>
                                <#list orderPage.content as order>
                                    <tr class="border-b border-gray-200 hover:bg-gray-50 transition-all-300">
                                        <td class="px-4 py-3 text-sm">${order.orderNo!""}</td>
                                        <td class="px-4 py-3 text-sm">${order.userName!""}</td>
                                        <td class="px-4 py-3 text-sm">${order.userPhone!""}</td>
                                        <td class="px-4 py-3 text-sm truncate max-w-[180px]">${order.userAddress!""}</td>
                                        <td class="px-4 py-3 text-sm">${order.orderAmount!0}</td>
                                        <td class="px-4 py-3 text-sm">
                                            <#if order.payStatus??>
                                                <#if order.payStatus == 1>
                                                    <span class="text-green-600">已支付</span>
                                                <#else>
                                                    <span class="text-red-600">未支付</span>
                                                </#if>
                                            <#else>
                                                <span class="text-gray-500">未知状态</span>
                                            </#if>
                                        </td>
                                        <td class="px-4 py-3 text-sm">
                                            <#if order.orderStatus??>
                                                <#if order.orderStatus == 1>
                                                    <span class="text-green-600">已完成</span>
                                                <#elseif order.orderStatus == 0>
                                                    <span class="text-yellow-600">待处理</span>
                                                <#else>
                                                    <span class="text-red-600">已取消</span>
                                                </#if>
                                            <#else>
                                                <span class="text-gray-500">未知状态</span>
                                            </#if>
                                        </td>
                                        <td class="px-4 py-3 text-sm">
                                            <a href="javascript:void(0)" onclick="showOrderDetail('${order.orderNo}') " class="text-blue-500 ml-2"><i class="fa fa-eye"></i> 订单详情</a>
                                            <a href="javascript:void(0)" onclick="deleteById('${order.orderNo}')" class="text-danger ml-2"><i class="fa fa-trash"></i> 删除订单</a>
                                        </td>
                                    </tr>
                                </#list>
                            <#else>
                                <tr>
                                    <td colspan="9" class="px-4 py-16 text-center text-sm text-gray-500">暂无订单数据</td>
                                </tr>
                            </#if>
                            </tbody>
                        </table>
                    </div>
                </div>

                <!-- 分页区域 -->
                <#if orderPage??>
                    <div class="flex justify-start mt-6">
                        <nav class="inline-flex rounded-lg shadow-sm overflow-hidden" aria-label="分页">
                            <a href="/jingdong/sell/order?page=${page-1}&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white border-r border-gray-200 hover:bg-gray-50 transition-all-300"
                               <#if page == 1>disabled</#if>>
                                上一页
                            </a>
                            <span class="px-4 py-2 text-sm font-medium text-white bg-primary border-r border-gray-200">
                                ${page}/${orderPage.totalPages!1}
                            </span>
                            <a href="/jingdong/sell/order?page=${page+1}&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 transition-all-300"
                               <#if page == orderPage.totalPages!1>disabled</#if>>
                                下一页
                            </a>
                        </nav>
                    </div>
                </#if>
            </div>
        </div>
    </main>
    <!-- 订单详情模态框 -->
    <div id="orderDetailModal" class="hidden fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
        <div class="bg-white rounded-lg shadow-lg w-4/5 max-w-3xl max-h-[80vh] overflow-auto p-6">
            <div class="flex justify-between items-center mb-4">
                <h3 class="text-lg font-bold">订单详情</h3>
                <button onclick="closeOrderDetailModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="fa fa-times"></i>
                </button>
            </div>
            <!-- 订单详情表格 -->
            <table class="min-w-full divide-y divide-gray-200">
                <thead class="bg-gray-50">
                <tr>
                    <th class="px-6 py-3 text-xs font-medium text-gray-500 uppercase tracking-wider">商品ID</th>
                    <th class="px-6 py-3 text-xs font-medium text-gray-500 uppercase tracking-wider">商品名称</th>
                    <th class="px-6 py-3 text-xs font-medium text-gray-500 uppercase tracking-wider">价格</th>
                    <th class="px-6 py-3 text-xs font-medium text-gray-500 uppercase tracking-wider">数量</th>
                    <th class="px-6 py-3 text-xs font-medium text-gray-500 uppercase tracking-wider">商品图片</th>
                </tr>
                </thead>
                <!-- 核心：用id="detailTableBody"适配jQuery选择器 -->
                <tbody id="detailTableBody" class="bg-white divide-y divide-gray-200">
                <!-- 动态渲染的详情数据 -->
                </tbody>
            </table>
            <div class="mt-4 flex justify-end">
                <button onclick="closeOrderDetailModal()" class="px-4 py-2 bg-gray-200 rounded hover:bg-gray-300">
                    关闭
                </button>
            </div>
        </div>
    </div>


</div>

<script type="text/javascript" src="/jingdong/js/jquery.min.js"></script>
<script type="text/javascript" src="/jingdong/js/bootstrap.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        // 侧边栏切换
        const sidebarToggle = document.getElementById('sidebar-toggle');
        const sidebar = document.getElementById('sidebar');
        const sidebarOverlay = document.getElementById('sidebar-overlay');

        function toggleSidebar() {
            sidebar.classList.toggle('-translate-x-full');
            sidebarOverlay.classList.toggle('hidden');
            document.body.classList.toggle('overflow-hidden');
        }

        sidebarToggle.addEventListener('click', toggleSidebar);
        sidebarOverlay.addEventListener('click', toggleSidebar);

        // 顶部导航栏滚动效果
        const header = document.querySelector('header');
        window.addEventListener('scroll', function() {
            if (window.scrollY > 10) {
                header.classList.add('shadow');
            } else {
                header.classList.remove('shadow');
            }
        });
    });

    // 打开订单详情模态框
    function showOrderDetail(orderNo) {
        // 清空旧的详情数据（避免重复渲染）
        $("#detailTableBody").html('<tr><td colspan="5" style="text-align:center;">加载中...</td></tr>');

        // 发起AJAX请求
        $.get('/jingdong/order/detailList', { orderNo: orderNo }, function(res) {
            // 清空加载提示
            $("#detailTableBody").empty();

            // 无数据时的提示
            if (!res || res.length === 0) {
                $("#detailTableBody").append(
                    '<tr>' +
                    '<td colspan="5" style="text-align:center;">暂无该订单的详情数据</td>' +
                    '</tr>'
                );
                return;
            }

            // 遍历渲染详情列表
            res.forEach(item => {
                // 处理图片字段（无图片显示'-'，有则渲染img标签）
                let imgHtml = item.imgUrl ? '<img src="' + item.imgUrl + '" width="50" />' : '-';

                // 拼接tr
                $("#detailTableBody").append(
                    '<tr>' +
                    '<td>' + (item.productId || '-') + '</td>' +
                    '<td>' + (item.name || '-') + '</td>' +
                    '<td>' + (item.price || '0.00') + '</td>' +
                    '<td>' + (item.quantity || 0) + '</td>' +
                    '<td>' + imgHtml + '</td>' +
                    '</tr>'
                );
            });
        }, 'json').fail(function() {
            // 请求失败提示
            $("#detailTableBody").html('<tr><td colspan="5" style="text-align:center;color:red;">加载订单详情失败</td></tr>');
        });

        // 显示模态框
        document.getElementById('orderDetailModal').classList.remove('hidden');
    }

    // 关闭订单详情模态框
    function closeOrderDetailModal() {
        document.getElementById('orderDetailModal').classList.add('hidden');
    }

    // 防抖函数
    function debounce(func, delay) {
        let timer = null;
        return function() {
            const context = this;
            const args = arguments;
            clearTimeout(timer);
            timer = setTimeout(() => {
                func.apply(context, args);
            }, delay);
        };
    }
    // 页面加载完成后初始化订单搜索
    document.addEventListener('DOMContentLoaded', function() {
        let sousuo = document.getElementById("sousuo");
        // 兼容输入框不存在的情况
        if (!sousuo) return;

        sousuo.addEventListener("input", debounce(function() {
            // 获取订单编号搜索关键词
            let orderNo = $("#sousuo").val().trim();

            // 空值处理
            if (orderNo === "") {
                $("#tbody").html('<tr><td colspan="8" class="px-4 py-16 text-center text-sm text-gray-500">请输入订单编号进行搜索</td></tr>');
                return;
            }

            // 发起订单模糊查询请求
            $.get("/jingdong/order/findLike?orderNo=" + encodeURIComponent(orderNo), function(data) {
                $("#tbody").html("");

                // 成功返回且有数据
                if (data.code === 200 && data.msg && data.msg.length > 0) {
                    data.msg.forEach(item => {
                        // 处理支付状态文本和样式
                        let payStatusHtml = '';
                        if (item.payStatus !== undefined) {
                            if (item.payStatus == 1) {
                                payStatusHtml = '<span class="text-green-600">已支付</span>';
                            } else {
                                payStatusHtml = '<span class="text-red-600">未支付</span>';
                            }
                        } else {
                            payStatusHtml = '<span class="text-gray-500">未知状态</span>';
                        }

                        // 处理订单状态文本和样式
                        let orderStatusHtml = '';
                        if (item.orderStatus !== undefined) {
                            if (item.orderStatus == 1) {
                                orderStatusHtml = '<span class="text-green-600">已完成</span>';
                            } else if (item.orderStatus == 0) {
                                orderStatusHtml = '<span class="text-yellow-600">待处理</span>';
                            } else {
                                orderStatusHtml = '<span class="text-red-600">已取消</span>';
                            }
                        } else {
                            orderStatusHtml = '<span class="text-gray-500">未知状态</span>';
                        }

                        // 拼接订单行（完全匹配原有表格结构）
                        $("#tbody").append(
                            `<tr class="border-b border-gray-200 hover:bg-gray-50 transition-all-300">` +
                            `<td class="px-4 py-3 text-sm">` + (item.orderNo || '') + `</td>` +
                            `<td class="px-4 py-3 text-sm">` + (item.userName || '') + `</td>` +
                            `<td class="px-4 py-3 text-sm">` + (item.userPhone || '') + `</td>` +
                            `<td class="px-4 py-3 text-sm truncate max-w-[180px]">` + (item.userAddress || '') + `</td>` +
                            `<td class="px-4 py-3 text-sm">` + (item.orderAmount || 0) + `</td>` +
                            `<td class="px-4 py-3 text-sm">` + payStatusHtml + `</td>` +
                            `<td class="px-4 py-3 text-sm">` + orderStatusHtml + `</td>` +
                            `<td class="px-4 py-3 text-sm">` +
                            `<a href="javascript:void(0)" onclick="showOrderDetail('` + (item.orderNo || '') + `') " class="text-blue-500 ml-2"><i class="fa fa-eye"></i> 订单详情</a>` +
                            `<a href="javascript:void(0)" onclick="deleteById('` + (item.orderNo || '') + `')" class="text-danger ml-2"><i class="fa fa-trash"></i> 删除订单</a>` +
                            `</td>` +
                            `</tr>`
                        );
                    });
                } else {
                    // 无匹配数据
                    $("#tbody").html('<tr><td colspan="8" class="px-4 py-16 text-center text-sm text-gray-500">未找到匹配的订单数据</td></tr>');
                }
            }, "json").fail(function() {
                // 请求失败处理
                $("#tbody").html('<tr><td colspan="8" class="px-4 py-16 text-center text-sm text-gray-500">搜索请求失败，请重试</td></tr>');
            });
        }, 300)); // 300ms防抖延迟
    });



    // 删除订单
    function deleteById(orderNo) {
        // 确认删除
        if (!confirm("确定要删除该订单吗？")) {
            return;
        }

        // 发起AJAX请求（对齐你店铺删除的请求方式）
        $.get("/jingdong/order/delete", {orderNo: orderNo}, function(res) {
            // 解析响应JSON
            var result = typeof res === "object" ? res : JSON.parse(res);

            // 根据枚举码做提示
            if (result.code === 200) {
                alert(result.msg);
                // 删除成功后刷新订单列表
                window.location.reload();
            } else {
                // 匹配ResultEnum的错误码，精准提示
                var tip = "";
                switch(result.code) {
                    case 60: tip = "订单参数错误！"; break; // ORDER_PARAMS_ERROR
                    case 61: tip = "订单不存在！"; break; // ORDER_NOT_EXIST
                    case 63: tip = "订单状态不正确！仅允许删除未支付/已完成订单"; break; // ORDER_STATUS_ERROR
                    case 66: tip = "订单支付状态不正确！已支付订单不可删除"; break; // ORDER_PAY_STATUS_ERROR
                    case 500: tip = "服务器内部错误，请稍后重试！"; break; // SYSTEM_ERROR
                    default: tip = result.msg;
                }
                alert(tip);
            }
        }).fail(function() {
            alert("请求失败，请检查网络或稍后重试！");
        });
    }

    // 重置搜索
    function resetSearch() {
        $("#sousuo").val("");
        location.reload();
    }
</script>
</body>
</html>
