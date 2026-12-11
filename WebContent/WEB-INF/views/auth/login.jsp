<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    String error = (String) request.getAttribute("error");
    String msg = request.getParameter("msg");
    String oldUsername = (String) request.getAttribute("oldUsername");
    if (oldUsername == null) {
        oldUsername = "";
    }
%>
<div class="box form-narrow">
    <h2 class="page-title">Đăng nhập hệ thống</h2>

    <% if ("registered".equals(msg)) { %>
        <div class="alert alert-success">Đăng ký thành công! Vui lòng đăng nhập.</div>
    <% } else if ("logout".equals(msg)) { %>
        <div class="alert alert-info">Bạn đã đăng xuất khỏi hệ thống.</div>
    <% } %>

    <% if (error != null) { %>
        <div class="alert alert-error"><%= error %></div>
    <% } %>

    <form name="frmLogin" action="<%= ctx %>/auth" method="post" onsubmit="return validateLoginForm();">
        <input type="hidden" name="action" value="login">
        <div class="form-group">
            <label>Tên đăng nhập</label>
            <input type="text" name="username" class="form-control" value="<%= oldUsername %>" placeholder="VD: admin hoặc user1">
        </div>
        <div class="form-group">
            <label>Mật khẩu</label>
            <input type="password" name="password" class="form-control" placeholder="Nhập mật khẩu">
        </div>
        <button type="submit" class="btn btn-primary">Đăng nhập</button>
        <a href="<%= ctx %>/auth?action=registerForm" class="btn btn-secondary">Chưa có tài khoản? Đăng ký</a>
    </form>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />