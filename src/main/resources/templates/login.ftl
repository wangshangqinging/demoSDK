<!DOCTYPE html>
<html lang="zh">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
  <title>登录页面 - 光年(Light Year Admin)后台管理系统模板</title>
  <link rel="icon" href="favicon.ico" type="image/ico">
  <meta name="keywords" content="LightYear,光年,后台模板,后台管理系统,光年HTML模板">
  <meta name="description" content="LightYear是一个基于Bootstrap v3.3.7的后台管理系统的HTML模板。">
  <meta name="author" content="yinqi">
  <!-- 引入外部样式库 -->
  <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.bootcdn.net/ajax/libs/MaterialDesign-Webfont/7.2.96/css/materialdesignicons.min.css" rel="stylesheet">
  <!-- 自定义核心样式 -->
  <style>
    /* 全局重置与基础样式 */
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
      font-family: "Inter", "Microsoft Yahei", "PingFang SC", sans-serif;
    }

    body {
      background: linear-gradient(120deg, #2c3e50 0%, #000000 100%);
      min-height: 100vh;
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 20px;
    }

    /* 登录卡片容器 */
    .login-card {
      background: rgba(255, 255, 255, 0.95);
      border-radius: 16px;
      box-shadow: 0 15px 35px rgba(0, 0, 0, 0.1);
      backdrop-filter: blur(10px);
      -webkit-backdrop-filter: blur(10px);
      padding: 45px 35px;
      width: 100%;
      max-width: 420px;
      position: relative;
      overflow: hidden;
    }

    /* 卡片顶部渐变装饰条 */
    .login-card::before {
      content: "";
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      height: 6px;
      background: linear-gradient(90deg, #3498db, #9b59b6, #e74c3c);
      background-size: 200% 100%;
      animation: gradientFlow 3s ease infinite;
    }

    @keyframes gradientFlow {
      0% { background-position: 0% 50%; }
      50% { background-position: 100% 50%; }
      100% { background-position: 0% 50%; }
    }

    /* 登录头部 */
    .login-header {
      text-align: center;
      margin-bottom: 35px;
    }

    .login-logo {
      width: 80px;
      height: 80px;
      margin: 0 auto 20px;
      border-radius: 50%;
      background: #f5f7fa;
      display: flex;
      align-items: center;
      justify-content: center;
      box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
    }

    .login-logo img {
      width: 50px;
      height: 50px;
    }

    .login-title {
      font-size: 24px;
      font-weight: 600;
      color: #2c3e50;
      margin-bottom: 8px;
    }

    .login-desc {
      font-size: 14px;
      color: #7f8c8d;
    }

    /* 表单样式 */
    .form-group {
      margin-bottom: 22px;
      position: relative;
    }

    .form-control {
      height: 52px;
      padding: 0 18px 0 48px;
      border: 1px solid #e1e5e9;
      border-radius: 10px;
      font-size: 15px;
      background: #f8f9fa;
      transition: all 0.3s ease;
      color: #2c3e50;
    }

    .form-control:focus {
      border-color: #3498db;
      box-shadow: 0 0 0 4px rgba(52, 152, 219, 0.1);
      background: #fff;
      outline: none;
    }

    .form-control::placeholder {
      color: #95a5a6;
    }

    /* 表单图标 */
    .form-icon {
      position: absolute;
      left: 18px;
      top: 50%;
      transform: translateY(-50%);
      font-size: 20px;
      color: #7f8c8d;
      transition: color 0.3s ease;
    }

    .form-group:focus-within .form-icon {
      color: #3498db;
    }

    /* 登录按钮 */
    .btn-login {
      height: 52px;
      width: 100%;
      background: linear-gradient(90deg, #3498db, #2980b9);
      border: none;
      border-radius: 10px;
      font-size: 16px;
      font-weight: 600;
      color: #fff;
      cursor: pointer;
      transition: all 0.3s ease;
      box-shadow: 0 4px 15px rgba(52, 152, 219, 0.2);
    }

    .btn-login:hover {
      background: linear-gradient(90deg, #2980b9, #3498db);
      transform: translateY(-2px);
      box-shadow: 0 6px 20px rgba(52, 152, 219, 0.3);
    }

    .btn-login:active {
      transform: translateY(0);
      box-shadow: 0 4px 12px rgba(52, 152, 219, 0.2);
    }

    /* 底部版权 */
    .login-footer {
      text-align: center;
      margin-top: 30px;
      padding-top: 20px;
      border-top: 1px solid #f1f1f1;
    }

    .copyright {
      font-size: 13px;
      color: #95a5a6;
      line-height: 1.5;
    }

    .copyright a {
      color: #3498db;
      text-decoration: none;
      transition: color 0.3s ease;
    }

    .copyright a:hover {
      color: #2980b9;
      text-decoration: underline;
    }

    /* 响应式适配 */
    @media (max-width: 480px) {
      .login-card {
        padding: 35px 25px;
      }

      .login-title {
        font-size: 22px;
      }

      .form-control, .btn-login {
        height: 48px;
      }
    }
    /* 登录/注册跳转链接 */
    .auth-switch {
      text-align: center;
      margin-top: 20px;
      font-size: 14px;
      color: #7f8c8d;
    }

    .auth-switch a {
      color: #3498db;
      text-decoration: none;
      font-weight: 500;
      transition: color 0.3s ease;
    }

    .auth-switch a:hover {
      color: #2980b9;
      text-decoration: underline;
    }
  </style>
</head>
<body>
<!-- 登录卡片 -->
<div class="login-card">
  <!-- 登录头部 -->
  <div class="login-header">
    <div class="login-logo">
      <img src="/jingdong/images/logo-sidebar.png" alt="卖家管理系统">
    </div>
    <h2 class="login-title">卖家管理系统</h2>
  </div>

  <!-- 核心表单（保留原接口信息） -->
  <form action="/jingdong/login" method="post">
    <div class="form-group">
      <i class="mdi mdi-account form-icon"></i>
      <input type="text" placeholder="请输入您的用户名" class="form-control" name="username" id="username" />
    </div>
    <div class="form-group">
      <i class="mdi mdi-lock form-icon"></i>
      <input type="password" placeholder="请输入密码" class="form-control" id="password" name="password" />
    </div>
    <button class="btn-login" type="submit">立即登录</button>
  </form>
  <!-- 新增注册跳转链接 -->
  <div class="auth-switch">
    还没有账号？<a href="register">立即注册</a>
  </div>

  <!-- 底部版权 -->
  <div class="login-footer">
    <p class="copyright">Copyright © 2025 <a href="http://www.baidu.com">IT书包</a>. All right reserved</p>
  </div>
</div>

<!-- 引入脚本 -->
<script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
<script src="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/js/bootstrap.min.js"></script>
</body>
</html>
