<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.bean.Category" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    String mode = (String) request.getAttribute("mode");
    boolean isEdit = "edit".equals(mode);
    Category c = (Category) request.getAttribute("category");
%>

<div class="box form-narrow">
    <h2 class="page-title"><%= isEdit ? "Cập nhật Danh mục" : "Thêm Danh mục mới" %></h2>

    <form action="<%= ctx %>/admin/categories" method="post">
        <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
        <% if (isEdit && c != null) { %>
            <div class="form-group">
                <label>Mã danh mục (ID)</label>
                <input type="text" name="id" class="form-control" value="<%= c.getId() %>" readonly>
            </div>
        <% } %>
        <div class="form-group">
            <label>Tên danh mục (*)</label>
            <input type="text" name="name" class="form-control" required
                   value="<%= (isEdit && c != null) ? c.getName() : "" %>">
        </div>
        <div class="form-group">
            <label>Mô tả</label>
            <textarea name="description" class="form-control" rows="3"><%= (isEdit && c != null && c.getDescription() != null) ? c.getDescription() : "" %></textarea>
        </div>
        <button type="submit" class="btn btn-primary"><%= isEdit ? "Lưu cập nhật" : "Thêm mới" %></button>
        <a class="btn btn-secondary" href="<%= ctx %>/admin/categories">Quay lại</a>
    </form>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />