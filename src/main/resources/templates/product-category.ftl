<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理系统 - 商品分类列表管理</title>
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
                <li class="bg-primary/10 text-primary border-l-4 border-primary">
                    <a href="/jingdong/sell/admin" class="flex items-center px-4 py-3 text-sm rounded-lg">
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
                <li class="bg-primary/10 text-primary border-l-4 border-primary">
                    <a href="/jingdong/sell/product" class="flex items-center px-4 py-3 text-sm rounded-lg">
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
                    <h1 class="text-2xl font-bold text-gray-800">商品分类列表管理</h1>
                    <button class="mt-4 sm:mt-0 px-4 py-2 bg-primary text-white rounded-lg shadow-sm hover:bg-primary/90 focus:outline-none focus:ring-2 focus:ring-primary/50 transition-all-300" onclick="openAddModal()">
                        <i class="fa fa-plus mr-2"></i>新增分类
                    </button>
                </div>

                <!-- 搜索筛选区域 -->
                <div class="flex flex-col sm:flex-row gap-4 mb-6">
                    <div class="flex-1">
                        <input type="text" id="sousuo" placeholder="搜索分类名称" class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary/50 focus:border-primary">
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
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-12">id</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-20">店铺ID</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-24">分类名称</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-20">类型标识</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-20">状态</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-36">创建时间</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-36">修改时间</th>
                                <th class="px-4 py-3 text-left text-sm font-medium text-gray-700 w-32">操作</th>
                            </tr>
                            </thead>
                            <tbody id="tbody">
                            <#if productCategoryPage?? && productCategoryPage.content?? && (productCategoryPage.content?size > 0)>
                                <#list productCategoryPage.content as category>
                                    <tr class="border-b border-gray-200 hover:bg-gray-50 transition-all-300">
                                        <td class="px-4 py-3 text-sm">${category.id!""}</td>
                                        <td class="px-4 py-3 text-sm">${category.shopId!""}</td>
                                        <td class="px-4 py-3 text-sm">${category.name!""}</td>
                                        <td class="px-4 py-3 text-sm">${category.type!""}</td>
                                        <td class="px-4 py-3 text-sm">
                                            <#if category.status?? && category.status == 1>
                                                <span class="text-success">启用</span>
                                            <#else>
                                                <span class="text-danger">禁用</span>
                                            </#if>
                                        </td>
                                        <!-- 渲染创建时间（格式化） -->
                                        <td class="px-4 py-3 text-sm">
                                            <#if category.createTime??>
                                                ${category.createTime?string("yyyy-MM-dd HH:mm:ss")}
                                            <#else>
                                                --
                                            </#if>
                                        </td>
                                        <!-- 渲染修改时间（格式化） -->
                                        <td class="px-4 py-3 text-sm">
                                            <#if category.updateTime??>
                                                ${category.updateTime?string("yyyy-MM-dd HH:mm:ss")}
                                            <#else>
                                                --
                                            </#if>
                                        </td>
                                        <td class="px-4 py-3 text-sm">
                                            <a href="javascript:void(0)" onclick="openEditModal(${category.id})" class="text-primary">
                                                <i class="fa fa-pencil"></i> 编辑
                                            </a>
                                            <a href="javascript:void(0)" onclick="deleteById(${category.id})" class="text-danger ml-2">
                                                <i class="fa fa-trash"></i> 删除
                                            </a>
                                        </td>
                                    </tr>
                                </#list>
                            <#else>
                                <tr>
                                    <td colspan="8" class="px-4 py-16 text-center text-sm text-gray-500">暂无数据，请添加商品分类</td>
                                </tr>
                            </#if>
                            </tbody>
                        </table>
                    </div>
                </div>

                <!-- 分页区域 -->
                <#if productCategoryPage??>
                    <div class="flex justify-start mt-6">
                        <nav class="inline-flex rounded-lg shadow-sm overflow-hidden" aria-label="分页">
                            <a href="/jingdong/sell/productCategory?page=${page-1}&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white border-r border-gray-200 hover:bg-gray-50 transition-all-300"
                               <#if page == 1>disabled</#if>>
                                上一页
                            </a>
                            <span class="px-4 py-2 text-sm font-medium text-white bg-primary border-r border-gray-200">
                                ${page}/${productCategoryPage.totalPages!1}
                            </span>
                            <a href="/jingdong/sell/productCategory?page=${page+1}&size=8"
                               class="px-4 py-2 text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 transition-all-300"
                               <#if page == productCategoryPage.totalPages!1>disabled</#if>>
                                下一页
                            </a>
                        </nav>
                    </div>
                </#if>
            </div>
        </div>
    </main>
    <!-- 修改分类模态框 -->
    <div id="editModal" class="fixed inset-0 bg-black/50 z-50 hidden flex items-center justify-center p-4">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md">
            <div class="px-6 py-4 border-b border-gray-200 flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">修改商品分类</h3>
                <button onclick="closeEditModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="fa fa-times"></i>
                </button>
            </div>
            <div class="px-6 py-4">
                <form id="editForm">
                    <input type="hidden" id="editId">
                    <input type="hidden" id="editShopId">
<#--                    <div class="mb-3">-->
<#--                        <label class="block text-sm text-gray-700 mb-1">店铺ID</label>-->
<#--                        <input type="text" id="editShopId" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">-->
<#--                    </div>-->
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">分类名称</label>
                        <input type="text" id="editName" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">类型标识</label>
                        <input type="text" id="editType" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">分类状态</label>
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
    <!-- 新增分类模态框 -->
    <div id="addModal" class="fixed inset-0 bg-black/50 z-50 hidden flex items-center justify-center p-4">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md">
            <div class="px-6 py-4 border-b border-gray-200 flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">新增商品分类</h3>
                <button onclick="closeAddModal()" class="text-gray-500 hover:text-gray-700">
                    <i class="fa fa-times"></i>
                </button>
            </div>
            <div class="px-6 py-4">
                <form id="addForm">
<#--                    <div class="mb-3">-->
<#--                        <label class="block text-sm text-gray-700 mb-1">店铺ID</label>-->
<#--                        <input type="text" id="addShopId" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入店铺ID">-->
<#--                    </div>-->
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">店铺名称</label>
                        <select id="addShopId" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm">
                            <option value="">请选择店铺</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">分类名称</label>
                        <input type="text" id="addName" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入分类名称">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">类型标识</label>
                        <input type="text" id="addType" class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-primary focus:border-primary text-sm" placeholder="请输入类型标识">
                    </div>
                    <div class="mb-3">
                        <label class="block text-sm text-gray-700 mb-1">分类状态</label>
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
        $.get('/jingdong/shop/list', function(res) {
            if (res.code === 200 && res.data && res.data.length > 0) {
                const select = document.getElementById('addShopId');
                res.data.forEach(shop => {
                    const option = document.createElement('option');
                    option.value = shop.id; // 分类ID
                    option.textContent = shop.name; // 分类名称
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
        // 清空表单数据
        document.getElementById('addShopId').value = '';
        document.getElementById('addName').value = '';
        document.getElementById('addType').value = '';
        document.getElementById('addStatus').value = '1'; // 默认启用
        document.getElementById('addModal').classList.remove('hidden');
    }
    // 关闭新增模态框
    function closeAddModal() {
        document.getElementById('addModal').classList.add('hidden');
    }

    // 提交新增分类
    function submitAdd() {
        // 获取下拉选择框的店铺ID（原代码是获取输入框，需改为下拉框ID）
        const shopId = document.getElementById('addShopId').value;
        // const shopId = document.getElementById('addShopId').value.trim();
        const name = document.getElementById('addName').value.trim();
        if (!shopId) {
            alert('请输入店铺ID');
            return;
        }
        if (!name) {
            alert('请输入分类名称');
            return;
        }
        const data = {
            shopId: shopId,
            name: name,
            type: document.getElementById('addType').value.trim(),
            status: document.getElementById('addStatus').value
        };
        // 调用新增接口（替换为你的实际接口地址）
        $.post('/jingdong/productCategory/saveUpdate', data, function(res) {
            if (res.code === 200) {
                alert('新增成功');
                closeAddModal();
                location.reload(); // 刷新页面显示新数据
            } else {
                alert('新增失败：' + res.msg);
            }
        }, 'json').fail(function() {
            alert('请求失败，请重试');
        });
    }
    // 打开修改模态框
    function openEditModal(id) {
        $.get('/jingdong/productCategory/update', {id: id}, function(category) {
            document.getElementById('editId').value = category.id;
            document.getElementById('editShopId').value = category.shopId || '';
            document.getElementById('editName').value = category.name || '';
            document.getElementById('editType').value = category.type || '';
            document.getElementById('editStatus').value = category.status || 1;
            document.getElementById('editModal').classList.remove('hidden');
        }, 'json').fail(function() {
            alert('获取数据失败');
        });
    }

    // 关闭模态框
    function closeEditModal() {
        document.getElementById('editModal').classList.add('hidden');
    }

    // 提交修改
    function submitEdit() {
        const data = {
            id: document.getElementById('editId').value,
            shopId: document.getElementById('editShopId').value,
            name: document.getElementById('editName').value,
            type: document.getElementById('editType').value,
            status: document.getElementById('editStatus').value
        };
        $.post('/jingdong/productCategory/saveUpdate', data, function(res) {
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
                $("tbody").html('<tr><td colspan="8" class="px-4 py-16 text-center text-sm text-gray-500">请输入搜索内容</td></tr>');
                return;
            }
            $.get("/jingdong/productCategory/findLike?name=" + encodeURIComponent(name), function(data) {
                $("tbody").html("");
                if (data.code === 200 && data.msg && data.msg.length > 0) {
                    data.msg.forEach(item => {
                        let statusText = item.status == 1 ? '启用' : '禁用';
                        let statusClass = item.status == 1 ? 'text-success' : 'text-danger';
                        $("tbody").append(
                            `<tr>` +
                            `<td>` + (item.id || '') + `</td>` +
                            `<td>` + (item.shopId || '') + `</td>` +
                            `<td>` + (item.name || '') + `</td>` +
                            `<td>` + (item.type || '') + `</td>` +
                            `<td><span class="` + statusClass + `">` + statusText + `</span></td>` +
                            `<td>` + (item.createTime || '--') + `</td>` +
                            `<td>` + (item.updateTime || '--') + `</td>` +
                            `<td>` +
                            `<a href="javascript:void(0)" onclick="openEditModal(` + (item.id || 0) + `)" class="text-primary"><i class="fa fa-pencil"></i> 编辑</a>` +
                            `<a href="javascript:void(0)" onclick="deleteById(` + (item.id || 0) + `)" class="text-danger ml-2"><i class="fa fa-trash"></i> 删除</a>` +
                            `</td>` +
                            `</tr>`
                        );
                    });
                } else {
                    $("tbody").html('<tr><td colspan="8" class="px-4 py-16 text-center text-sm text-gray-500">未找到匹配数据</td></tr>');
                }
            }, "json").fail(function() {
                $("tbody").html('<tr><td colspan="8" class="px-4 py-16 text-center text-sm text-gray-500">搜索请求失败，请重试</td></tr>');
            });
        }, 300));
    });

    // 删除分类
    function deleteById(id) {
        if (confirm("确定要删除该分类吗？")) {
            $.get("/jingdong/productCategory/delete?id=" + id, function(data) {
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
