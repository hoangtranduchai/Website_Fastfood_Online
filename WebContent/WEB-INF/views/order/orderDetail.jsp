<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Order, model.bean.OrderDetail" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    Order o = (Order) request.getAttribute("order");
    ArrayList<OrderDetail> details = (ArrayList<OrderDetail>) request.getAttribute("details");
    String flashSuccess = (String) session.getAttribute("flashSuccess");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashSuccess");
    session.removeAttribute("flashError");
%>

<p style="margin-bottom:14px;"><a href="<%= ctx %>/orders">&larr; Quay lại Lịch sử đơn hàng</a></p>

<% if (flashSuccess != null) { %>
    <div class="alert alert-success"><%= flashSuccess %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<div class="box">
    <h2 class="page-title">Chi tiết đơn hàng #<%= o.getId() %></h2>
    <p><b>Người nhận:</b> <%= o.getCustomerName() %> | <b>SĐT:</b> <%= o.getPhone() %></p>
    <p><b>Địa chỉ giao:</b> <%= o.getAddress() %></p>
    <p><b>Ngày đặt:</b> <%= o.getCreatedAt() %> | <b>Trạng thái:</b> <span class="badge badge-blue"><%= o.getStatus() %></span></p>
    <% if ("Chờ xác nhận".equals(o.getStatus())) { %>
        <form style="margin-top:12px;" action="<%= ctx %>/orders" method="post"
              onsubmit="return confirmAction('Bạn có chắc muốn hủy đơn hàng này?');">
            <input type="hidden" name="action" value="cancel">
            <input type="hidden" name="orderId" value="<%= o.getId() %>">
            <button type="submit" class="btn btn-danger btn-sm">Hủy đơn hàng</button>
        </form>
    <% } %>
</div>

<table class="data-table">
    <thead>
        <tr>
            <th>Ảnh</th>
            <th>Tên món</th>
            <th>Đơn giá lúc đặt</th>
            <th>Số lượng</th>
            <th>Thành tiền</th>
        </tr>
    </thead>
    <tbody>
        <% if (details != null) {
               for (OrderDetail d : details) { %>
            <tr>
                <td><img class="thumb" src="<%= ctx %>/image?name=<%= d.getProductImage() == null ? "" : d.getProductImage() %>" alt=""></td>
                <td><b><%= d.getProductName() %></b></td>
                <td><%= String.format("%,.0f đ", d.getUnitPrice()) %></td>
                <td><%= d.getQuantity() %></td>
                <td><b><%= String.format("%,.0f đ", d.getSubtotal()) %></b></td>
            </tr>
        <%     }
           } %>
    </tbody>
</table>
<p style="margin-top:16px; font-size:20px; text-align:right;">
    Tổng cộng: <b style="color:#d32f2f;"><%= String.format("%,.0f đ", o.getTotalAmount()) %></b>
</p>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />