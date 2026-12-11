<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.bean.User" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    String error = (String) request.getAttribute("error");
    User formUser = (User) request.getAttribute("formUser");
    String username = (formUser != null && formUser.getUsername() != null) ? formUser.getUsername() : "";
    String fullname = (formUser != null && formUser.getFullname() != null) ? formUser.getFullname() : "";
    String phone = (formUser != null && formUser.getPhone() != null) ? formUser.getPhone() : "";
    String address = (formUser != null && formUser.getAddress() != null) ? formUser.getAddress() : "";
%>
<div class="box form-narrow">
    <h2 class="page-title">Đăng ký tài khoản mới</h2>

    <% if (error != null) { %>
        <div class="alert alert-error"><%= error %></div>
    <% } %>

    <form name="frmRegister" action="<%= ctx %>/auth" method="post" onsubmit="return validateRegisterForm();">
        <input type="hidden" name="action" value="register">
        <div class="form-group">
            <label>Tên đăng nhập (*)</label>
            <input type="text" name="username" class="form-control" value="<%= username %>">
        </div>
        <div class="form-group">
            <label>Mật khẩu (*)</label>
            <input type="password" name="password" class="form-control">
        </div>
        <div class="form-group">
            <label>Nhập lại mật khẩu (*)</label>
            <input type="password" name="confirmPassword" class="form-control">
        </div>
        <div class="form-group">
            <label>Họ và tên (*)</label>
            <input type="text" name="fullname" class="form-control" value="<%= fullname %>">
        </div>
        <div class="form-group">
            <label>Số điện thoại</label>
            <input type="text" name="phone" class="form-control" value="<%= phone %>">
        </div>
        <div class="form-group">
            <label>Địa chỉ giao hàng</label>
            <input type="text" name="address" class="form-control" value="<%= address %>">
        </div>
        <button type="submit" class="btn btn-primary">Đăng ký</button>
        <a href="<%= ctx %>/auth?action=loginForm" class="btn btn-secondary">Quay lại Đăng nhập</a>
    </form>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />