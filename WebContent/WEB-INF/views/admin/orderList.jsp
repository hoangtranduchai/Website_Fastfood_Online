<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Order" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    ArrayList<Order> orders = (ArrayList<Order>) request.getAttribute("orders");
    String criteria = (String) request.getAttribute("criteria");
    String keyword = (String) request.getAttribute("keyword");
    if (criteria == null) criteria = "customer";
    if (keyword == null) keyword = "";

    String flashSuccess = (String) session.getAttribute("flashSuccess");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashSuccess");
    session.removeAttribute("flashError");
%>

<div class="page-title">
    <span>Quản lý Đơn hàng</span>
    <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/dashboard">&larr; Dashboard</a>
</div>

<% if (flashSuccess != null) { %>
    <div class="alert alert-success"><%= flashSuccess %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<form class="filter-bar" action="<%= ctx %>/admin/orders" method="get">
    <label><input type="radio" name="criteria" value="customer" <%= "customer".equals(criteria) ? "checked" : "" %>> Khách hàng / SĐT</label>
    <label><input type="radio" name="criteria" value="id" <%= "id".equals(criteria) ? "checked" : "" %>> Mã đơn</label>
    <label><input type="radio" name="criteria" value="status" <%= "status".equals(criteria) ? "checked" : "" %>> Trạng thái</label>
    <input type="text" name="keyword" class="form-control" value="<%= keyword %>" placeholder="Nhập từ khóa tìm đơn...">
    <button type="submit" class="btn btn-primary btn-sm">Tìm kiếm</button>
    <a class="btn btn-secondary btn-sm" href="<%= ctx %>/admin/orders">Tất cả</a>
</form>

<table class="data-table">
    <thead>
        <tr>
            <th>Mã đơn</th>
            <th>Khách hàng</th>
            <th>SĐT</th>
            <th>Ngày đặt</th>
            <th>Tổng tiền</th>
            <th>Trạng thái</th>
            <th>Thao tác</th>
        </tr>
    </thead>
    <tbody>
        <% if (orders == null || orders.isEmpty()) { %>
            <tr><td colspan="7" style="text-align:center;">Không có đơn hàng nào.</td></tr>
        <% } else {
               for (Order o : orders) {
                   String st = o.getStatus();
                   String badgeClass = "badge-orange";
                   if ("Hoàn thành".equals(st)) badgeClass = "badge-green";
                   else if ("Đã hủy".equals(st)) badgeClass = "badge-red";
                   else if ("Đang giao".equals(st)) badgeClass = "badge-blue"; %>
            <tr>
                <td><b>#<%= o.getId() %></b></td>
                <td><%= o.getCustomerName() %></td>
                <td><%= o.getPhone() %></td>
                <td><%= o.getCreatedAt() %></td>
                <td><b><%= String.format("%,.0f đ", o.getTotalAmount()) %></b></td>
                <td><span class="badge <%= badgeClass %>"><%= st %></span></td>
                <td>
                    <a class="btn btn-primary btn-sm" href="<%= ctx %>/admin/orders?action=detail&id=<%= o.getId() %>">Xem &amp; Duyệt</a>
                </td>
            </tr>
        <%     }
           } %>
    </tbody>
</table>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />