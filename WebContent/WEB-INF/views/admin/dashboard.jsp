<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    Integer totalUsers = (Integer) request.getAttribute("totalUsers");
    if (totalUsers == null) totalUsers = 0;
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
        <p style="margin-top:10px;"><a class="btn btn-primary btn-sm" href="<%= ctx %>/admin/categories">Quản lý Danh mục</a></p>
    </div>
    <div class="stat-card">
        <h3>Thực đơn món ăn</h3>
        <p style="margin-top:10px;"><a class="btn btn-primary btn-sm" href="<%= ctx %>/admin/products">Quản lý Món ăn</a></p>
    </div>
    <div class="stat-card">
        <h3>Đơn đặt hàng</h3>
        <p style="margin-top:10px;"><a class="btn btn-primary btn-sm" href="<%= ctx %>/admin/orders">Quản lý Đơn hàng</a></p>
    </div>
</div>

<div class="box">
    <h3>Phím tắt nhanh</h3>
    <p style="margin-top:10px; display:flex; flex-wrap:wrap; gap:10px;">
        <a class="btn btn-warning" href="<%= ctx %>/admin/users?action=addForm">+ Thêm Tài khoản</a>
        <a class="btn btn-warning" href="<%= ctx %>/admin/categories?action=addForm">+ Thêm Danh mục</a>
        <a class="btn btn-warning" href="<%= ctx %>/admin/products?action=addForm">+ Thêm Món ăn</a>
        <a class="btn btn-secondary" href="<%= ctx %>/home">Xem giao diện Khách hàng</a>
    </p>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />