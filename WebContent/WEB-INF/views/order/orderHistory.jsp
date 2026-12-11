<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Order" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    ArrayList<Order> orders = (ArrayList<Order>) request.getAttribute("orders");
    String flashSuccess = (String) session.getAttribute("flashSuccess");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashSuccess");
    session.removeAttribute("flashError");
%>

<h2 class="page-title">Lịch sử đơn hàng của tôi</h2>

<% if (flashSuccess != null) { %>
    <div class="alert alert-success"><%= flashSuccess %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<% if (orders == null || orders.isEmpty()) { %>
    <div class="box">
        <p>Bạn chưa có đơn hàng nào.</p>
        <p style="margin-top:12px;"><a class="btn btn-primary" href="<%= ctx %>/products">Đặt món ngay &rarr;</a></p>
    </div>
<% } else { %>
    <table class="data-table">
        <thead>
            <tr>
                <th>Mã đơn</th>
                <th>Ngày đặt</th>
                <th>Người nhận</th>
                <th>Tổng tiền</th>
                <th>Trạng thái</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <% for (Order o : orders) {
                   String st = o.getStatus();
                   String badgeClass = "badge-orange";
                   if ("Hoàn thành".equals(st)) badgeClass = "badge-green";
                   else if ("Đã hủy".equals(st)) badgeClass = "badge-red";
                   else if ("Đang giao".equals(st)) badgeClass = "badge-blue"; %>
                <tr>
                    <td><b>#<%= o.getId() %></b></td>
                    <td><%= o.getCreatedAt() %></td>
                    <td><%= o.getCustomerName() %> (<%= o.getPhone() %>)</td>
                    <td><b><%= String.format("%,.0f đ", o.getTotalAmount()) %></b></td>
                    <td><span class="badge <%= badgeClass %>"><%= st %></span></td>
                    <td>
                        <a class="btn btn-secondary btn-sm" href="<%= ctx %>/orders?action=detail&id=<%= o.getId() %>">Chi tiết</a>
                        <% if ("Chờ xác nhận".equals(st)) { %>
                            <form class="inline-form" action="<%= ctx %>/orders" method="post"
                                  onsubmit="return confirmAction('Bạn có chắc muốn hủy đơn hàng #<%= o.getId() %>?');">
                                <input type="hidden" name="action" value="cancel">
                                <input type="hidden" name="orderId" value="<%= o.getId() %>">
                                <button type="submit" class="btn btn-danger btn-sm">Hủy đơn</button>
                            </form>
                        <% } %>
                    </td>
                </tr>
            <% } %>
        </tbody>
    </table>
<% } %>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />