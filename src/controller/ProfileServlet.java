package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bean.User;
import model.bo.UserBO;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserBO userBO = new UserBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireLogin(req, resp)) {
            return;
        }
        showProfile(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if (!AuthHelper.requireLogin(req, resp)) {
            return;
        }
        String action = getAction(req, "");
        switch (action) {
            case "updateProfile":
                handleUpdateProfile(req, resp);
                break;
            case "changePassword":
                handleChangePassword(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/profile");
                break;
        }
    }

    private void showProfile(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User sessionUser = AuthHelper.getCurrentUser(req);
        // Luon truy van truc tiep DB lay du lieu moi nhat
        User freshUser = userBO.getUserById(sessionUser.getId());
        if (freshUser != null) {
            req.getSession().setAttribute("currentUser", freshUser);
        }
        req.setAttribute("profileUser", freshUser);
        req.setAttribute("pageTitle", "Hồ sơ cá nhân - FastFood DUT");
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/WEB-INF/views/user/profile.jsp");
        rd.forward(req, resp);
    }

    private void handleUpdateProfile(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User sessionUser = AuthHelper.getCurrentUser(req);
        User updated = new User();
        updated.setId(sessionUser.getId());
        updated.setFullname(req.getParameter("fullname"));
        updated.setPhone(req.getParameter("phone"));
        updated.setAddress(req.getParameter("address"));

        if (userBO.updateProfile(updated)) {
            User freshUser = userBO.getUserById(sessionUser.getId());
            req.getSession().setAttribute("currentUser", freshUser);
            resp.sendRedirect(req.getContextPath() + "/profile?msg=profileUpdated");
        } else {
            resp.sendRedirect(req.getContextPath() + "/profile?error=updateFailed");
        }
    }

    private void handleChangePassword(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User sessionUser = AuthHelper.getCurrentUser(req);
        String oldPassword = req.getParameter("oldPassword");
        String newPassword = req.getParameter("newPassword");

        String result = userBO.changePassword(sessionUser.getId(), oldPassword, newPassword);
        if ("OK".equals(result)) {
            resp.sendRedirect(req.getContextPath() + "/profile?msg=passChanged");
        } else {
            req.setAttribute("passError", result);
            showProfile(req, resp);
        }
    }

    private String getAction(HttpServletRequest req, String defaultAction) {
        String action = req.getParameter("action");
        return (action == null || action.trim().isEmpty()) ? defaultAction : action.trim();
    }
}