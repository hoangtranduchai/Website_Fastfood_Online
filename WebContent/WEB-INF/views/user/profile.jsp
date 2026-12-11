<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.bean.User" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    User u = (User) request.getAttribute("profileUser");
    String msg = request.getParameter("msg");
    String error = request.getParameter("error");
    String passError = (String) request.getAttribute("passError");
%>

<h2 class="page-title">Thông tin tài khoản cá nhân</h2>

<% if ("profileUpdated".equals(msg)) { %>
    <div class="alert alert-success">Cập nhật thông tin cá nhân thành công!</div>
<% } else if ("passChanged".equals(msg)) { %>
    <div class="alert alert-success">Đổi mật khẩu thành công!</div>
<% } else if ("updateFailed".equals(error)) { %>
    <div class="alert alert-error">Cập nhật thông tin thất bại! Vui lòng kiểm tra họ tên không để trống.</div>
<% } %>

<div style="display:grid; grid-template-columns:repeat(auto-fit, minmax(320px, 1fr)); gap:20px;">
    <div class="box">
        <h3 style="margin-bottom:14px;">Cập nhật thông tin cá nhân</h3>
        <form action="<%= ctx %>/profile" method="post">
            <input type="hidden" name="action" value="updateProfile">
            <div class="form-group">
                <label>Tên đăng nhập (không thể sửa)</label>
                <input type="text" class="form-control" value="<%= u.getUsername() %>" readonly>
            </div>
            <div class="form-group">
                <label>Họ và tên (*)</label>
                <input type="text" name="fullname" class="form-control" value="<%= u.getFullname() %>" required>
            </div>
            <div class="form-group">
                <label>Số điện thoại</label>
                <input type="text" name="phone" class="form-control" value="<%= u.getPhone() == null ? "" : u.getPhone() %>">
            </div>
            <div class="form-group">
                <label>Địa chỉ giao hàng</label>
                <input type="text" name="address" class="form-control" value="<%= u.getAddress() == null ? "" : u.getAddress() %>">
            </div>
            <button type="submit" class="btn btn-primary">Lưu thay đổi</button>
        </form>
    </div>

    <div class="box">
        <h3 style="margin-bottom:14px;">Đổi mật khẩu</h3>
        <% if (passError != null) { %>
            <div class="alert alert-error"><%= passError %></div>
        <% } %>
        <form name="frmChangePass" action="<%= ctx %>/profile" method="post" onsubmit="return validateChangePasswordForm();">
            <input type="hidden" name="action" value="changePassword">
            <div class="form-group">
                <label>Mật khẩu hiện tại (*)</label>
                <input type="password" name="oldPassword" class="form-control">
            </div>
            <div class="form-group">
                <label>Mật khẩu mới (*)</label>
                <input type="password" name="newPassword" class="form-control">
            </div>
            <div class="form-group">
                <label>Xác nhận mật khẩu mới (*)</label>
                <input type="password" name="confirmPassword" class="form-control">
            </div>
            <button type="submit" class="btn btn-warning">Đổi mật khẩu</button>
        </form>
    </div>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />