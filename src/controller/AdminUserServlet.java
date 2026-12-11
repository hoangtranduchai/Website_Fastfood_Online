package controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bean.User;
import model.bo.UserBO;

@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserBO userBO = new UserBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireAdmin(req, resp)) {
            return;
        }
        String action = getAction(req, "list");
        switch (action) {
            case "addForm":
                showAddForm(req, resp);
                break;
            case "editForm":
                showEditForm(req, resp);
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
        switch (action) {
            case "insert":
                handleInsert(req, resp);
                break;
            case "update":
                handleUpdate(req, resp);
                break;
            case "resetPassword":
                handleResetPassword(req, resp);
                break;
            case "delete":
                handleDelete(req, resp);
                break;
            case "deleteMany":
                handleDeleteMany(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/admin/users");
                break;
        }
    }

    private void showList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String criteria = req.getParameter("criteria");
        String keyword = req.getParameter("keyword");
        if (criteria == null || criteria.trim().isEmpty()) {
            criteria = "fullname";
        }
        ArrayList<User> users = userBO.searchUsers(criteria, keyword);
        req.setAttribute("users", users);
        req.setAttribute("criteria", criteria);
        req.setAttribute("keyword", keyword == null ? "" : keyword.trim());
        req.setAttribute("pageTitle", "Quản lý Tài khoản - Admin");
        forward(req, resp, "/WEB-INF/views/admin/userList.jsp");
    }

    private void showAddForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("mode", "add");
        req.setAttribute("pageTitle", "Thêm Tài khoản mới - Admin");
        forward(req, resp, "/WEB-INF/views/admin/userForm.jsp");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = parseInt(req.getParameter("id"), 0);
        User editUser = userBO.getUserById(id);
        if (editUser == null) {
            req.getSession().setAttribute("flashError", "Không tìm thấy tài khoản cần sửa!");
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        req.setAttribute("editUser", editUser);
        req.setAttribute("mode", "edit");
        req.setAttribute("pageTitle", "Cập nhật Tài khoản - Admin");
        forward(req, resp, "/WEB-INF/views/admin/userForm.jsp");
    }

    private void handleInsert(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User u = new User();
        u.setUsername(req.getParameter("username"));
        u.setPassword(req.getParameter("password"));
        u.setFullname(req.getParameter("fullname"));
        u.setPhone(req.getParameter("phone"));
        u.setAddress(req.getParameter("address"));
        u.setRole(req.getParameter("role"));
        u.setStatus(parseInt(req.getParameter("status"), 1));

        String result = userBO.insertUserByAdmin(u);
        if ("OK".equals(result)) {
            req.getSession().setAttribute("flashSuccess", "Thêm tài khoản mới thành công!");
        } else {
            req.getSession().setAttribute("flashError", result);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }

    private void handleUpdate(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentAdmin = AuthHelper.getCurrentUser(req);
        User u = new User();
        u.setId(parseInt(req.getParameter("id"), 0));
        u.setFullname(req.getParameter("fullname"));
        u.setPhone(req.getParameter("phone"));
        u.setAddress(req.getParameter("address"));
        u.setRole(req.getParameter("role"));
        u.setStatus(parseInt(req.getParameter("status"), 1));

        String result = userBO.updateUserByAdmin(u, currentAdmin.getId());
        if ("OK".equals(result)) {
            req.getSession().setAttribute("flashSuccess", "Cập nhật tài khoản thành công!");
        } else {
            req.getSession().setAttribute("flashError", result);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }

    private void handleResetPassword(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = parseInt(req.getParameter("id"), 0);
        if (userBO.resetPassword(id, "123456")) {
            req.getSession().setAttribute("flashSuccess", "Đã đặt lại mật khẩu tài khoản #" + id + " về mặc định '123456'!");
        } else {
            req.getSession().setAttribute("flashError", "Đặt lại mật khẩu thất bại!");
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }

    private void handleDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentAdmin = AuthHelper.getCurrentUser(req);
        int id = parseInt(req.getParameter("id"), 0);
        String result = userBO.deleteUser(id, currentAdmin.getId());
        if ("OK".equals(result)) {
            req.getSession().setAttribute("flashSuccess", "Đã xóa tài khoản thành công!");
        } else {
            req.getSession().setAttribute("flashError", result);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }

    private void handleDeleteMany(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentAdmin = AuthHelper.getCurrentUser(req);
        String[] selected = req.getParameterValues("selectedIds");
        if (selected == null || selected.length == 0) {
            req.getSession().setAttribute("flashError", "Vui lòng tích chọn ít nhất 1 tài khoản để xóa!");
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        int[] ids = new int[selected.length];
        for (int i = 0; i < selected.length; i++) {
            ids[i] = parseInt(selected[i], 0);
        }
        String summary = userBO.deleteMultipleUsers(ids, currentAdmin.getId());
        req.getSession().setAttribute("flashSuccess", summary);
        resp.sendRedirect(req.getContextPath() + "/admin/users");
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