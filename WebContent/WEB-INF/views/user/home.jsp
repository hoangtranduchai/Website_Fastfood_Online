<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Category, model.bean.Product" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    String error = request.getParameter("error");
    ArrayList<Category> categories = (ArrayList<Category>) request.getAttribute("categories");
    ArrayList<Product> products = (ArrayList<Product>) request.getAttribute("products");
%>

<% if ("forbidden".equals(error)) { %>
    <div class="alert alert-error">Bạn không có quyền truy cập khu vực Quản trị (chỉ dành cho Admin)!</div>
<% } %>

<section class="hero">
    <h1>Đặt Đồ Ăn Nhanh Nóng Giòn — Giao Tận Nơi</h1>
    <p>Burger bò phô mai, Gà rán giòn cay, Pizza hải sản và Trà trái cây mát lạnh phục vụ ngay tại Đà Nẵng.</p>
    <a href="<%= ctx %>/products" class="btn btn-warning">Khám phá toàn bộ thực đơn &rarr;</a>
</section>

<h2 class="page-title">Danh mục món ăn</h2>
<div class="cat-bar">
    <a class="cat-pill active" href="<%= ctx %>/products">Tất cả món</a>
    <% if (categories != null) {
           for (Category c : categories) { %>
        <a class="cat-pill" href="<%= ctx %>/products?categoryId=<%= c.getId() %>"><%= c.getName() %></a>
    <%     }
       } %>
</div>

<h2 class="page-title">Món ngon nổi bật</h2>
<% if (products == null || products.isEmpty()) { %>
    <div class="alert alert-info">Hiện chưa có món ăn nào đang mở bán.</div>
<% } else { %>
    <div class="product-grid">
        <% for (Product p : products) { %>
            <div class="card">
                <a href="<%= ctx %>/products?action=detail&id=<%= p.getId() %>">
                    <img src="<%= ctx %>/image?name=<%= p.getImage() == null ? "" : p.getImage() %>" alt="<%= p.getName() %>">
                </a>
                <div class="card-body">
                    <span class="card-cat"><%= p.getCategoryName() %></span>
                    <a class="card-title" href="<%= ctx %>/products?action=detail&id=<%= p.getId() %>"><%= p.getName() %></a>
                    <div class="card-price"><%= String.format("%,.0f đ", p.getPrice()) %></div>
                    <div class="card-actions">
                        <a class="btn btn-secondary btn-sm" href="<%= ctx %>/products?action=detail&id=<%= p.getId() %>">Chi tiết</a>
                        <form class="inline-form" action="<%= ctx %>/cart" method="post">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="productId" value="<%= p.getId() %>">
                            <input type="hidden" name="quantity" value="1">
                            <button type="submit" class="btn btn-primary btn-sm">+ Thêm giỏ</button>
                        </form>
                    </div>
                </div>
            </div>
        <% } %>
    </div>
<% } %>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />