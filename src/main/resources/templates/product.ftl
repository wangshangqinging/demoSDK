<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理系统 - 产品列表管理</title>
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
        /* 表格容器横向滚动 */
        .table-scroll-container {
            overflow-x: auto;
            width: 100%;
        }
    </style>
</head>
<body class="bg-gray-50 font-sans antialiased text-gray-800 min-h-screen flex flex-col">
<!-- 顶部导航栏（保持原结构） -->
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
    <!-- 侧边栏（仅调整当前选中项） -->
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
                <li class="bg-primary/10 text-primary border-l-4 border-primary">
                    <a href="/jingdong/sell/productList" class="flex items-center px-4 py-3 text-sm rounded-lg">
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

    <!-- 遮罩层（保持原结构） -->
    <div id="sidebar-overlay" class="fixed inset-0 bg-black bg-opacity-50 z-10 hidden lg:hidden"></div>

    <!-- 主内容区域（改造为产品列表） -->
    <main class="flex-1 lg:ml-64 transition-all-300 p-4 lg:p-6">
        <div class="space-y-6">
            <div class="bg-white rounded-lg shadow-sm p-6">
                <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between mb-6">
                    <h1 class="text-2xl font-bold text-gray-800">产品列表管理</h1>
                    <button class="mt-4 sm:mt-0 px-4 py-2 bg-primary text-white rounded-lg shadow-sm hover:bg-primary/90 focus:outline-none focus:ring-2 focus:ring-primary/50 transition-all-300" onclick="openAddModal()">
                        <i class="fa fa-plus mr-2"></i>新增产品
                    </button>
                </div>

                <!-- 搜索筛选区域（调整为产品名称搜索） -->
                <div class="flex flex-col sm:flex-row gap-4 mb-6">
                    <div class="flex-1">
                        <input type="text" id="sousuo" placeholder="搜索产品名称" class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary/50 focus:border-primary">
                    </div>
                    <button type="button" onclick="resetSearch()" class="px-4 py-2 bg-gray-200 rounded">
                        <i class="fa fa-refresh"></i> 重置
                    </button>
                </div>

                <!-- 数据表格区域（优化横向滚动与列宽） -->
                <div class="border border-gray-200 rounded-lg overflow-hidden">
                    <div class="table-scroll-container" style="overflow-x: auto; scroll-behavior: smooth; -webkit-overflow-scrolling: touch;">
                        <table class="w-full min-w-[1800px]"> <!-- 适当增大最小宽度，给列更多余量 -->
                            <thead class="bg-gray-50">
                            <tr class="border-b border-gray-200">
                                <!-- 调整列宽分配：压缩短内容列，扩充长内容列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-10">id</th> <!-- 压缩id列 -->
                                <th class="px-6 py-3 text-left text-sm font-medium text-gray-700 w-30">产品名称</th> <!-- 扩充产品名称列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-15">销量</th> <!-- 压缩销量列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-15">价格</th> <!-- 微调价格列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-15">原价</th> <!-- 微调原价列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-15">库存</th> <!-- 压缩库存列 -->
                                <th class="px-6 py-3 text-left text-sm font-medium text-gray-700 w-35">图片地址</th> <!-- 大幅扩充图片地址列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-16">类型</th> <!-- 微调类型列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-20">商铺id</th> <!-- 微调商铺id列 -->
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-16">状态</th> <!-- 压缩状态列 -->
                                <th class="px-6 py-3 text-left text-sm font-medium text-gray-700 w-40">创建时间</th> <!-- 扩充时间列（适配完整时间格式） -->
                                <th class="px-6 py-3 text-left text-sm font-medium text-gray-700 w-40">修改时间</th> <!-- 扩充时间列 -->
                                <th class="px-6 py-3 text-left text-sm font-medium text-gray-700 w-45">操作</th> <!-- 调整操作列宽度 -->
                            </tr>
                            </thead>
                            <tbody id="tbody">
                            <#if productPage?? && productPage.content?? && (productPage.content?size > 0)>
                                <#list productPage.content as product>
                                    <tr class="border-b border-gray-200 hover:bg-gray-50 transition-all duration-300">
                                        <td class="px-4 py-3 text-sm">${product.id!""}</td>
                                        <td class="px-6 py-3 text-sm">${product.name!""}</td>
                                        <td class="px-4 py-3 text-sm">${product.sales!0}</td>
                                        <td class="px-4 py-3 text-sm">${product.price!0.00}</td>
                                        <td class="px-4 py-3 text-sm">${product.oldPrice!0.00}</td>
                                        <td class="px-4 py-3 text-sm">${product.productStock!0}</td>
                                        <!-- 图片地址列：增大最大宽度，减少截断 -->
                                        <td class="px-6 py-3 text-sm truncate max-w-[50px]">${product.imgUrl!""}</td>
                                        <td class="px-4 py-3 text-sm">${product.type!""}</td>
                                        <td class="px-4 py-3 text-sm">${product.shopId!""}</td>
                                        <td class="px-4 py-3 text-sm">
                                            <#if product.status?? && product.status == 1>
                                                <span class="text-success">启用</span>
                                            <#else>
                                                <span class="text-danger">禁用</span>
                                            </#if>
                                        </td>
                                        <td class="px-6 py-3 text-sm whitespace-nowrap">${product.createTime?string("yyyy-MM-dd HH:mm:ss")!""}</td> <!-- 强制不换行 -->
                                        <td class="px-6 py-3 text-sm whitespace-nowrap">${product.updateTime?string("yyyy-MM-dd HH:mm:ss")!""}</td> <!-- 强制不换行 -->
                                        <td class="px-6 py-3 text-sm">
                                            <a href="javascript:void(0)" onclick="openEditModal(${product.id})" class="text-primary mr-4"><i class="fa fa-pencil"></i> 编辑</a>
                                            <a href="javascript:void(0)" onclick="deleteById(${product.id})" class="text-danger"><i class="fa fa-trash"></i> 删除</a>
                                        </td>
                                    </tr>
                                </#list>
                            <#else>
                                <tr>
                                    <td colspan="13" class="px-6 py-16 text-center text-sm text-gray-500">暂无数据，请添加产品</td>
                                </tr>
                            </#if>
                            </tbody>
                        </table>
                    </div>
                </div>

                <style>
                    /* 优化滚动条样式 */
                    .table-scroll-container {
                        scrollbar-width: thin;
                        scrollbar-color: #94a3b8 #e2e8f0;
                    }
                    .table-scroll-container::-webkit-scrollbar {
                        height: 6px;
                    }
                    .table-scroll-container::-webkit-scrollbar-track {
                        background: #e2e8f0;
                        border-radius: 3px;
                    }
                    .table-scroll-container::-webkit-scrollbar-thumb {
                        background: #94a3b8;
                        border-radius: 3px;
                    }
                    .table-scroll-container::-webkit-scrollbar-thumb:hover {
                        background: #64748b;
                    }
                </style>
                <!-- 分页区域（调整为产品列表分页） -->
                <#if productPage??>
                    <div class="flex justify-start mt-6">
                        <nav class="inline-flex rounded-lg shadow-sm overflow-hidden" aria-label="分页">
                            <a href="/jingdong/sell/productList?page=${page-1}&size=20"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white border-r border-gray-200 hover:bg-gray-50 transition-all-300"
                               <#if page == 1>disabled</#if>>
                                上一页
                            </a>
                            <span class="px-4 py-2 text-sm font-medium text-white bg-primary border-r border-gray-200">
                                ${page}/${productPage.totalPages!1}
                            </span>
                            <a href="/jingdong/sell/productList?page=${page+1}&size=20"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 transition-all-300"
                               <#if page == productPage.totalPages!1>disabled</#if>>
                                下一页
                            </a>
                        </nav>
                    </div>
                </#if>
            </div>
        </div>
    </main>

    <!-- 修改产品模态框（匹配产品表字段） -->
    <div id="editModal" class="fixed inset-0 bg-black/50 z-50 hidden flex items-center justify-center p-4">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md">
            <div class="px-6 py-4 border-b border-gray-200 flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">修改产品</h3>
                <button onclick="closeEditModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="mdi mdi-close"></i>
                </button>
            </div>
            <div class="px-6 py-4 max-h-[60vh] overflow-y-auto">
                <form id="editForm">
                    <input type="hidden" id="editId">

                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">产品名称</label>
                        <input type="text" id="editName" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">销量</label>
                        <input type="number" id="editSales" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">价格</label>
                        <input type="number" step="0.01" id="editPrice" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">原价</label>
                        <input type="number" step="0.01" id="editOldPrice" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">库存</label>
                        <input type="number" id="editProductStock" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">图片地址</label>
                        <input type="text" id="editImgUrl" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <input type="hidden" id="editType">
                    <input type="hidden" id="editShopId">
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">产品状态</label>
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

    <!-- 新增产品模态框（匹配产品表字段） -->
    <div id="addModal" class="fixed inset-0 bg-black/50 z-50 hidden flex items-center justify-center p-4">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md">
            <div class="px-6 py-4 border-b border-gray-200 flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">新增产品</h3>
                <button onclick="closeAddModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="mdi mdi-close"></i>
                </button>
            </div>
            <div class="px-6 py-4 max-h-[60vh] overflow-y-auto">
                <form id="addForm">
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">产品名称</label>
                        <input type="text" id="addName" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入产品名称">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">销量</label>
                        <input type="number" id="addSales" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入销量" value="0">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">价格</label>
                        <input type="number" step="0.01" id="addPrice" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入价格" value="0.00">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">原价</label>
                        <input type="number" step="0.01" id="addOldPrice" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入原价" value="0.00">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">库存</label>
                        <input type="number" id="addProductStock" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入库存" value="0">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">图片地址</label>
                        <input type="text" id="addImgUrl" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入图片地址">
                    </div>
                    <!-- 新增产品模态框中的商铺选择 -->
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">所属商铺</label>
                        <select id="addShopId" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                            <option value="">请选择商铺</option>
                            <!-- 动态加载商铺列表 -->
                        </select>
                    </div>
                    <!-- 新增产品模态框中的类型选择（联动商铺） -->
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">产品类型</label>
                        <select id="addType" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" disabled>
                            <option value="">请先选择商铺</option>
                            <!-- 联动加载对应商铺的类型列表 -->
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">产品状态</label>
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
        // 页面加载时绑定商铺选择的联动事件（加载产品类型）
        const addShopIdSelect = document.getElementById('addShopId');
        const addTypeSelect = document.getElementById('addType');

        addShopIdSelect.addEventListener('change', function() {
            const shopId = this.value;
            addTypeSelect.innerHTML = '<option value="">加载中...</option>';
            addTypeSelect.disabled = true;

            if (shopId) {
                // 加载对应商铺的产品类型列表
                $.get('/jingdong/productCategory/list', {shopId: shopId}, function(typeList) {
                    addTypeSelect.innerHTML = '<option value="">请选择类型</option>';
                    if (typeList.code === 200 && typeList.data && typeList.data.length > 0) {
                        typeList.data.forEach(productType => {
                            const option = document.createElement('option');
                            option.value = productType.type; // 若类型用ID传值，改为type.id；若用名称，保持type.name
                            option.textContent = productType.name; // 显示类型名称
                            addTypeSelect.appendChild(option);
                        });
                        addTypeSelect.disabled = false;
                    } else {
                        addTypeSelect.innerHTML = '<option value="">该商铺暂无类型</option>';
                    }
                }, 'json').fail(function() {
                    addTypeSelect.innerHTML = '<option value="">加载类型失败</option>';
                });
            } else {
                addTypeSelect.innerHTML = '<option value="">请先选择商铺</option>';
            }
        });
        // 侧边栏切换（保持原逻辑）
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

        // 顶部导航栏滚动效果（保持原逻辑）
        const header = document.querySelector('header');
        window.addEventListener('scroll', function() {
            if (window.scrollY > 10) {
                header.classList.add('shadow');
            } else {
                header.classList.remove('shadow');
            }
        });
    });

    // 打开新增产品模态框
    function openAddModal() {
        // 重置表单数据
        document.getElementById('addName').value = '';
        document.getElementById('addSales').value = 0;
        document.getElementById('addPrice').value = 0.00;
        document.getElementById('addOldPrice').value = 0.00;
        document.getElementById('addProductStock').value = 0;
        document.getElementById('addImgUrl').value = '';
        document.getElementById('addStatus').value = '1';

        // 重置商铺和类型选择框
        const addShopIdSelect = document.getElementById('addShopId');
        addShopIdSelect.innerHTML = '<option value="">请选择商铺</option>';
        const addTypeSelect = document.getElementById('addType');
        addTypeSelect.innerHTML = '<option value="">请先选择商铺</option>';
        addTypeSelect.disabled = true;

        // 加载商铺列表（JPA返回Shop实体，包含id和name字段）
        $.get('/jingdong/shop/list', function(res) {
            if (res.code === 200 && res.data && res.data.length > 0) {
                res.data.forEach(shop => {
                    const option = document.createElement('option');
                    option.value = shop.id; // 商铺ID（传值用）
                    option.textContent = shop.name; // 显示商铺名称
                    addShopIdSelect.appendChild(option);
                });
            }
        }, 'json').fail(function() {
            alert('加载商铺列表失败');
        });

        // 仅显示一次模态框（移除重复的classList.remove）
        document.getElementById('addModal').classList.remove('hidden');
    }

    // 关闭新增产品模态框
    function closeAddModal() {
        document.getElementById('addModal').classList.add('hidden');
    }

    // 提交新增产品
    function submitAdd() {
        const name = document.getElementById('addName').value.trim();
        const shopId = document.getElementById('addShopId').value.trim();
        const type = document.getElementById('addType').value.trim(); // 新增类型校验

        if (!name) {
            alert('请输入产品名称');
            return;
        }
        if (!shopId) {
            alert('请选择所属商铺'); // 提示改为“选择”而非“输入”
            return;
        }
        if (!type) {
            alert('请选择产品类型'); // 新增类型非空校验
            return;
        }

        const data = {
            name: name,
            sales: document.getElementById('addSales').value || 0,
            price: document.getElementById('addPrice').value || 0.00,
            oldPrice: document.getElementById('addOldPrice').value || 0.00,
            productStock: document.getElementById('addProductStock').value || 0,
            imgUrl: document.getElementById('addImgUrl').value.trim(),
            type: type, // 下拉选择的类型值（ID或名称，与后端一致）
            shopId: shopId, // 下拉选择的商铺ID
            status: document.getElementById('addStatus').value
        };

        $.post('/jingdong/product/saveUpdate', data, function(res) {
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

    // 打开修改产品模态框
    function openEditModal(id) {
        $.get('/jingdong/product/update', {id: id}, function(product) {
            document.getElementById('editId').value = product.id;
            document.getElementById('editName').value = product.name || '';
            document.getElementById('editSales').value = product.sales || 0;
            document.getElementById('editPrice').value = product.price || 0.00;
            document.getElementById('editOldPrice').value = product.oldPrice || 0.00;
            document.getElementById('editProductStock').value = product.productStock || 0;
            document.getElementById('editImgUrl').value = product.imgUrl || '';
            document.getElementById('editType').value = product.type || '';
            document.getElementById('editShopId').value = product.shopId || '';
            document.getElementById('editStatus').value = product.status || 1;
            document.getElementById('editModal').classList.remove('hidden');
        }, 'json').fail(function() {
            alert('获取数据失败');
        });
    }

    // 关闭修改产品模态框
    function closeEditModal() {
        document.getElementById('editModal').classList.add('hidden');
    }

    // 提交修改产品
    function submitEdit() {
        const name = document.getElementById('editName').value.trim();
        const shopId = document.getElementById('editShopId').value.trim();
        if (!name) {
            alert('请输入产品名称');
            return;
        }
        if (!shopId) {
            alert('请输入所属商铺id');
            return;
        }
        const data = {
            id: document.getElementById('editId').value,
            name: name,
            sales: document.getElementById('editSales').value || 0,
            price: document.getElementById('editPrice').value || 0.00,
            oldPrice: document.getElementById('editOldPrice').value || 0.00,
            productStock: document.getElementById('editProductStock').value || 0,
            imgUrl: document.getElementById('editImgUrl').value.trim(),
            type: document.getElementById('editType').value.trim(),
            shopId: shopId,
            status: document.getElementById('editStatus').value
        };
        $.post('/jingdong/product/saveUpdate', data, function(res) {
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

    // 搜索功能（防抖，调整为产品搜索）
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
                $("tbody").html('<tr><td colspan="13" class="px-4 py-16 text-center text-sm text-gray-500">请输入搜索内容</td></tr>');
                return;
            }
            $.get("/jingdong/product/findLike?name=" + encodeURIComponent(name), function(data) {
                $("tbody").html("");
                if (data.code === 200 && data.msg && data.msg.length > 0) {
                    data.msg.forEach(item => {
                        let statusText = item.status == 1 ? '启用' : '禁用';
                        let statusClass = item.status == 1 ? 'text-success' : 'text-danger';
                        $("tbody").append(
                            `<tr>` +
                            `<td>` + (item.id || '') + `</td>` +
                            `<td>` + (item.name || '') + `</td>` +
                            `<td>` + (item.sales || 0) + `</td>` +
                            `<td>` + (item.price || 0.00) + `</td>` +
                            `<td>` + (item.oldPrice || 0.00) + `</td>` +
                            `<td>` + (item.productStock || 0) + `</td>` +
                            `<td class="truncate max-w-[150px]">` + (item.imgUrl || '') + `</td>` +
                            `<td>` + (item.type || '') + `</td>` +
                            `<td>` + (item.shopId || '') + `</td>` +
                            `<td><span class="` + statusClass + `">` + statusText + `</span></td>` +
                            `<td>` + (item.createTime || '--') + `</td>` +
                            `<td>` + (item.updateTime || '--') + `</td>` +
                            `<td>` +
                            `<a href="javascript:void(0)" onclick="openEditModal(` + (item.id || 0) + `)" class="text-primary"><<i class="fa fa-pencil"></</i> 编辑</a>` +
                            `<a href="javascript:void(0)" onclick="deleteById(` + (item.id || 0) + `)" class="text-danger ml-2"><<i class="fa fa-trash"></</i> 删除</a>` +
                            `</td>` +
                            `</tr>`
                        );
                    });
                } else {
                    $("tbody").html('<tr><td colspan="13" class="px-4 py-16 text-center text-sm text-gray-500">未找到匹配数据</td></tr>');
                }
            }, "json").fail(function() {
                $("tbody").html('<tr><td colspan="13" class="px-4 py-16 text-center text-sm text-gray-500">搜索请求失败，请重试</td></tr>');
            });
        }, 300));
    });

    // 删除产品
    function deleteById(id) {
        if (confirm("确定要删除该产品吗？")) {
            $.get("/jingdong/product/delete?id=" + id, function(data) {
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
