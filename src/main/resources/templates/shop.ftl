<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理系统 - 店铺列表管理</title>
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
                <li class="bg-primary/10 text-primary border-l-4 border-primary">
                    <a href="/jingdong/sell/shopList" class="flex items-center px-4 py-3 text-sm rounded-lg">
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
                    <h1 class="text-2xl font-bold text-gray-800">店铺列表管理</h1>
                    <button class="mt-4 sm:mt-0 px-4 py-2 bg-primary text-white rounded-lg shadow-sm hover:bg-primary/90 focus:outline-none focus:ring-2 focus:ring-primary/50 transition-all-300" onclick="openAddModal()">
                        <i class="fa fa-plus mr-2"></i>新增店铺
                    </button>
                </div>

                <!-- 搜索筛选区域 -->
                <div class="flex flex-col sm:flex-row gap-4 mb-6">
                    <div class="flex-1">
                        <input type="text" id="sousuo" placeholder="搜索店铺名称" class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary/50 focus:border-primary">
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
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-8">id</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-15">分类ID</th> <!-- 缩小分类ID列宽 -->
                                <th class="px-3 py-3 text-left text-sm font-medium text-gray-700 w-20">店铺名称</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-10">销量</th> <!-- 缩小销量列宽 -->
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-13">快递限额</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-13">快递价格</th>
                                <th class="px-3 py-3 text-left text-sm font-medium text-gray-700 w-24">店铺描述</th> <!-- 限制描述列宽，自动截断 -->
                                <th class="px-3 py-3 text-left text-sm font-medium text-gray-700 w-24">图片地址</th> <!-- 限制图片地址列宽，自动截断 -->
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-13">状态</th>
                                <th class="px-2 py-3 text-left text-sm font-medium text-gray-700 w-35">操作</th> <!-- 给操作列足够宽度 -->
                            </tr>
                            </thead>
                            <tbody id="tbody">
                            <#if shopPage?? && shopPage.content?? && (shopPage.content?size > 0)>
                                <#list shopPage.content as shop>
                                    <tr class="border-b border-gray-200 hover:bg-gray-50 transition-all-300">
                                        <td class="px-4 py-3 text-sm">${shop.id!""}</td>
                                        <td class="px-4 py-3 text-sm">${shop.cateId!""}</td>
                                        <td class="px-4 py-3 text-sm">${shop.name!""}</td>
                                        <td class="px-4 py-3 text-sm">${shop.sales!0}</td>
                                        <td class="px-4 py-3 text-sm">${shop.expressLimit!0}</td>
                                        <td class="px-4 py-3 text-sm">${shop.expressPrice!0}</td>
                                        <td class="px-4 py-3 text-sm text-xs truncate max-w-[150px]">${shop.desc!""}</td>
                                        <td class="px-4 py-3 text-sm text-xs truncate max-w-[150px]">${shop.imgUrl!""}</td>
                                        <td class="px-4 py-3 text-sm">
                                            <#if shop.status?? && shop.status == 1>
                                                <span class="text-success">启用</span>
                                            <#else>
                                                <span class="text-danger">禁用</span>
                                            </#if>
                                        </td>
                                        <td class="px-4 py-3 text-sm">
                                            <a href="javascript:void(0)" onclick="openEditModal(${shop.id})" class="text-primary"><i class="fa fa-pencil"></i> 编辑</a>
                                            <a href="javascript:void(0)" onclick="deleteById(${shop.id})" class="text-danger ml-2"><i class="fa fa-trash"></i> 删除</a>
                                        </td>
                                    </tr>
                                </#list>
                            <#else>
                                <tr>
                                    <td colspan="10" class="px-4 py-16 text-center text-sm text-gray-500">暂无数据，请添加店铺</td>
                                </tr>
                            </#if>
                            </tbody>
                        </table>
                    </div>
                </div>

                <!-- 分页区域 -->
                <#if shopPage??>
                    <div class="flex justify-start mt-6">
                        <nav class="inline-flex rounded-lg shadow-sm overflow-hidden" aria-label="分页">
                            <a href="/jingdong/sell/shopList?page=${page-1}&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white border-r border-gray-200 hover:bg-gray-50 transition-all-300"
                               <#if page == 1>disabled</#if>>
                                上一页
                            </a>
                            <span class="px-4 py-2 text-sm font-medium text-white bg-primary border-r border-gray-200">
                                ${page}/${shopPage.totalPages!1}
                            </span>
                            <a href="/jingdong/sell/shopList?page=${page+1}&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 transition-all-300"
                               <#if page == shopPage.totalPages!1>disabled</#if>>
                                下一页
                            </a>
                        </nav>
                    </div>
                </#if>
            </div>
        </div>
    </main>
    <!-- 修改店铺模态框 -->
    <div id="editModal" class="fixed inset-0 bg-black/50 z-50 hidden flex items-center justify-center p-4">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md">
            <div class="px-6 py-4 border-b border-gray-200 flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">修改店铺</h3>
                <button onclick="closeEditModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="mdi mdi-close"></i>
                </button>
            </div>
            <div class="px-6 py-4 max-h-[60vh] overflow-y-auto">
                <form id="editForm">
                    <input type="hidden" id="editId">
                    <input type="hidden" id="editCateId">

                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺名称</label>
                        <input type="text" id="editName" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">销量</label>
                        <input type="number" id="editSales" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">快递限额</label>
                        <input type="number" id="editExpressLimit" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">快递价格</label>
                        <input type="number" step="0.01" id="editExpressPrice" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺描述</label>
                        <textarea id="editDesc" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm"></textarea>
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">图片地址</label>
                        <input type="text" id="editImgUrl" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺状态</label>
                        <select id="editStatus" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                            <option value="1">启用</option>
                            <option value="0">禁用</option>
                        </select>
                    </div>
                </form>
            </div>
            <div class="px-6 py-3 border-t border-gray-200 flex justify-end gap-2">
                <button onclick="closeEditModal()" class="px-3 py-1 text-sm border border-gray-300 rounded hover:bg-gray-50 text-gray-700">取消</button>
                <button onclick="submitEdit()" class="px-3 py-1 text-sm bg-primary text-white rounded hover:bg-primary/90">保存</button>
            </div>
        </div>
    </div>
    <!-- 新增店铺模态框 -->
    <div id="addModal" class="fixed inset-0 bg-black/50 z-50 hidden flex items-center justify-center p-4">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md">
            <div class="px-6 py-4 border-b border-gray-200 flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">新增店铺</h3>
                <button onclick="closeAddModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="mdi mdi-close"></i>
                </button>
            </div>
            <div class="px-6 py-4 max-h-[60vh] overflow-y-auto">
                <form id="addForm">
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺分类</label>
                        <select id="addCateId" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                            <option value="">请选择店铺分类</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺名称</label>
                        <input type="text" id="addName" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入店铺名称">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">销量</label>
                        <input type="number" id="addSales" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入销量" value="0">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">快递限额</label>
                        <input type="number" id="addExpressLimit" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入快递限额" value="0">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">快递价格</label>
                        <input type="number" step="0.01" id="addExpressPrice" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入快递价格" value="0.00">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺描述</label>
                        <textarea id="addDesc" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入店铺描述"></textarea>
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">图片地址</label>
                        <input type="text" id="addImgUrl" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入图片地址">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺状态</label>
                        <select id="addStatus" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                            <option value="1">启用</option>
                            <option value="0">禁用</option>
                        </select>
                    </div>
                </form>
            </div>
            <div class="px-6 py-3 border-t border-gray-200 flex justify-end gap-2">
                <button onclick="closeAddModal()" class="px-3 py-1 text-sm border border-gray-300 rounded hover:bg-gray-50 text-gray-700">取消</button>
                <button onclick="submitAdd()" class="px-3 py-1 text-sm bg-primary text-white rounded hover:bg-primary/90">保存</button>
            </div>
        </div>
    </div>
</div>

<script type="text/javascript" src="/jingdong/js/jquery.min.js"></script>
<script type="text/javascript" src="/jingdong/js/bootstrap.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        // 加载店铺分类数据
        $.get('/jingdong/shopCategory/list', function(res) {
            if (res.code === 200 && res.data && res.data.length > 0) {
                const select = document.getElementById('addCateId');
                res.data.forEach(cate => {
                    const option = document.createElement('option');
                    option.value = cate.id; // 分类ID
                    option.textContent = cate.name; // 分类名称
                    select.appendChild(option);
                });
            }
        }, 'json');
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
    // 打开新增模态框
    function openAddModal() {
        document.getElementById('addCateId').value = '';
        document.getElementById('addName').value = '';
        document.getElementById('addSales').value = 0;
        document.getElementById('addExpressLimit').value = 0;
        document.getElementById('addExpressPrice').value = 0.00;
        document.getElementById('addDesc').value = '';
        document.getElementById('addImgUrl').value = '';
        document.getElementById('addStatus').value = '1';
        document.getElementById('addModal').classList.remove('hidden');
    }
    // 关闭新增模态框
    function closeAddModal() {
        document.getElementById('addModal').classList.add('hidden');
    }
    // 提交新增店铺
    function submitAdd() {
        const name = document.getElementById('addName').value.trim();
        if (!name) {
            alert('请输入店铺名称');
            return;
        }
        const data = {
            cateId: document.getElementById('addCateId').value.trim() || 0,
            name: name,
            sales: document.getElementById('addSales').value || 0,
            expressLimit: document.getElementById('addExpressLimit').value || 0,
            expressPrice: document.getElementById('addExpressPrice').value || 0.00,
            desc: document.getElementById('addDesc').value.trim(),
            imgUrl: document.getElementById('addImgUrl').value.trim(),
            status: document.getElementById('addStatus').value
        };
        $.post('/jingdong/shop/saveUpdate', data, function(res) {
            if (res.code === 200) {
                alert('新增成功');
                closeAddModal();
                location.reload();
            } else {
                alert('新增失败：' + res.msg);
            }
        }, 'json').fail(function() {
            alert('请求失败，请重试');
        });
    }
    // 打开修改模态框
    function openEditModal(id) {
        $.get('/jingdong/shop/update', {id: id}, function(shop) {
            document.getElementById('editId').value = shop.id;
            document.getElementById('editCateId').value = shop.cateId || 0;
            document.getElementById('editName').value = shop.name || '';
            document.getElementById('editSales').value = shop.sales || 0;
            document.getElementById('editExpressLimit').value = shop.expressLimit || 0;
            document.getElementById('editExpressPrice').value = shop.expressPrice || 0.00;
            document.getElementById('editDesc').value = shop.desc || '';
            document.getElementById('editImgUrl').value = shop.imgUrl || '';
            document.getElementById('editStatus').value = shop.status || 1;
            document.getElementById('editModal').classList.remove('hidden');
        }, 'json').fail(function() {
            alert('获取数据失败');
        });
    }
    // 关闭修改模态框
    function closeEditModal() {
        document.getElementById('editModal').classList.add('hidden');
    }
    // 提交修改店铺
    function submitEdit() {
        const name = document.getElementById('editName').value.trim();
        if (!name) {
            alert('请输入店铺名称');
            return;
        }
        const data = {
            id: document.getElementById('editId').value,
            cateId: document.getElementById('editCateId').value.trim() || 0,
            name: name,
            sales: document.getElementById('editSales').value || 0,
            expressLimit: document.getElementById('editExpressLimit').value || 0,
            expressPrice: document.getElementById('editExpressPrice').value || 0.00,
            desc: document.getElementById('editDesc').value.trim(),
            imgUrl: document.getElementById('editImgUrl').value.trim(),
            status: document.getElementById('editStatus').value
        };
        $.post('/jingdong/shop/saveUpdate', data, function(res) {
            if (res.code === 200) {
                alert('修改成功');
                closeEditModal();
                location.reload();
            } else {
                alert('修改失败：' + res.msg);
            }
        }, 'json').fail(function() {
            alert('请求失败');
        });
    }
    // 搜索功能（防抖）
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
    document.addEventListener('DOMContentLoaded', function() {
        let sousuo = document.getElementById("sousuo");
        sousuo.addEventListener("input", debounce(function() {
            let name = $("#sousuo").val().trim();
            if (name === "") {
                $("tbody").html('<tr><td colspan="10" class="px-4 py-16 text-center text-sm text-gray-500">请输入搜索内容</td></tr>');
                return;
            }
            $.get("/jingdong/shop/findLike?name=" + encodeURIComponent(name), function(data) {
                $("tbody").html("");
                if (data.code === 200 && data.msg && data.msg.length > 0) {
                    data.msg.forEach(item => {
                        let statusText = item.status == 1 ? '启用' : '禁用';
                        let statusClass = item.status == 1 ? 'text-success' : 'text-danger';
                        $("tbody").append(
                            `<tr>` +
                            `<td>` + (item.id || '') + `</td>` +
                            `<td>` + (item.cateId || 0) + `</td>` +
                            `<td>` + (item.name || '') + `</td>` +
                            `<td>` + (item.sales || 0) + `</td>` +
                            `<td>` + (item.expressLimit || 0) + `</td>` +
                            `<td>` + (item.expressPrice || 0.00) + `</td>` +
                            `<td class="truncate max-w-[150px]">` + (item.desc || '') + `</td>` +
                            `<td class="truncate max-w-[150px]">` + (item.imgUrl || '') + `</td>` +
                            `<td><span class="` + statusClass + `">` + statusText + `</span></td>` +
                            `<td>` +
                            `<div class="btn-group">` +
                            `<a class="btn btn-xs btn-default" href="javascript:void(0)" onclick="openEditModal(` + (item.id || 0) + `)" style="display: inline-block !important; visibility: visible !important; border: 1px solid #ccc !important; padding: 2px 5px !important;">` +
                            `编辑` +
                            `</a>` +
                            `<a class="btn btn-xs btn-default" href="javascript:void(0)" onclick="deleteById(` + (item.id || 0) + `)" style="display: inline-block !important; visibility: visible !important; border: 1px solid #ccc !important; padding: 2px 5px !important;">` +
                            `删除` +
                            `</a>` +
                            `</div>` +
                            `</td>` +
                            `</tr>`
                        );
                    });
                } else {
                    $("tbody").html('<tr><td colspan="10" class="px-4 py-16 text-center text-sm text-gray-500">未找到匹配数据</td></tr>');
                }
            }, "json").fail(function() {
                $("tbody").html('<tr><td colspan="10" class="px-4 py-16 text-center text-sm text-gray-500">搜索请求失败，请重试</td></tr>');
            });
        }, 300));
    });
    // 删除店铺
    function deleteById(id) {
        if (confirm("确定要删除该店铺吗？")) {
            $.get("/jingdong/shop/delete?id=" + id, function(data) {
                if (data.code === 200) {
                    alert(data.msg);
                    location.reload();
                } else {
                    alert(data.msg || "删除失败");
                }
            }, "json").fail(function() {
                alert("删除请求失败，请重试");
            });
        }
    }
    // 重置搜索
    function resetSearch() {
        $("#sousuo").val("");
        location.reload();
    }
</script>
</body>
</html>
