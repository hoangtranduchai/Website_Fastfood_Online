<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Product" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    ArrayList<Product> products = (ArrayList<Product>) request.getAttribute("products");
    String criteria = (String) request.getAttribute("criteria");
    String keyword = (String) request.getAttribute("keyword");
    if (criteria == null) criteria = "name";
    if (keyword == null) keyword = "";

    String flashSuccess = (String) session.getAttribute("flashSuccess");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashSuccess");
    session.removeAttribute("flashError");
%>

<div class="page-title">
    <span>Quản lý Món ăn</span>
    <div>
        <a class="btn btn-primary btn-sm" href="<%= ctx %>/admin/products?action=addForm">+ Thêm Món ăn</a>
        <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/dashboard">&larr; Dashboard</a>
    </div>
</div>

<% if (flashSuccess != null) { %>
    <div class="alert alert-success"><%= flashSuccess %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<!-- Tim kiem GET theo tieu chi Radio (chuan bai giang timkiem.php) -->
<form class="filter-bar" action="<%= ctx %>/admin/products" method="get">
    <label><input type="radio" name="criteria" value="name" <%= "name".equals(criteria) ? "checked" : "" %>> Tên món</label>
    <label><input type="radio" name="criteria" value="category" <%= "category".equals(criteria) ? "checked" : "" %>> Danh mục</label>
    <label><input type="radio" name="criteria" value="id" <%= "id".equals(criteria) ? "checked" : "" %>> Mã ID</label>
    <input type="text" name="keyword" class="form-control" value="<%= keyword %>" placeholder="Nhập từ khóa tìm kiếm...">
    <button type="submit" class="btn btn-primary btn-sm">Tìm kiếm</button>
    <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/products">Tất cả</a>
</form>

<!-- Form Xoa nhieu bang Checkbox -->
<form action="<%= ctx %>/admin/products" method="post" onsubmit="return validateMultiDelete('selectedIds');">
    <input type="hidden" name="action" value="deleteMany">
    <table class="data-table">
        <thead>
            <tr>
                <th style="width:40px;"><input type="checkbox" onclick="toggleAllCheckboxes(this, 'selectedIds');"></th>
                <th>ID</th>
                <th>Ảnh</th>
                <th>Tên món ăn</th>
                <th>Danh mục</th>
                <th>Giá</th>
                <th>Trạng thái</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <% if (products == null || products.isEmpty()) { %>
                <tr><td colspan="8" style="text-align:center;">Không có món ăn nào.</td></tr>
            <% } else {
                   for (Product p : products) { %>
                <tr>
                    <td><input type="checkbox" name="selectedIds" value="<%= p.getId() %>"></td>
                    <td><%= p.getId() %></td>
                    <td><img class="thumb" src="<%= ctx %>/image?name=<%= p.getImage() == null ? "" : p.getImage() %>" alt=""></td>
                    <td><b><%= p.getName() %></b></td>
                    <td><%= p.getCategoryName() %></td>
                    <td><%= String.format("%,.0f đ", p.getPrice()) %></td>
                    <td>
                        <% if (p.getStatus() == 1) { %>
                            <span class="badge badge-green">Đang bán</span>
                        <% } else { %>
                            <span class="badge badge-red">Ngừng bán</span>
                        <% } %>
                    </td>
                    <td>
                        <a class="btn btn-warning btn-sm" href="<%= ctx %>/admin/products?action=editForm&id=<%= p.getId() %>">Sửa</a>
                        <button type="button" class="btn btn-danger btn-sm"
                                onclick="if (confirmAction('Bạn có chắc muốn xóa món này?')) { document.getElementById('singleDeleteProductId').value='<%= p.getId() %>'; document.getElementById('frmSingleDeleteProduct').submit(); }">Xóa</button>
                    </td>
                </tr>
            <%     }
               } %>
        </tbody>
    </table>
    <div style="margin-top:12px;">
        <button type="submit" class="btn btn-danger">Xóa các món đã chọn</button>
    </div>
</form>

<!-- Form an danh rieng cho nut Xoa 1 dong -->
<form id="frmSingleDeleteProduct" action="<%= ctx %>/admin/products" method="post" style="display:none;">
    <input type="hidden" name="action" value="delete">
    <input type="hidden" id="singleDeleteProductId" name="id" value="">
</form>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />