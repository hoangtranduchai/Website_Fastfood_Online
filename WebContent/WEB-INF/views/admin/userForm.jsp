<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.bean.User" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    String mode = (String) request.getAttribute("mode");
    boolean isEdit = "edit".equals(mode);
    User u = (User) request.getAttribute("editUser");
%>

<div class="box form-narrow">
    <h2 class="page-title"><%= isEdit ? "Cập nhật Tài khoản" : "Thêm Tài khoản mới" %></h2>

    <form action="<%= ctx %>/admin/users" method="post">
        <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">

        <% if (isEdit && u != null) { %>
            <div class="form-group">
                <label>Mã tài khoản (ID)</label>
                <input type="text" name="id" class="form-control" value="<%= u.getId() %>" readonly>
            </div>
        <% } %>

        <div class="form-group">
            <label>Tên đăng nhập (*)</label>
            <input type="text" name="username" class="form-control" required
                   value="<%= (isEdit && u != null) ? u.getUsername() : "" %>"
                   <%= isEdit ? "readonly" : "" %>>
        </div>

        <% if (!isEdit) { %>
            <div class="form-group">
                <label>Mật khẩu (*)</label>
                <input type="password" name="password" class="form-control" minlength="4" required placeholder="Tối thiểu 4 ký tự">
            </div>
        <% } %>

        <div class="form-group">
            <label>Họ và tên (*)</label>
            <input type="text" name="fullname" class="form-control" required
                   value="<%= (isEdit && u != null) ? u.getFullname() : "" %>">
        </div>

        <div class="form-group">
            <label>Số điện thoại</label>
            <input type="text" name="phone" class="form-control"
                   value="<%= (isEdit && u != null && u.getPhone() != null) ? u.getPhone() : "" %>">
        </div>

        <div class="form-group">
            <label>Địa chỉ</label>
            <input type="text" name="address" class="form-control"
                   value="<%= (isEdit && u != null && u.getAddress() != null) ? u.getAddress() : "" %>">
        </div>

        <div class="form-group">
            <label>Vai trò</label>
            <select name="role" class="form-control">
                <option value="user" <%= (!isEdit || (u != null && !"admin".equals(u.getRole()))) ? "selected" : "" %>>User (Khách hàng)</option>
                <option value="admin" <%= (isEdit && u != null && "admin".equals(u.getRole())) ? "selected" : "" %>>Admin (Quản trị viên)</option>
            </select>
        </div>

        <div class="form-group">
            <label>Trạng thái</label>
            <select name="status" class="form-control">
                <option value="1" <%= (!isEdit || (u != null && u.getStatus() == 1)) ? "selected" : "" %>>Hoạt động</option>
                <option value="0" <%= (isEdit && u != null && u.getStatus() == 0) ? "selected" : "" %>>Bị khóa</option>
            </select>
        </div>

        <button type="submit" class="btn btn-primary"><%= isEdit ? "Lưu cập nhật" : "Thêm tài khoản" %></button>
        <a class="btn btn-secondary" href="<%= ctx %>/admin/users">Quay lại</a>
    </form>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />