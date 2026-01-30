<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理系统 - 控制台</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">

    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                        success: '#00B42A',
                        warning: '#FF7D00',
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
                <span class="absolute top-0 right-0 w-2 h-2 bg-danger rounded-full"></span>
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
                <h1 class="text-2xl font-bold text-gray-800 mb-4">控制台</h1>
                <p class="text-gray-500">欢迎使用管理系统，这是您的控制台页面。</p>
                <!-- 新增位置显示区域 -->
                <div class="mt-4 p-3 bg-blue-50 rounded-md">
                    <p class="text-gray-600 font-medium">您的当前位置（详细信息）：</p>
                    <div id="locationInfo" class="text-blue-600 mt-2"></div>
                </div>
            </div>

            <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
                <div class="bg-white rounded-lg shadow-sm p-6">
                    <div class="flex items-center justify-between">
                        <div>
                            <p class="text-sm text-gray-500 mb-1">用户总数</p>
                            <h3 class="text-2xl font-bold text-gray-800">1,258</h3>
                        </div>
                        <div class="w-12 h-12 rounded-full bg-primary/10 flex items-center justify-center text-primary">
                            <i class="fa fa-users text-xl"></i>
                        </div>
                    </div>
                    <div class="mt-4 flex items-center text-sm">
              <span class="text-success flex items-center">
                <i class="fa fa-arrow-up mr-1"></i> 12.5%
              </span>
                        <span class="text-gray-500 ml-2">本月</span>
                    </div>
                </div>

                <div class="bg-white rounded-lg shadow-sm p-6">
                    <div class="flex items-center justify-between">
                        <div>
                            <p class="text-sm text-gray-500 mb-1">店铺总数</p>
                            <h3 class="text-2xl font-bold text-gray-800">256</h3>
                        </div>
                        <div class="w-12 h-12 rounded-full bg-success/10 flex items-center justify-center text-success">
                            <i class="fa fa-shopping-bag text-xl"></i>
                        </div>
                    </div>
                    <div class="mt-4 flex items-center text-sm">
              <span class="text-success flex items-center">
                <i class="fa fa-arrow-up mr-1"></i> 8.2%
              </span>
                        <span class="text-gray-500 ml-2">本月</span>
                    </div>
                </div>

                <div class="bg-white rounded-lg shadow-sm p-6">
                    <div class="flex items-center justify-between">
                        <div>
                            <p class="text-sm text-gray-500 mb-1">商品总数</p>
                            <h3 class="text-2xl font-bold text-gray-800">5,689</h3>
                        </div>
                        <div class="w-12 h-12 rounded-full bg-warning/10 flex items-center justify-center text-warning">
                            <i class="fa fa-shopping-cart text-xl"></i>
                        </div>
                    </div>
                    <div class="mt-4 flex items-center text-sm">
              <span class="text-success flex items-center">
                <i class="fa fa-arrow-up mr-1"></i> 15.7%
              </span>
                        <span class="text-gray-500 ml-2">本月</span>
                    </div>
                </div>

                <div class="bg-white rounded-lg shadow-sm p-6">
                    <div class="flex items-center justify-between">
                        <div>
                            <p class="text-sm text-gray-500 mb-1">订单总数</p>
                            <h3 class="text-2xl font-bold text-gray-800">12,890</h3>
                        </div>
                        <div class="w-12 h-12 rounded-full bg-danger/10 flex items-center justify-center text-danger">
                            <i class="fa fa-file-text-o text-xl"></i>
                        </div>
                    </div>
                    <div class="mt-4 flex items-center text-sm">
              <span class="text-danger flex items-center">
                <i class="fa fa-arrow-down mr-1"></i> 3.1%
              </span>
                        <span class="text-gray-500 ml-2">本月</span>
                    </div>
                </div>
            </div>
        </div>
    </main>
</div>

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

        // 新增：请求位置信息
        fetchLocation();
    });
    // 封装获取位置的函数
    function fetchLocation() {
        fetch('/jingdong/baidu/address')
            .then(response => {
                if (!response.ok) throw new Error('请求失败，状态码：' + response.status);
                return response.json();
            })
            .then(data => {
                let locationText = '';
                if (data.status === 0) { // 百度API成功状态码
                    const content = data.content;
                    const addressDetail = content.address_detail; // 详细地址信息
                    // 提取省、市、区、街道（如果有）
                    const province = addressDetail.province || '未知省份';
                    const city = addressDetail.city || '未知城市';
                    const district = addressDetail.district || '未知区域';
                    const street = addressDetail.street || '未知街道';
                    // 提取经纬度
                    const point = content.point;
                    const lng = point.x || '未知经度';
                    const lat = point.y || '未知纬度';

                    // 拼接详细信息
                    // 拼接详细信息（采用指定的字符串拼接形式）
                    locationText =
                        '<div>' + '省份：' + (province || '未知省份') + '</div>' +
                        '<div>' + '城市：' + (city || '未知城市') + '</div>' +
                        '<div>' + '区域：' + (district || '未知区域') + '</div>' +
                        '<div>' + '街道：' + (street || '未知街道') + '</div>' +
                        '<div>' + '经纬度：' + (lng || '未知经度') + ', ' + (lat || '未知纬度') + '</div>';
                } else {
                    locationText = '获取位置失败：' + (data.msg || '未知错误');
                }
                // 用innerHTML渲染（支持换行）
                document.getElementById('locationInfo').innerHTML = locationText;
            })
            .catch(error => {
                console.error('获取位置出错：', error);
                document.getElementById('locationInfo').textContent = '获取位置失败，请稍后重试';
            });
    }
</script>
</body>
</html>
