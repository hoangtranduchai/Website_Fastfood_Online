<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Collection, model.bean.CartItem, model.bean.User" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    Collection<CartItem> items = (Collection<CartItem>) request.getAttribute("cartItems");
    Double totalAmount = (Double) request.getAttribute("totalAmount");
    if (totalAmount == null) totalAmount = 0.0;
    User u = (User) request.getAttribute("checkoutUser");

    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashError");
%>

<h2 class="page-title">Xác nhận đặt hàng (Checkout)</h2>

<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<div style="display:grid; grid-template-columns:repeat(auto-fit, minmax(320px, 1fr)); gap:20px;">
    <div class="box">
        <h3 style="margin-bottom:14px;">Thông tin giao hàng</h3>
        <form name="frmCheckout" action="<%= ctx %>/orders" method="post" onsubmit="return validateCheckoutForm();">
            <input type="hidden" name="action" value="placeOrder">
            <div class="form-group">
                <label>Họ tên người nhận (*)</label>
                <input type="text" name="customerName" class="form-control"
                       value="<%= (u != null && u.getFullname() != null) ? u.getFullname() : "" %>">
            </div>
            <div class="form-group">
                <label>Số điện thoại (*)</label>
                <input type="text" name="phone" class="form-control"
                       value="<%= (u != null && u.getPhone() != null) ? u.getPhone() : "" %>">
            </div>
            <div class="form-group">
                <label>Địa chỉ giao hàng (*)</label>
                <textarea name="address" class="form-control" rows="3"><%= (u != null && u.getAddress() != null) ? u.getAddress() : "" %></textarea>
            </div>
            <button type="submit" class="btn btn-primary">Xác nhận đặt hàng</button>
            <a class="btn btn-secondary" href="<%= ctx %>/cart">Quay lại giỏ hàng</a>
        </form>
    </div>

    <div class="box">
        <h3 style="margin-bottom:14px;">Tóm tắt đơn hàng</h3>
        <table class="data-table">
            <thead>
                <tr>
                    <th>Món ăn</th>
                    <th>SL</th>
                    <th>Thành tiền</th>
                </tr>
            </thead>
            <tbody>
                <% if (items != null) {
                       for (CartItem item : items) { %>
                    <tr>
                        <td><%= item.getProduct().getName() %></td>
                        <td><%= item.getQuantity() %></td>
                        <td><%= String.format("%,.0f đ", item.getSubtotal()) %></td>
                    </tr>
                <%     }
                   } %>
            </tbody>
        </table>
        <p style="margin-top:14px; font-size:20px; text-align:right;">
            Tổng thanh toán: <b style="color:#d32f2f;"><%= String.format("%,.0f đ", totalAmount) %></b>
        </p>
    </div>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />