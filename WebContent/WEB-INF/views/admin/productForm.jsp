<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Category, model.bean.Product" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    String mode = (String) request.getAttribute("mode");
    boolean isEdit = "edit".equals(mode);
    Product p = (Product) request.getAttribute("product");
    ArrayList<Category> categories = (ArrayList<Category>) request.getAttribute("categories");
%>

<div class="box form-narrow">
    <h2 class="page-title"><%= isEdit ? "Cập nhật Món ăn" : "Thêm Món ăn mới" %></h2>

    <form name="frmProduct" action="<%= ctx %>/admin/products" method="post"
          enctype="multipart/form-data" onsubmit="return validateProductForm();">
        <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">

        <% if (isEdit && p != null) { %>
            <div class="form-group">
                <label>Mã món ăn (ID)</label>
                <input type="text" name="id" class="form-control" value="<%= p.getId() %>" readonly>
            </div>
        <% } %>

        <div class="form-group">
            <label>Tên món ăn (*)</label>
            <input type="text" name="name" class="form-control" required
                   value="<%= (isEdit && p != null) ? p.getName() : "" %>">
        </div>

        <div class="form-group">
            <label>Danh mục món (*)</label>
            <select name="categoryId" class="form-control" required>
                <% if (categories != null) {
                       for (Category c : categories) {
                           boolean sel = (isEdit && p != null && p.getCategoryId() == c.getId()); %>
                    <option value="<%= c.getId() %>" <%= sel ? "selected" : "" %>><%= c.getName() %></option>
                <%     }
                   } %>
            </select>
        </div>

        <div class="form-group">
            <label>Đơn giá (VNĐ) (*)</label>
            <input type="number" name="price" class="form-control" min="1000" step="1000" required
                   value="<%= (isEdit && p != null) ? String.format("%.0f", p.getPrice()) : "" %>">
        </div>

        <div class="form-group">
            <label>Hình ảnh món ăn <%= isEdit ? "(để trống nếu giữ ảnh cũ)" : "" %></label>
            <% if (isEdit && p != null && p.getImage() != null && !p.getImage().isEmpty()) { %>
                <div style="margin-bottom:8px;">
                    <img class="thumb" src="<%= ctx %>/image?name=<%= p.getImage() %>" alt="">
                    <small style="color:#666;">Ảnh hiện tại: <%= p.getImage() %></small>
                </div>
            <% } %>
            <input type="file" name="imageFile" class="form-control" accept="image/*">
        </div>

        <div class="form-group">
            <label>Mô tả chi tiết</label>
            <textarea name="description" class="form-control" rows="3"><%= (isEdit && p != null && p.getDescription() != null) ? p.getDescription() : "" %></textarea>
        </div>

        <div class="form-group">
            <label>Trạng thái kinh doanh</label>
            <select name="status" class="form-control">
                <option value="1" <%= (!isEdit || (p != null && p.getStatus() == 1)) ? "selected" : "" %>>Đang bán</option>
                <option value="0" <%= (isEdit && p != null && p.getStatus() == 0) ? "selected" : "" %>>Ngừng bán / Tạm hết</option>
            </select>
        </div>

        <button type="submit" class="btn btn-primary"><%= isEdit ? "Lưu cập nhật" : "Thêm món ăn" %></button>
        <a class="btn btn-secondary" href="<%= ctx %>/admin/products">Quay lại</a>
    </form>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />