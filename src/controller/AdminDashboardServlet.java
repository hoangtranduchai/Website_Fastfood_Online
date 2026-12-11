package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bo.UserBO;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserBO userBO = new UserBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireAdmin(req, resp)) {
            return;
        }
        req.setAttribute("totalUsers", userBO.countAllUsers());
        req.setAttribute("pageTitle", "Bảng điều khiển Quản trị - FastFood DUT");
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp");
        rd.forward(req, resp);
    }
}