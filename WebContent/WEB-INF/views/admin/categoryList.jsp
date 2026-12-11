<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Category" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    ArrayList<Category> categories = (ArrayList<Category>) request.getAttribute("categories");
    String keyword = (String) request.getAttribute("keyword");
    if (keyword == null) keyword = "";

    String flashSuccess = (String) session.getAttribute("flashSuccess");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashSuccess");
    session.removeAttribute("flashError");
%>

<div class="page-title">
    <span>Quản lý Danh mục món ăn</span>
    <div>
        <a class="btn btn-primary btn-sm" href="<%= ctx %>/admin/categories?action=addForm">+ Thêm Danh mục</a>
        <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/dashboard">&larr; Dashboard</a>
    </div>
</div>

<% if (flashSuccess != null) { %>
    <div class="alert alert-success"><%= flashSuccess %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<form class="filter-bar" action="<%= ctx %>/admin/categories" method="get">
    <input type="text" name="keyword" class="form-control" value="<%= keyword %>" placeholder="Tìm theo tên hoặc mô tả danh mục...">
    <button type="submit" class="btn btn-primary btn-sm">Tìm kiếm</button>
    <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/categories">Tất cả</a>
</form>

<table class="data-table">
    <thead>
        <tr>
            <th>ID</th>
            <th>Tên danh mục</th>
            <th>Mô tả</th>
            <th>Thao tác</th>
        </tr>
    </thead>
    <tbody>
        <% if (categories == null || categories.isEmpty()) { %>
            <tr><td colspan="4" style="text-align:center;">Không có danh mục nào.</td></tr>
        <% } else {
               for (Category c : categories) { %>
            <tr>
                <td><%= c.getId() %></td>
                <td><b><%= c.getName() %></b></td>
                <td><%= c.getDescription() == null ? "" : c.getDescription() %></td>
                <td>
                    <a class="btn btn-warning btn-sm" href="<%= ctx %>/admin/categories?action=editForm&id=<%= c.getId() %>">Sửa</a>
                    <form class="inline-form" action="<%= ctx %>/admin/categories" method="post"
                          onsubmit="return confirmAction('Bạn có chắc muốn xóa danh mục này?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= c.getId() %>">
                        <button type="submit" class="btn btn-danger btn-sm">Xóa</button>
                    </form>
                </td>
            </tr>
        <%     }
           } %>
    </tbody>
</table>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />