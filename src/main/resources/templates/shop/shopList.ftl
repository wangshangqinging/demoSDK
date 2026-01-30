<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
    <title>卖家管理系统</title>
    <link rel="icon" href="favicon.ico" type="image/ico">
    <meta name="author" content="yinqi">
    <link href="/jingdong/css/bootstrap.min.css" rel="stylesheet">
    <link href="/jingdong/css/materialdesignicons.min.css" rel="stylesheet">
    <link href="/jingdong/css/style.min.css" rel="stylesheet">
</head>

<body>
<div class="lyear-layout-web">
    <div class="lyear-layout-container">
        <!--左侧导航-->
        <aside class="lyear-layout-sidebar">

            <!-- logo -->
            <div id="logo" class="sidebar-header">
                <a href="index.html"><img src="images/logo-sidebar.png" title="卖家后台管理系统" alt="卖家后台管理系统" /></a>
            </div>

            <div class="lyear-layout-sidebar-scroll">

                <nav class="sidebar-main">
                    <ul class="nav nav-drawer">
                        <li class="nav-item nav-item-has-subnav active">
                            <a href="javascript:void(0)"><i class="mdi mdi-file-outline"></i>地址管理</a>
                            <ul class="nav nav-subnav">
                                <li class="active"> <a href="/jingdong/address/getAll">用户地址</a> </li>
                                <#--                <li class="active"> <a href="/jingdong/address/update">修改页面</a> </li>-->
                            </ul>
                        </li>
                        <li class="nav-item nav-item-has-subnav active open">
                            <a href="javascript:void(1)"><i class="mdi mdi-file-outline"></i>店铺管理</a>
                            <ul class="nav nav-subnav">
                                <li class="active"> <a href="/jingdong/sell/getShopList">店铺列表</a> </li>
                                <li class="active"> <a href=" ">修改页面</a> </li>
                            </ul>
                        </li>
                        <li class="nav-item nav-item-has-subnav active">
                            <a href="javascript:void(2)"><i class="mdi mdi-file-outline"></i>商品分类管理</a>
                            <ul class="nav nav-subnav">
                                <li class="active"> <a href="">商品分类列表</a> </li>
                                <li class="active"> <a href="">修改页面</a> </li>
                            </ul>
                        </li>
                        <li class="nav-item nav-item-has-subnav active">
                            <a href="javascript:void(3)"><i class="mdi mdi-file-outline"></i>商品管理</a>
                            <ul class="nav nav-subnav">
                                <li class="active"> <a href="">商品列表</a> </li>
                                <li class="active"> <a href="">修改页面</a> </li>
                            </ul>
                        </li>
                    </ul>
                </nav>
            </div>

        </aside>
        <!--End 左侧导航-->

        <!--头部信息-->
        <header class="lyear-layout-header">

            <nav class="navbar navbar-default">
                <div class="topbar">
                    <div class="topbar-left">
                        <div class="lyear-aside-toggler">
                            <span class="lyear-toggler-bar"></span>
                            <span class="lyear-toggler-bar"></span>
                            <span class="lyear-toggler-bar"></span>
                        </div>
                        <span class="navbar-page-title"> 店铺管理 </span>
                    </div>
                    <ul class="topbar-right">
                        <li class="dropdown dropdown-profile">
                            <a href="javascript:void(0)" data-toggle="dropdown">
                                <span>个人信息<span class="caret"></span></span>
                            </a>
                            <ul class="dropdown-menu dropdown-menu-right">
                                <li> <a href="lyear_pages_profile.html"><i class="mdi mdi-account"></i> 个人信息</a> </li>
                                <li> <a href="lyear_pages_edit_pwd.html"><i class="mdi mdi-lock-outline"></i> 修改密码</a> </li>
                                <li class="divider"></li>
                                <li> <a href="lyear_pages_login.html"><i class="mdi mdi-logout-variant"></i> 退出登录</a> </li>
                            </ul>
                        </li>
                    </ul>
                </div>
            </nav>

        </header>
        <!--End 头部信息-->

        <!--页面主要内容-->
        <main class="lyear-layout-content">

            <div class="container-fluid">

                <div class="row">
                    <div class="col-lg-12">
                        <div class="card">
                            <div class="card-toolbar clearfix">
                                <div class="input-group">
                                    <input type="text" id="sousuo" class="form-control" value="" name="keyword" placeholder="请输入名称">
                                    <button class="" type="button" id="">输入店铺查询</button>
                                </div>
                                <div class="toolbar-btn-action">
                                    <a class="btn btn-primary m-r-5" href="#!"><i class="mdi mdi-plus"></i> 新增</a>
                                </div>
                            </div>
                            <div class="card-body">

                                <div class="table-responsive">
                                    <table class="table table-bordered">
                                        <thead>
                                        <tr>
                                            <th>id</th>
                                            <th>用户id</th>
                                            <th>收货人</th>
                                            <th>手机号</th>
                                            <th>城市</th>
                                            <th>地址详情</th>
                                            <th>门牌号</th>
                                            <th>默认</th>
                                            <th>操作</th>
                                        </tr>
                                        </thead>
                                        <tbody id="tbody">
                                        <#list addressPage.content as address>
                                            <tr>
                                                <td>${address.id}</td>
                                                <td>${address.userId}</td>
                                                <td>${address.realName}</td>
                                                <td>${address.mobile}</td>
                                                <td>${address.city}</td>
                                                <td>${address.area}</td>
                                                <td>${address.house}</td>
                                                <td><font class="text-success">${address.isDefault}</font></td>
                                                <td>
                                                    <div class="btn-group">
                                                        <a class="btn btn-xs btn-default" href="/jingdong/address/update?id=${address.id}" title="编辑" data-toggle="tooltip"><i class="mdi mdi-pencil"></i></a>
                                                        <a class="btn btn-xs btn-default" href="#!" title="查看" data-toggle="tooltip"><i class="mdi mdi-eye"></i></a>
                                                        <a class="btn btn-xs btn-default" href="javascript:(0)" title="删除" onclick="deleteById(${address.id})" data-toggle="tooltip"><i class="mdi mdi-window-close"></i></a>
                                                    </div>
                                                </td>
                                            </tr>
                                        </#list>
                                        </tbody>
                                    </table>
                                </div>
                                <ul class="pagination">
                                    <li><a href="http://localhost:8080/jingdong/address/getAll?page=${  ((page-1)<1)?string("1",(page-1)+"")  }">«</a></li>
                                    <li class="active"><span>${page}/${addressPage.getTotalPages()}</span></li>
                                    <li><a href="http://localhost:8080/jingdong/address/getAll?page=${((page+1)>addressPage.totalPages)?string(addressPage.totalPages+"",(page+1)+"")}">»</a></li>
                                </ul>

                            </div>
                        </div>
                    </div>

                </div>

            </div>

        </main>
        <!--End 页面主要内容-->
    </div>
</div>

<script type="text/javascript" src="/jingdong/js/jquery.min.js"></script>
<script type="text/javascript" src="/jingdong/js/bootstrap.min.js"></script>
<script type="text/javascript" src="/jingdong/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/jingdong/js/main.min.js"></script>
<script type="text/javascript">

    $(function(){
        $('.search-bar .dropdown-menu a').click(function() {
            var field = $(this).data('field') || '';
            $('#search-field').val(field);
            $('#search-btn').html($(this).text() + ' <span class="caret"></span>');
        });
    });
</script>
</body>
</html>
