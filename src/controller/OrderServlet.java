package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bean.CartItem;
import model.bean.Order;
import model.bean.OrderDetail;
import model.bean.User;
import model.bo.OrderBO;
import model.bo.UserBO;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderBO orderBO = new OrderBO();
    private UserBO userBO = new UserBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireLogin(req, resp)) {
            return;
        }
        String action = getAction(req, "history");
        switch (action) {
            case "checkoutForm":
                showCheckoutForm(req, resp);
                break;
            case "detail":
                showOrderDetail(req, resp);
                break;
            default:
                showOrderHistory(req, resp);
                break;
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if (!AuthHelper.requireLogin(req, resp)) {
            return;
        }
        String action = getAction(req, "");
        switch (action) {
            case "placeOrder":
                handlePlaceOrder(req, resp);
                break;
            case "cancel":
                handleCancelOrder(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/orders");
                break;
        }
    }

    @SuppressWarnings("unchecked")
    private void showCheckoutForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        LinkedHashMap<Integer, CartItem> cart =
                (LinkedHashMap<Integer, CartItem>) req.getSession().getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            req.getSession().setAttribute("flashError", "Giỏ hàng trống, vui lòng chọn món trước khi đặt hàng!");
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }

        double totalAmount = 0;
        for (CartItem item : cart.values()) {
            totalAmount += item.getSubtotal();
        }

        User sessionUser = AuthHelper.getCurrentUser(req);
        User freshUser = userBO.getUserById(sessionUser.getId());

        req.setAttribute("cartItems", cart.values());
        req.setAttribute("totalAmount", totalAmount);
        req.setAttribute("checkoutUser", freshUser != null ? freshUser : sessionUser);
        req.setAttribute("pageTitle", "Xác nhận đặt hàng - FastFood DUT");
        forward(req, resp, "/WEB-INF/views/order/checkout.jsp");
    }

    private void showOrderHistory(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User currentUser = AuthHelper.getCurrentUser(req);
        ArrayList<Order> orders = orderBO.getOrdersByUserId(currentUser.getId());
        req.setAttribute("orders", orders);
        req.setAttribute("pageTitle", "Đơn hàng của tôi - FastFood DUT");
        forward(req, resp, "/WEB-INF/views/order/orderHistory.jsp");
    }

    private void showOrderDetail(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int orderId = parseInt(req.getParameter("id"), 0);
        User currentUser = AuthHelper.getCurrentUser(req);
        Order order = orderBO.getOrderById(orderId);

        // Chong IDOR: User chi duoc xem don hang cua chinh minh
        if (order == null || order.getUserId() != currentUser.getId()) {
            req.getSession().setAttribute("flashError", "Không tìm thấy đơn hàng hoặc bạn không có quyền xem!");
            resp.sendRedirect(req.getContextPath() + "/orders");
            return;
        }

        ArrayList<OrderDetail> details = orderBO.getOrderDetailsByOrderId(orderId);
        req.setAttribute("order", order);
        req.setAttribute("details", details);
        req.setAttribute("pageTitle", "Chi tiết đơn hàng #" + orderId + " - FastFood DUT");
        forward(req, resp, "/WEB-INF/views/order/orderDetail.jsp");
    }

    @SuppressWarnings("unchecked")
    private void handlePlaceOrder(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentUser = AuthHelper.getCurrentUser(req);
        LinkedHashMap<Integer, CartItem> cart =
                (LinkedHashMap<Integer, CartItem>) req.getSession().getAttribute("cart");

        String customerName = req.getParameter("customerName");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");

        int resultId = orderBO.placeOrder(currentUser.getId(), customerName, phone, address, cart);
        if (resultId > 0) {
            req.getSession().removeAttribute("cart");
            req.getSession().setAttribute("flashSuccess", "Đặt hàng thành công! Mã đơn hàng của bạn là #" + resultId);
            resp.sendRedirect(req.getContextPath() + "/orders?action=detail&id=" + resultId);
        } else if (resultId == -2) {
            req.getSession().setAttribute("flashError", "Trong giỏ có món vừa ngừng bán! Vui lòng kiểm tra lại giỏ hàng.");
            resp.sendRedirect(req.getContextPath() + "/cart");
        } else {
            req.getSession().setAttribute("flashError", "Đặt hàng thất bại! Vui lòng kiểm tra đầy đủ thông tin giao hàng.");
            resp.sendRedirect(req.getContextPath() + "/orders?action=checkoutForm");
        }
    }

    private void handleCancelOrder(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int orderId = parseInt(req.getParameter("orderId"), 0);
        User currentUser = AuthHelper.getCurrentUser(req);
        String result = orderBO.cancelOrderByUser(orderId, currentUser.getId());
        if ("OK".equals(result)) {
            req.getSession().setAttribute("flashSuccess", "Đã hủy đơn hàng #" + orderId + " thành công!");
        } else {
            req.getSession().setAttribute("flashError", result);
        }
        resp.sendRedirect(req.getContextPath() + "/orders");
    }

    private String getAction(HttpServletRequest req, String defaultAction) {
        String action = req.getParameter("action");
        return (action == null || action.trim().isEmpty()) ? defaultAction : action.trim();
    }

    private int parseInt(String val, int fallback) {
        try {
            return Integer.parseInt(val.trim());
        } catch (Exception e) {
            return fallback;
        }
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        RequestDispatcher rd = getServletContext().getRequestDispatcher(path);
        rd.forward(req, resp);
    }
}