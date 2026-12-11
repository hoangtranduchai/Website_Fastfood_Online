<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Category, model.bean.Product" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    ArrayList<Category> categories = (ArrayList<Category>) request.getAttribute("categories");
    ArrayList<Product> products = (ArrayList<Product>) request.getAttribute("products");
    String keyword = (String) request.getAttribute("keyword");
    Integer selectedCategoryId = (Integer) request.getAttribute("selectedCategoryId");
    String minPrice = (String) request.getAttribute("minPrice");
    String maxPrice = (String) request.getAttribute("maxPrice");
    String error = request.getParameter("error");
    if (keyword == null) keyword = "";
    if (minPrice == null) minPrice = "";
    if (maxPrice == null) maxPrice = "";
%>

<h2 class="page-title">Thực đơn &amp; Tìm kiếm món ăn</h2>

<% if ("notfound".equals(error)) { %>
    <div class="alert alert-error">Món ăn không tồn tại hoặc đã ngừng bán!</div>
<% } else if ("unavailable".equals(error)) { %>
    <div class="alert alert-error">Không thể thêm vào giỏ vì món ăn này hiện ngừng bán!</div>
<% } %>

<!-- Form Tim kiem & Loc ket hop bang HTTP GET (giu lai bo loc tren URL & khong dung AJAX) -->
<form class="filter-bar" action="<%= ctx %>/products" method="get">
    <input type="text" name="keyword" class="form-control" value="<%= keyword %>" placeholder="Tìm tên hoặc mô tả món...">
    <select name="categoryId" class="form-control">
        <option value="">-- Tất cả danh mục --</option>
        <% if (categories != null) {
               for (Category c : categories) {
                   boolean sel = (selectedCategoryId != null && selectedCategoryId.intValue() == c.getId()); %>
            <option value="<%= c.getId() %>" <%= sel ? "selected" : "" %>><%= c.getName() %></option>
        <%     }
           } %>
    </select>
    <input type="number" name="minPrice" class="form-control" value="<%= minPrice %>" min="0" step="1000" placeholder="Giá từ (đ)">
    <input type="number" name="maxPrice" class="form-control" value="<%= maxPrice %>" min="0" step="1000" placeholder="Giá đến (đ)">
    <button type="submit" class="btn btn-primary">Tìm &amp; Lọc</button>
    <a href="<%= ctx %>/products" class="btn btn-secondary">Đặt lại</a>
</form>

<% if (products == null || products.isEmpty()) { %>
    <% if (selectedCategoryId != null && keyword.isEmpty() && minPrice.isEmpty() && maxPrice.isEmpty()) { %>
        <div class="alert alert-info">Danh mục này hiện chưa có món ăn nào.</div>
    <% } else { %>
        <div class="alert alert-info">Không tìm thấy món ăn nào phù hợp với điều kiện lọc của bạn.</div>
    <% } %>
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