<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Collection, model.bean.CartItem" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    Collection<CartItem> items = (Collection<CartItem>) request.getAttribute("cartItems");
    Double totalAmount = (Double) request.getAttribute("totalAmount");
    if (totalAmount == null) totalAmount = 0.0;
    String msg = request.getParameter("msg");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flashError");
%>

<h2 class="page-title">Giỏ hàng của bạn</h2>

<% if (flashError != null) { %>
    <div class="alert alert-error"><%= flashError %></div>
<% } %>

<% if ("added".equals(msg)) { %>
    <div class="alert alert-success">Đã thêm món ăn vào giỏ hàng!</div>
<% } else if ("updated".equals(msg)) { %>
    <div class="alert alert-success">Đã cập nhật số lượng món ăn!</div>
<% } else if ("removed".equals(msg)) { %>
    <div class="alert alert-info">Đã xóa món ăn khỏi giỏ hàng.</div>
<% } else if ("cleared".equals(msg)) { %>
    <div class="alert alert-info">Đã làm trống giỏ hàng.</div>
<% } %>

<% if (items == null || items.isEmpty()) { %>
    <div class="box">
        <p>Giỏ hàng của bạn đang trống.</p>
        <p style="margin-top:12px;"><a class="btn btn-primary" href="<%= ctx %>/products">Chọn món ngay &rarr;</a></p>
    </div>
<% } else { %>
    <table class="data-table">
        <thead>
            <tr>
                <th>Ảnh</th>
                <th>Tên món</th>
                <th>Đơn giá</th>
                <th>Số lượng</th>
                <th>Thành tiền</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <% for (CartItem item : items) { %>
                <tr>
                    <td><img class="thumb" src="<%= ctx %>/image?name=<%= item.getProduct().getImage() == null ? "" : item.getProduct().getImage() %>" alt=""></td>
                    <td><b><%= item.getProduct().getName() %></b></td>
                    <td><%= String.format("%,.0f đ", item.getProduct().getPrice()) %></td>
                    <td>
                        <form class="inline-form" action="<%= ctx %>/cart" method="post" style="display:flex; gap:6px; align-items:center;">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="productId" value="<%= item.getProduct().getId() %>">
                            <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="0" max="50" class="form-control" style="width:75px;">
                            <button type="submit" class="btn btn-secondary btn-sm">Cập nhật</button>
                        </form>
                    </td>
                    <td><b><%= String.format("%,.0f đ", item.getSubtotal()) %></b></td>
                    <td>
                        <form class="inline-form" action="<%= ctx %>/cart" method="post" onsubmit="return confirmAction('Xóa món này khỏi giỏ hàng?');">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="productId" value="<%= item.getProduct().getId() %>">
                            <button type="submit" class="btn btn-danger btn-sm">Xóa</button>
                        </form>
                    </td>
                </tr>
            <% } %>
        </tbody>
    </table>

    <div class="box" style="margin-top:18px; display:flex; justify-content:space-between; align-items:center; flex-wrap:wrap; gap:12px;">
        <div>
            <form class="inline-form" action="<%= ctx %>/cart" method="post" onsubmit="return confirmAction('Làm trống toàn bộ giỏ hàng?');">
                <input type="hidden" name="action" value="clear">
                <button type="submit" class="btn btn-secondary">Xóa toàn bộ giỏ</button>
            </form>
            <a class="btn btn-secondary" href="<%= ctx %>/products">Tiếp tục chọn món</a>
        </div>
        <div style="text-align:right;">
            <p style="font-size:20px; margin-bottom:10px;">Tổng cộng: <b style="color:#d32f2f;"><%= String.format("%,.0f đ", totalAmount) %></b></p>
            <a class="btn btn-primary" href="<%= ctx %>/orders?action=checkoutForm">Tiến hành đặt hàng (Checkout) &rarr;</a>
        </div>
    </div>
<% } %>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />