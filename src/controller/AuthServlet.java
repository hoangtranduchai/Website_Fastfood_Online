package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.bean.User;
import model.bo.UserBO;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserBO userBO = new UserBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = getAction(req, "loginForm");
        switch (action) {
            case "registerForm":
                showRegisterForm(req, resp);
                break;
            default:
                showLoginForm(req, resp);
                break;
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = getAction(req, "");
        switch (action) {
            case "login":
                handleLogin(req, resp);
                break;
            case "register":
                handleRegister(req, resp);
                break;
            case "logout":
                handleLogout(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/auth?action=loginForm");
                break;
        }
    }

    private void showLoginForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (AuthHelper.getCurrentUser(req) != null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }
        req.setAttribute("pageTitle", "Đăng nhập - FastFood DUT");
        forward(req, resp, "/WEB-INF/views/auth/login.jsp");
    }

    private void showRegisterForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (AuthHelper.getCurrentUser(req) != null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }
        req.setAttribute("pageTitle", "Đăng ký tài khoản - FastFood DUT");
        forward(req, resp, "/WEB-INF/views/auth/register.jsp");
    }

    private void handleLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = userBO.login(username, password);
        if (user == null) {
            req.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
            req.setAttribute("oldUsername", username);
            req.setAttribute("pageTitle", "Đăng nhập - FastFood DUT");
            forward(req, resp, "/WEB-INF/views/auth/login.jsp");
            return;
        }
        if (user.getStatus() == 0) {
            req.setAttribute("error", "Tài khoản này đã bị quản trị viên khóa!");
            req.setAttribute("oldUsername", username);
            req.setAttribute("pageTitle", "Đăng nhập - FastFood DUT");
            forward(req, resp, "/WEB-INF/views/auth/login.jsp");
            return;
        }

        HttpSession session = req.getSession(true);
        session.setAttribute("currentUser", user);

        if ("admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
        } else {
            resp.sendRedirect(req.getContextPath() + "/home");
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User u = new User();
        u.setUsername(req.getParameter("username"));
        u.setPassword(req.getParameter("password"));
        u.setFullname(req.getParameter("fullname"));
        u.setPhone(req.getParameter("phone"));
        u.setAddress(req.getParameter("address"));

        String result = userBO.register(u);
        if (!"OK".equals(result)) {
            req.setAttribute("error", result);
            req.setAttribute("formUser", u);
            req.setAttribute("pageTitle", "Đăng ký tài khoản - FastFood DUT");
            forward(req, resp, "/WEB-INF/views/auth/register.jsp");
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/auth?action=loginForm&msg=registered");
    }

    private void handleLogout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        resp.sendRedirect(req.getContextPath() + "/auth?action=loginForm&msg=logout");
    }

    private String getAction(HttpServletRequest req, String defaultAction) {
        String action = req.getParameter("action");
        return (action == null || action.trim().isEmpty()) ? defaultAction : action.trim();
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        RequestDispatcher rd = getServletContext().getRequestDispatcher(path);
        rd.forward(req, resp);
    }
}