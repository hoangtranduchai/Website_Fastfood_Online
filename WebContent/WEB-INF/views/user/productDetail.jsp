<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.bean.Product" %>
<jsp:include page="/WEB-INF/views/common/header.jsp" />
<%
    String ctx = request.getContextPath();
    Product p = (Product) request.getAttribute("product");
%>
<p style="margin-bottom:14px;"><a href="<%= ctx %>/products">&larr; Quay lại Thực đơn</a></p>

<div class="detail-wrap">
    <div class="detail-img">
        <img src="<%= ctx %>/image?name=<%= p.getImage() == null ? "" : p.getImage() %>" alt="<%= p.getName() %>">
    </div>
    <div class="detail-info">
        <span class="badge badge-orange"><%= p.getCategoryName() %></span>
        <h2><%= p.getName() %></h2>
        <div class="card-price" style="font-size:26px;"><%= String.format("%,.0f đ", p.getPrice()) %></div>
        <p><%= (p.getDescription() == null || p.getDescription().isEmpty()) ? "Món ăn chế biến nóng giòn mỗi ngày." : p.getDescription() %></p>

        <form action="<%= ctx %>/cart" method="post" style="margin-top:12px; display:flex; align-items:center; gap:10px; flex-wrap:wrap;">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="productId" value="<%= p.getId() %>">
            <label><b>Số lượng:</b></label>
            <input type="number" name="quantity" value="1" min="1" max="50" class="form-control" style="width:90px;">
            <button type="submit" class="btn btn-primary">Thêm vào giỏ hàng</button>
        </form>
    </div>
</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />