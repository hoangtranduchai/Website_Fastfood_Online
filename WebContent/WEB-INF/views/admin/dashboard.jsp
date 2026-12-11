<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    Integer totalUsers = (Integer) request.getAttribute("totalUsers");
    Integer totalCategories = (Integer) request.getAttribute("totalCategories");
    Integer totalProducts = (Integer) request.getAttribute("totalProducts");
    Integer totalOrders = (Integer) request.getAttribute("totalOrders");
    if (totalUsers == null) totalUsers = 0;
    if (totalCategories == null) totalCategories = 0;
    if (totalProducts == null) totalProducts = 0;
    if (totalOrders == null) totalOrders = 0;
%>
<h2 class="page-title">Trang Quản Trị Hệ Thống (Admin)</h2>

<div class="stats-grid">
    <div class="stat-card">
        <h3>Tổng tài khoản</h3>
        <div class="stat-num"><%= totalUsers %></div>
        <p><a href="<%= ctx %>/admin/users">Quản lý Tài khoản &rarr;</a></p>
    </div>
    <div class="stat-card">
        <h3>Danh mục món ăn</h3>
        <div class="stat-num"><%= totalCategories %></div>
        <p><a href="<%= ctx %>/admin/categories">Quản lý Danh mục &rarr;</a></p>
    </div>
    <div class="stat-card">
        <h3>Tổng món ăn</h3>
        <div class="stat-num"><%= totalProducts %></div>
        <p><a href="<%= ctx %>/admin/products">Quản lý Món ăn &rarr;</a></p>
    </div>
    <div class="stat-card">
        <h3>Tổng đơn đặt hàng</h3>
        <div class="stat-num"><%= totalOrders %></div>
        <p><a href="<%= ctx %>/admin/orders">Quản lý Đơn hàng &rarr;</a></p>
    </div>
</div>

<div class="box">
    <h3>Phím tắt thao tác nhanh</h3>
    <p style="margin-top:10px; display:flex; flex-wrap:wrap; gap:10px;">
        <a class="btn btn-warning" href="<%= ctx %>/admin/users?action=addForm">+ Thêm Tài khoản</a>
        <a class="btn btn-warning" href="<%= ctx %>/admin/categories?action=addForm">+ Thêm Danh mục</a>
        <a class="btn btn-warning" href="<%= ctx %>/admin/products?action=addForm">+ Thêm Món ăn</a>
        <a class="btn btn-primary" href="<%= ctx %>/admin/orders">Duyệt Đơn hàng</a>
        <a class="btn btn-secondary" href="<%= ctx %>/home">Xem giao diện Khách hàng</a>
    </p>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />