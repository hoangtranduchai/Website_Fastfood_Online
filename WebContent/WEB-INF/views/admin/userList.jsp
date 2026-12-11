<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.User" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    ArrayList<User> users = (ArrayList<User>) request.getAttribute("users");
    String criteria = (String) request.getAttribute("criteria");
    String keyword = (String) request.getAttribute("keyword");
    if (criteria == null) criteria = "fullname";
    if (keyword == null) keyword = "";

    String flashSuccess = (String) session.getAttribute("flashSuccess");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashSuccess");
    session.removeAttribute("flashError");
%>

<div class="page-title">
    <span>Quản lý Tài khoản người dùng</span>
    <div>
        <a class="btn btn-primary btn-sm" href="<%= ctx %>/admin/users?action=addForm">+ Thêm Tài khoản</a>
        <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/dashboard">&larr; Dashboard</a>
    </div>
</div>

<% if (flashSuccess != null) { %>
    <div class="alert alert-success"><%= flashSuccess %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<form class="filter-bar" action="<%= ctx %>/admin/users" method="get">
    <label><input type="radio" name="criteria" value="fullname" <%= "fullname".equals(criteria) ? "checked" : "" %>> Họ tên</label>
    <label><input type="radio" name="criteria" value="username" <%= "username".equals(criteria) ? "checked" : "" %>> Username</label>
    <label><input type="radio" name="criteria" value="role" <%= "role".equals(criteria) ? "checked" : "" %>> Vai trò</label>
    <input type="text" name="keyword" class="form-control" value="<%= keyword %>" placeholder="Nhập từ khóa tìm tài khoản...">
    <button type="submit" class="btn btn-primary btn-sm">Tìm kiếm</button>
    <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/users">Tất cả</a>
</form>

<form action="<%= ctx %>/admin/users" method="post" onsubmit="return validateMultiDelete('selectedIds');">
    <input type="hidden" name="action" value="deleteMany">
    <table class="data-table">
        <thead>
            <tr>
                <th style="width:40px;"><input type="checkbox" onclick="toggleAllCheckboxes(this, 'selectedIds');"></th>
                <th>ID</th>
                <th>Tên đăng nhập</th>
                <th>Họ và tên</th>
                <th>SĐT</th>
                <th>Vai trò</th>
                <th>Trạng thái</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <% if (users == null || users.isEmpty()) { %>
                <tr><td colspan="8" style="text-align:center;">Không có tài khoản nào.</td></tr>
            <% } else {
                   for (User u : users) { %>
                <tr>
                    <td><input type="checkbox" name="selectedIds" value="<%= u.getId() %>"></td>
                    <td><%= u.getId() %></td>
                    <td><b><%= u.getUsername() %></b></td>
                    <td><%= u.getFullname() %></td>
                    <td><%= u.getPhone() == null ? "" : u.getPhone() %></td>
                    <td>
                        <% if ("admin".equals(u.getRole())) { %>
                            <span class="badge badge-orange">Admin</span>
                        <% } else { %>
                            <span class="badge badge-blue">User</span>
                        <% } %>
                    </td>
                    <td>
                        <% if (u.getStatus() == 1) { %>
                            <span class="badge badge-green">Hoạt động</span>
                        <% } else { %>
                            <span class="badge badge-red">Bị khóa</span>
                        <% } %>
                    </td>
                    <td>
                        <a class="btn btn-warning btn-sm" href="<%= ctx %>/admin/users?action=editForm&id=<%= u.getId() %>">Sửa</a>
                        <button type="button" class="btn btn-secondary btn-sm"
                                onclick="if (confirmAction('Đặt lại mật khẩu tài khoản <%= u.getUsername() %> về 123456?')) { document.getElementById('resetPassUserId').value='<%= u.getId() %>'; document.getElementById('frmResetUserPass').submit(); }">Reset MK</button>
                        <button type="button" class="btn btn-danger btn-sm"
                                onclick="if (confirmAction('Bạn có chắc muốn xóa tài khoản <%= u.getUsername() %>?')) { document.getElementById('singleDeleteUserId').value='<%= u.getId() %>'; document.getElementById('frmSingleDeleteUser').submit(); }">Xóa</button>
                    </td>
                </tr>
            <%     }
               } %>
        </tbody>
    </table>
    <div style="margin-top:12px;">
        <button type="submit" class="btn btn-danger">Xóa các tài khoản đã chọn</button>
    </div>
</form>


<form id="frmSingleDeleteUser" action="<%= ctx %>/admin/users" method="post" style="display:none;">
    <input type="hidden" name="action" value="delete">
    <input type="hidden" id="singleDeleteUserId" name="id" value="">
</form>
<form id="frmResetUserPass" action="<%= ctx %>/admin/users" method="post" style="display:none;">
    <input type="hidden" name="action" value="resetPassword">
    <input type="hidden" id="resetPassUserId" name="id" value="">
</form>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />