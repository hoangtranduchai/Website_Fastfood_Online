<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.bean.Order, model.bean.OrderDetail" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    Order o = (Order) request.getAttribute("order");
    ArrayList<OrderDetail> details = (ArrayList<OrderDetail>) request.getAttribute("details");
    ArrayList<String> nextStatuses = (ArrayList<String>) request.getAttribute("nextStatuses");

    String flashSuccess = (String) session.getAttribute("flashSuccess");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashSuccess");
    session.removeAttribute("flashError");
%>

<p style="margin-bottom:14px;"><a href="<%= ctx %>/admin/orders">&larr; Quay lại Danh sách Đơn hàng</a></p>

<% if (flashSuccess != null) { %>
    <div class="alert alert-success"><%= flashSuccess %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<div class="box">
    <h2 class="page-title">Quản trị Đơn hàng #<%= o.getId() %></h2>
    <p><b>Khách hàng:</b> <%= o.getCustomerName() %> | <b>SĐT:</b> <%= o.getPhone() %></p>
    <p><b>Địa chỉ giao:</b> <%= o.getAddress() %></p>
    <p><b>Ngày đặt:</b> <%= o.getCreatedAt() %> | <b>Trạng thái hiện tại:</b> <span class="badge badge-blue"><%= o.getStatus() %></span></p>

    <div style="margin-top:16px; padding-top:14px; border-top:1px solid #eee;">
        <% if (nextStatuses != null && !nextStatuses.isEmpty()) { %>
            <form action="<%= ctx %>/admin/orders" method="post" style="display:flex; align-items:center; gap:10px; flex-wrap:wrap;">
                <input type="hidden" name="action" value="updateStatus">
                <input type="hidden" name="orderId" value="<%= o.getId() %>">
                <label><b>Cập nhật trạng thái kế tiếp (1 chiều):</b></label>
                <select name="status" class="form-control" style="width:auto;">
                    <% for (String st : nextStatuses) { %>
                        <option value="<%= st %>"><%= st %></option>
                    <% } %>
                </select>
                <button type="submit" class="btn btn-primary btn-sm">Cập nhật trạng thái</button>
            </form>
        <% } else { %>
            <div class="alert alert-info" style="margin-bottom:0;">
                Đơn hàng đang ở trạng thái cuối (<b><%= o.getStatus() %></b>), đã khóa không thể thay đổi thêm.
            </div>
        <% } %>
    </div>
</div>

<table class="data-table">
    <thead>
        <tr>
            <th>Ảnh</th>
            <th>Tên món</th>
            <th>Đơn giá</th>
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
    Tổng giá trị đơn: <b style="color:#d32f2f;"><%= String.format("%,.0f đ", o.getTotalAmount()) %></b>
</p>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />