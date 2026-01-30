<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
<title>卖家管理系统</title>
<link rel="icon" href="favicon.ico" type="image/ico">
<meta name="keywords" content="LightYear,光年,后台模板,后台管理系统,光年HTML模板">
<meta name="description" content="LightYear是一个基于Bootstrap v3.3.7的后台管理系统的HTML模板。">
<meta name="author" content="yinqi">
<link href="/jingdong/css/bootstrap.min.css" rel="stylesheet">
<link href="/jingdong/css/materialdesignicons.min.css" rel="stylesheet">
<!--标签插件-->
<link rel="stylesheet" href="/jingdong/js/jquery-tags-input/jquery.tagsinput.min.css">
<link href="/jingdong/css/style.min.css" rel="stylesheet">
</head>

<body>
<div class="lyear-layout-web">
  <div class="lyear-layout-container">
    <!--左侧导航-->
    <aside class="lyear-layout-sidebar">

      <!-- logo -->
      <div id="logo" class="sidebar-header">
        <a href="index.html"><img src="images/logo-sidebar.png" title="LightYear" alt="LightYear" /></a>
      </div>
      <div class="lyear-layout-sidebar-scroll">

        <nav class="sidebar-main">
          <ul class="nav nav-drawer">
            <li class="nav-item nav-item-has-subnav active open">
              <a href="javascript:void(0)"><i class="mdi mdi-file-outline"></i>地址管理</a>
              <ul class="nav nav-subnav">
                <li class="active"> <a href="/jingdong/address/getAll">用户地址</a> </li>
<#--                <li class="active"> <a href="/jingdong/address/update">修改页面</a> </li>-->
              </ul>
            </li>
            <li class="nav-item nav-item-has-subnav active">
              <a href="javascript:void(0)"><i class="mdi mdi-file-outline"></i>店铺管理</a>
              <ul class="nav nav-subnav">
                <li class="active"> <a href=" ">店铺列表</a> </li>
                <li class="active"> <a href=" ">修改页面</a> </li>
              </ul>
            </li>
            <li class="nav-item nav-item-has-subnav active">
              <a href="javascript:void(0)"><i class="mdi mdi-file-outline"></i>商品分类管理</a>
              <ul class="nav nav-subnav">
                <li class="active"> <a href="">商品分类列表</a> </li>
                <li class="active"> <a href="">修改页面</a> </li>
              </ul>
            </li>
            <li class="nav-item nav-item-has-subnav active">
              <a href="javascript:void(0)"><i class="mdi mdi-file-outline"></i>商品管理</a>
              <ul class="nav nav-subnav">
                <li class="active"> <a href="">商品列表</a> </li>
                <li class="active"> <a href="">修改页面</a> </li>
              </ul>
            </li>
          </ul>
        </nav>

        <div class="sidebar-footer">
          <p class="copyright">Copyright &copy; 2019. <a target="_blank" href="http://lyear.itshubao.com">IT书包</a> All rights reserved.</p>
        </div>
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
            <span class="navbar-page-title">用户地址信息修改</span>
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
              <div class="card-body">

                <form action="/jingdong/address/updateAction" method="post" class="row">

                  <input type="text" name="id" value="${address.id}" hidden>
                  <input type="text" name="userId" value="${address.userId}" hidden>
                  <input type="text" name="createTime" value="${address.createTime}" hidden>
                  <input type="text" name="updateTime" value="${address.updateTime}" hidden>


                  <div class="form-group col-md-12">
                    <label for="realName">收货人</label>
                    <input type="text" class="form-control" id="realName" name="realName" value="${address.realName}" placeholder="请输入收货人" />
                  </div>
                  <div class="form-group col-md-12">
                    <label for="mobile">手机号</label>
                    <input type="text" class="form-control" id="mobile" name="mobile" value="${address.mobile}" placeholder="手机号" />
                  </div>
                  <div class="form-group col-md-12">
                    <label for="city">城市</label>
                    <input type="text" class="form-control"  id="city" name="city" value="${address.city}" placeholder="城市"/>
                  </div>
                  <div class="form-group col-md-12">
                    <label for="area">地址详情</label>
                    <input type="text" class="form-control" id="area" name="area" value="${address.area}" />
                  </div>
                  <div class="form-group col-md-12">
                    <label for="house">门牌号</label>
                    <input type="text" class="form-control" id="house" name="house" value="${address.house}" />
                  </div>
                  <div class="form-group col-md-12">
                    <label for="isDefault">状态</label>
                    <div class="clearfix">
                      <label class="lyear-radio radio-inline radio-primary">
                        <input type="radio" name="isDefault" value="1"
                                <#if address.isDefault==1>checked</#if>
                        ><span>是</span>
                      </label>
                      <label class="lyear-radio radio-inline radio-primary">
                        <input type="radio" name="isDefault" value="0"
                               <#if address.isDefault==0>checked</#if>
                        ><span>否</span>
                      </label>
                    </div>
                  </div>
                  <div class="form-group col-md-12">
                    <button type="submit" class="btn btn-primary ajax-post" target-form="add-form">确 定</button>
                    <button type="button" class="btn btn-default" onclick="javascript:history.back(-1);return false;">返 回</button>
                  </div>
                </form>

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
<!--标签插件-->
<script src="/jingdong/js/jquery-tags-input/jquery.tagsinput.min.js"></script>
<script type="text/javascript" src="/jingdong/js/main.min.js"></script>
</body>
</html>
