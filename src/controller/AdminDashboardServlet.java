package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bo.CategoryBO;
import model.bo.OrderBO;
import model.bo.ProductBO;
import model.bo.UserBO;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserBO userBO = new UserBO();
    private CategoryBO categoryBO = new CategoryBO();
    private ProductBO productBO = new ProductBO();
    private OrderBO orderBO = new OrderBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireAdmin(req, resp)) {
            return;
        }
        req.setAttribute("totalUsers", userBO.countAllUsers());
        req.setAttribute("totalCategories", categoryBO.countAllCategories());
        req.setAttribute("totalProducts", productBO.countAllProducts());
        req.setAttribute("totalOrders", orderBO.countAllOrders());
        req.setAttribute("pageTitle", "Bảng điều khiển Quản trị - FastFood DUT");
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp");
        rd.forward(req, resp);
    }
}