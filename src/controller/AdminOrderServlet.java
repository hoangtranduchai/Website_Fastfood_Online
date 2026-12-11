package controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bean.Order;
import model.bean.OrderDetail;
import model.bo.OrderBO;

@WebServlet("/admin/orders")
public class AdminOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderBO orderBO = new OrderBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireAdmin(req, resp)) {
            return;
        }
        String action = getAction(req, "list");
        switch (action) {
            case "detail":
                showDetail(req, resp);
                break;
            default:
                showList(req, resp);
                break;
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if (!AuthHelper.requireAdmin(req, resp)) {
            return;
        }
        String action = getAction(req, "");
        if ("updateStatus".equals(action)) {
            handleUpdateStatus(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/orders");
        }
    }

    private void showList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String criteria = req.getParameter("criteria");
        String keyword = req.getParameter("keyword");
        if (criteria == null || criteria.trim().isEmpty()) {
            criteria = "customer";
        }
        ArrayList<Order> orders = orderBO.searchAdminOrders(criteria, keyword);
        req.setAttribute("orders", orders);
        req.setAttribute("criteria", criteria);
        req.setAttribute("keyword", keyword == null ? "" : keyword.trim());
        req.setAttribute("pageTitle", "Quản lý Đơn hàng - Admin");
        forward(req, resp, "/WEB-INF/views/admin/orderList.jsp");
    }

    private void showDetail(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int orderId = parseInt(req.getParameter("id"), 0);
        Order order = orderBO.getOrderById(orderId);
        if (order == null) {
            req.getSession().setAttribute("flashError", "Không tìm thấy đơn hàng!");
            resp.sendRedirect(req.getContextPath() + "/admin/orders");
            return;
        }
        ArrayList<OrderDetail> details = orderBO.getOrderDetailsByOrderId(orderId);
        ArrayList<String> nextStatuses = orderBO.getAllowedNextStatuses(order.getStatus());

        req.setAttribute("order", order);
        req.setAttribute("details", details);
        req.setAttribute("nextStatuses", nextStatuses);
        req.setAttribute("pageTitle", "Quản trị Đơn hàng #" + orderId);
        forward(req, resp, "/WEB-INF/views/admin/orderDetailAdmin.jsp");
    }

    private void handleUpdateStatus(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int orderId = parseInt(req.getParameter("orderId"), 0);
        String nextStatus = req.getParameter("status");
        String result = orderBO.updateOrderStatusByAdmin(orderId, nextStatus);
        if ("OK".equals(result)) {
            req.getSession().setAttribute("flashSuccess", "Đã cập nhật trạng thái đơn hàng #" + orderId + " thành '" + nextStatus + "'!");
        } else {
            req.getSession().setAttribute("flashError", result);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/orders?action=detail&id=" + orderId);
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