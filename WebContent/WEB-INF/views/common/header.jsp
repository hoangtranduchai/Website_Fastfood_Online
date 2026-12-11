<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map, model.bean.User, model.bean.CartItem" %>
<%
    String ctx = request.getContextPath();
    User currentUser = (User) session.getAttribute("currentUser");
    int cartCount = 0;
    Map<Integer, CartItem> headerCart = (Map<Integer, CartItem>) session.getAttribute("cart");
    if (headerCart != null) {
        for (CartItem item : headerCart.values()) {
            cartCount += item.getQuantity();
        }
    }
    String pageTitle = (String) request.getAttribute("pageTitle");
    if (pageTitle == null) {
        pageTitle = "Fastfood Online - DUT";
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= pageTitle %></title>
    <link rel="stylesheet" href="<%= ctx %>/css/style.css">
    <script src="<%= ctx %>/js/validate.js"></script>
</head>
<body>
<header class="site-header">
    <div class="header-inner">
        <a class="brand" href="<%= ctx %>/home">FastFood DUT</a>
        <nav class="nav-links">
            <a href="<%= ctx %>/home">Trang chủ</a>
            <a href="<%= ctx %>/products">Thực đơn</a>
            <% if (currentUser == null) { %>
                <a href="<%= ctx %>/auth?action=loginForm">Đăng nhập</a>
                <a href="<%= ctx %>/auth?action=registerForm">Đăng ký</a>
            <% } else { %>
                <a href="<%= ctx %>/cart">Giỏ hàng (<%= cartCount %>)</a>
                <a href="<%= ctx %>/orders">Đơn hàng của tôi</a>
                <a href="<%= ctx %>/profile">Hồ sơ</a>
                <% if ("admin".equals(currentUser.getRole())) { %>
                    <a href="<%= ctx %>/admin/dashboard">Quản trị Admin</a>
                <% } %>
                <span class="nav-user">Xin chào, <%= currentUser.getFullname() %></span>
                <form class="inline-form" action="<%= ctx %>/auth" method="post">
                    <input type="hidden" name="action" value="logout">
                    <button type="submit" class="btn-logout">Đăng xuất</button>
                </form>
            <% } %>
        </nav>
    </div>
</header>
<main class="container">