<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
    <title>注册页面 - 光年(Light Year Admin)后台管理系统模板</title>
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

        /* 注册卡片容器 */
        .register-card {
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
        .register-card::before {
            content: "";
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            height: 6px;
            background: linear-gradient(90deg, #2ecc71, #3498db, #9b59b6);
            background-size: 200% 100%;
            animation: gradientFlow 3s ease infinite;
        }

        @keyframes gradientFlow {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        /* 注册头部 */
        .register-header {
            text-align: center;
            margin-bottom: 35px;
        }

        .register-logo {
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

        .register-logo img {
            width: 50px;
            height: 50px;
        }

        .register-title {
            font-size: 24px;
            font-weight: 600;
            color: #2c3e50;
            margin-bottom: 8px;
        }

        .register-desc {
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
            border-color: #2ecc71;
            box-shadow: 0 0 0 4px rgba(46, 204, 113, 0.1);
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
            color: #2ecc71;
        }

        /* 注册按钮 */
        .btn-register {
            height: 52px;
            width: 100%;
            background: linear-gradient(90deg, #2ecc71, #27ae60);
            border: none;
            border-radius: 10px;
            font-size: 16px;
            font-weight: 600;
            color: #fff;
            cursor: pointer;
            transition: all 0.3s ease;
            box-shadow: 0 4px 15px rgba(46, 204, 113, 0.2);
        }

        .btn-register:hover {
            background: linear-gradient(90deg, #27ae60, #2ecc71);
            transform: translateY(-2px);
            box-shadow: 0 6px 20px rgba(46, 204, 113, 0.3);
        }

        .btn-register:active {
            transform: translateY(0);
            box-shadow: 0 4px 12px rgba(46, 204, 113, 0.2);
        }

        /* 登录/注册跳转链接 */
        .auth-switch {
            text-align: center;
            margin-top: 20px;
            font-size: 14px;
            color: #7f8c8d;
        }

        .auth-switch a {
            color: #2ecc71;
            text-decoration: none;
            font-weight: 500;
            transition: color 0.3s ease;
        }

        .auth-switch a:hover {
            color: #27ae60;
            text-decoration: underline;
        }

        /* 底部版权 */
        .register-footer {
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
            color: #2ecc71;
            text-decoration: none;
            transition: color 0.3s ease;
        }

        .copyright a:hover {
            color: #27ae60;
            text-decoration: underline;
        }

        /* 表单验证提示 */
        .error-tip {
            position: absolute;
            bottom: -18px;
            left: 0;
            font-size: 12px;
            color: #e74c3c;
            display: none;
        }

        .form-group.error .form-control {
            border-color: #e74c3c;
        }

        .form-group.error .form-icon {
            color: #e74c3c;
        }

        /* 响应式适配 */
        @media (max-width: 480px) {
            .register-card {
                padding: 35px 25px;
            }

            .register-title {
                font-size: 22px;
            }

            .form-control, .btn-register {
                height: 48px;
            }
        }
    </style>
</head>
<body>
<!-- 注册卡片 -->
<div class="register-card">
    <!-- 注册头部 -->
    <div class="register-header">
        <div class="register-logo">
            <img src="/jingdong/images/logo-sidebar.png" alt="卖家管理系统">
        </div>
        <h2 class="register-title">卖家管理系统</h2>
        <p class="register-desc">创建您的账号，开始使用系统</p>
    </div>

    <!-- 核心表单 -->
    <form id="registerForm" action="/jingdong/register" method="post">
        <div class="form-group">
            <i class="mdi mdi-account form-icon"></i>
            <input type="text" placeholder="请输入用户名" class="form-control" name="username" id="username" />
            <div class="error-tip" id="usernameTip">用户名不能为空</div>
        </div>
<#--        <div class="form-group">-->
<#--            <i class="mdi mdi-cellphone-android form-icon"></i>-->
<#--            <input type="tel" placeholder="请输入手机号" class="form-control" name="phone" id="phone" />-->
<#--            <div class="error-tip" id="phoneTip">请输入正确的手机号</div>-->
<#--        </div>-->
        <div class="form-group">
            <i class="mdi mdi-lock form-icon"></i>
            <input type="password" placeholder="请输入密码" class="form-control" id="password" name="password" />
            <div class="error-tip" id="passwordTip">密码长度不能少于6位</div>
        </div>
        <div class="form-group">
            <i class="mdi mdi-lock-check form-icon"></i>
            <input type="password" placeholder="请确认密码" class="form-control" id="confirmPassword" name="confirmPassword" />
            <div class="error-tip" id="confirmPasswordTip">两次输入的密码不一致</div>
        </div>
        <button class="btn-register" type="submit">立即注册</button>

        <!-- 登录跳转链接 -->
        <div class="auth-switch">
            已有账号？<a href="login">立即登录</a>
        </div>
    </form>

    <!-- 底部版权 -->
    <div class="register-footer">
        <p class="copyright">Copyright © 2025 <a href="http://www.baidu.com">IT书包</a>. All right reserved</p>
    </div>
</div>

<!-- 引入脚本 -->
<script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
<script src="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/js/bootstrap.min.js"></script>
<script>
    // 表单验证逻辑
    $(function() {
        // 表单提交验证
        $('#registerForm').submit(function(e) {
            let isValid = true;

            // 清空所有错误提示
            $('.error-tip').hide();
            $('.form-group').removeClass('error');

            // 验证用户名
            const username = $('#username').val().trim();
            if (!username) {
                $('#usernameTip').text('用户名不能为空').show();
                $('#username').closest('.form-group').addClass('error');
                isValid = false;
            }

            // 验证手机号
            // const phone = $('#phone').val().trim();
            // const phoneReg = /^1[3-9]\d{9}$/;
            // if (!phoneReg.test(phone)) {
            //     $('#phoneTip').text('请输入正确的手机号').show();
            //     $('#phone').closest('.form-group').addClass('error');
            //     isValid = false;
            // }

            // 验证密码
            const password = $('#password').val().trim();
            if (password.length < 6) {
                $('#passwordTip').text('密码长度不能少于6位').show();
                $('#password').closest('.form-group').addClass('error');
                isValid = false;
            }

            // 验证确认密码
            const confirmPassword = $('#confirmPassword').val().trim();
            if (confirmPassword !== password) {
                $('#confirmPasswordTip').text('两次输入的密码不一致').show();
                $('#confirmPassword').closest('.form-group').addClass('error');
                isValid = false;
            }

            // 验证不通过则阻止提交
            if (!isValid) {
                e.preventDefault();
                // 滚动到第一个错误字段
                $('.error-tip:visible').first()[0].scrollIntoView({ behavior: 'smooth', block: 'center' });
            }
        });

        // 输入框输入时清除错误提示
        $('.form-control').on('input', function() {
            $(this).closest('.form-group').removeClass('error');
            $(this).siblings('.error-tip').hide();
        });
    });
</script>
</body>
</html>
