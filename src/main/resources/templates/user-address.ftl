<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理系统 - 用户地址管理</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@mdi/font@7.4.47/css/materialdesignicons.min.css">

    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                        success: '#00B42A',
                        danger: '#F53F3F',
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
            .table-fixed-layout {
                table-layout: fixed;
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
        /* 适配Font Awesome图标垂直居中 */
        .fa {
            vertical-align: middle;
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
                <li class="bg-primary/10 text-primary border-l-4 border-primary">
                    <a href="/jingdong/sell/address" class="flex items-center px-4 py-3 text-sm rounded-lg">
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
                <li>
                    <a href="/jingdong/sell/order" class="flex items-center px-4 py-3 text-sm text-gray-700 rounded-lg hover:bg-gray-100 transition-all-300">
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
                    <h1 class="text-2xl font-bold text-gray-800">用户地址管理</h1>
                </div>

                <!-- 搜索筛选区域 -->
                <div class="flex flex-col sm:flex-row gap-4 mb-6">
                    <div class="flex-1">
                        <input type="text" id="sousuo" placeholder="搜索用户姓名/手机号" class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary/50 focus:border-primary">
                    </div>
                    <button class="px-4 py-2 bg-gray-200 text-gray-700 rounded-lg hover:bg-gray-300 focus:outline-none transition-all-300 inline-flex items-center" onclick="resetSearch()">
                        <i class="fa fa-refresh mr-2"></i>重置
                    </button>
                </div>

                <!-- 数据表格区域 -->
                <div class="border border-gray-200 rounded-lg overflow-hidden">
                    <div class="overflow-x-auto">
                        <table class="w-full table-fixed-layout">
                            <thead class="bg-gray-50">
                            <tr class="border-b border-gray-200">
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-12">id</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-20">用户id</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-20">收货人</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-28">手机号</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-24">城市</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-32">地址详情</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-24">门牌号</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-16">默认</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-32">操作</th>
                            </tr>
                            </thead>
                            <tbody id="tbody">
                            <#if addressPage?? && addressPage.content?? && (addressPage.content?size > 0)>
                                <#list addressPage.content as address>
                                    <tr class="border-b border-gray-200 hover:bg-gray-50 transition-all-300">
                                        <td class="px-4 py-3 text-sm">${address.id!""}</td>
                                        <td class="px-4 py-3 text-sm">${address.userId!""}</td>
                                        <td class="px-4 py-3 text-sm">${address.realName!""}</td>
                                        <td class="px-4 py-3 text-sm">${address.mobile!""}</td>
                                        <td class="px-4 py-3 text-sm">${address.city!""}</td>
                                        <td class="px-4 py-3 text-sm">${address.area!""}</td>
                                        <td class="px-4 py-3 text-sm">${address.house!""}</td>
                                        <td class="px-4 py-3 text-sm">
                                            <span class="text-success">${address.isDefault!""}</span>
                                        </td>
                                        <td class="px-4 py-3 text-sm">
                                            <div class="flex space-x-2">
                                                <a class="btn btn-xs btn-default" href="javascript:void(0)" onclick="openEditModal(${address.id})" title="编辑" data-toggle="tooltip">
                                                    <i class="mdi mdi-pencil"></i>
                                                </a>
                                                <a href="javascript:void(0)" class="text-gray-600 hover:text-gray-800 transition-all-300" title="查看">
                                                    <i class="fa fa-eye"></i>
                                                </a>
                                                <a href="javascript:void(0)" onclick="deleteById(${address.id!0})" class="text-danger hover:text-danger/80 transition-all-300" title="删除">
                                                    <i class="fa fa-times"></i>
                                                </a>
                                            </div>
                                        </td>
                                    </tr>
                                </#list>
                            <#else>
                                <tr>
                                    <td colspan="9" class="px-4 py-16 text-center text-sm text-gray-500">暂无数据，请添加用户地址</td>
                                </tr>
                            </#if>
                            </tbody>
                        </table>
                    </div>
                </div>

                <!-- 分页区域 -->
                <#if addressPage??>
                    <div class="flex justify-start mt-6">
                        <nav class="inline-flex rounded-lg shadow-sm overflow-hidden" aria-label="分页">
                            <!-- 上一页 -->
                            <a href="/jingdong/sell/address?page=<#if (page - 1 < 1)>1<#else>${page - 1}</#if>&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white border-r border-gray-200 hover:bg-gray-50 transition-all-300"
                               aria-label="上一页">
                                <<i class="fa fa-angle-left mr-1"></i> 上一页
                            </a>
                            <!-- 当前页/总页数 -->
                            <span class="px-4 py-2 text-sm font-medium text-white bg-primary border-r border-gray-200">
                                 ${page}/${addressPage.totalPages!1}
                            </span>
                            <!-- 下一页 -->
                            <a href="/jingdong/sell/address?page=<#if (page + 1 > addressPage.totalPages!1)>${addressPage.totalPages!1}<#else>${page + 1}</#if>&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 transition-all-300"
                               aria-label="下一页">
                                下一页 <<i class="fa fa-angle-right ml-1"></i>
                            </a>
                        </nav>
                    </div>
                </#if>
            </div>
        </div>
    </main>
    <!-- 修改地址模态框 -->
    <div id="editModal" class="fixed inset-0 bg-black/50 z-50 hidden flex items-center justify-center p-4">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md">
            <!-- 模态框标题 -->
            <div class="px-6 py-4 border-b border-gray-200 flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">修改地址信息</h3>
                <button onclick="closeEditModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="mdi mdi-close"></i>
                </button>
            </div>
            <!-- 表单内容 -->
            <div class="px-6 py-4">
                <form id="editForm">
                    <input type="hidden" id="editId">
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">收货人</label>
                        <input type="text" id="editRealName" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">手机号</label>
                        <input type="tel" id="editMobile" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">城市</label>
                        <input type="text" id="editCity" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">地址详情</label>
                        <input type="text" id="editArea" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">门牌号</label>
                        <input type="text" id="editHouse" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">是否默认</label>
                        <select id="editIsDefault" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                            <option value="0">否</option>
                            <option value="1">是</option>
                        </select>
                    </div>
                    <div class="mb-0">
                        <label class="block text-sm text-gray-700 mb-1">用户ID</label>
                        <input type="number" id="editUserId" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                </form>
            </div>
            <!-- 模态框底部按钮 -->
            <div class="px-6 py-3 border-t border-gray-200 flex justify-end gap-2">
                <button onclick="closeEditModal()" class="px-3 py-1 text-sm border border-gray-300 rounded hover:bg-gray-50 text-gray-700">取消</button>
                <button onclick="submitEdit()" class="px-3 py-1 text-sm bg-primary text-white rounded hover:bg-primary/90">保存</button>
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
    // 打开修改模态框并加载数据
    function openEditModal(id) {
        // 发送请求获取地址数据
        $.get('/jingdong/address/update', {id: id}, function(address) {
            // 填充表单数据
            document.getElementById('editId').value = address.id;
            document.getElementById('editRealName').value = address.realName || '';
            document.getElementById('editMobile').value = address.mobile || '';
            document.getElementById('editCity').value = address.city || '';
            document.getElementById('editArea').value = address.area || '';
            document.getElementById('editHouse').value = address.house || '';
            document.getElementById('editIsDefault').value = address.isDefault || 0;
            document.getElementById('editUserId').value = address.userId || '';
            // 显示模态框
            document.getElementById('editModal').classList.remove('hidden');
        }, 'json').fail(function() {
            alert('获取数据失败');
        });
    }

    // 关闭修改模态框
    function closeEditModal() {
        document.getElementById('editModal').classList.add('hidden');
    }

    // 提交修改
    function submitEdit() {
        const data = {
            id: document.getElementById('editId').value,
            realName: document.getElementById('editRealName').value,
            mobile: document.getElementById('editMobile').value,
            city: document.getElementById('editCity').value,
            area: document.getElementById('editArea').value,
            house: document.getElementById('editHouse').value,
            isDefault: document.getElementById('editIsDefault').value,
            userId: document.getElementById('editUserId').value
        };
        // 发送修改请求
        $.post('/jingdong/address/saveUpdate', data, function(res) {
            if (res.code === 200) {
                alert('修改成功');
                closeEditModal();
                location.reload(); // 刷新页面
            } else {
                alert('修改失败：' + res.msg);
            }
        }, 'json').fail(function() {
            alert('请求失败');
        });
    }

    // 防抖函数（避免输入过快频繁请求，可选但推荐）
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
    //输入即搜索
    document.addEventListener('DOMContentLoaded', function() {
        let sousuo = document.getElementById("sousuo");
        sousuo.addEventListener("input", () => {
            let name = $("#sousuo").val().trim(); // 增加trim处理空格
            // 空值时不发送请求（可选，也可刷新页面）
            if (name === "") {
                $("tbody").html('<tr><td colspan="9" class="px-4 py-16 text-center text-sm text-gray-500">请输入搜索内容</td></tr>');
                return;
            }
            $.get("/jingdong/address/findLike?name=" + encodeURIComponent(name), function(data) { // 增加中文编码
                $("tbody").html("");
                if (data.code === 200 && data.msg && data.msg.length > 0) { // 增加数据判断
                    data.msg.forEach(item => {
                        $("tbody").append(
                            `<tr>` +
                            `<td>` + (item.id || '') + `</td>` + // 空值处理
                            `<td>` + (item.userId || '') + `</td>` +
                            `<td>` + (item.realName || '') + `</td>` +
                            `<td>` + (item.mobile || '') + `</td>` +
                            `<td>` + (item.city || '') + `</td>` +
                            `<td>` + (item.area || '') + `</td>` +
                            `<td>` + (item.house || '') + `</td>` +
                            `<td><span class="text-success">` + (item.isDefault || '') + `</span></td>` + // 替换font为span（更现代）
                            `<td>` +
                            `<div class="btn-group">` + // 修正className为class
                            `<a class="btn btn-xs btn-default" href="javascript:void(0)" onclick="openEditModal(` + (item.id || 0) + `)" title="编辑" data-toggle="tooltip"><i class="mdi mdi-pencil"></i></a>` +
                            `<a class="btn btn-xs btn-default" href="#!" title="查看" data-toggle="tooltip"><i class="mdi mdi-eye"></i></a>` +
                            `<a class="btn btn-xs btn-default" href="javascript:void(0)" title="删除" onclick="deleteById(` + (item.id || 0) + `)" data-toggle="tooltip"><i class="mdi mdi-window-close"></i></a>` + // 修正href和onClick为onclick
                            `</div>` +
                            `</td>` +
                            `</tr>`
                        );
                    });
                } else {
                    $("tbody").html('<tr><td colspan="9" class="px-4 py-16 text-center text-sm text-gray-500">未找到匹配数据</td></tr>');
                }
            }, "json").fail(function() {
                $("tbody").html('<tr><td colspan="9" class="px-4 py-16 text-center text-sm text-gray-500">搜索请求失败，请重试</td></tr>');
            });
        });
    });

    // 修正：
    function deleteById(id) {
        if (confirm("确定要删除该地址吗？")) {
            // 先临时简化请求，测试是否触发网络请求
            console.log("删除ID：", id); // 控制台打印ID，验证函数被调用
            $.get("/jingdong/address/delete?id=" + id, function(data) {
                if (data.code === 200) {
                    alert(data.msg);
                    location.reload();
                } else {
                    alert(data.msg || "删除失败");
                }
            }, "json").fail(function(xhr) {
                console.error("请求失败：", xhr);
                alert("删除请求失败，请重试");
            });
        }
    };

    // 重置搜索
    function resetSearch() {
        $("#sousuo").val("");
        location.reload();
    }
</script>
</body>
</html>
