package controller;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.bean.User;

public class AuthHelper {
    // Lay nguoi dung hien tai trong Session (null = Guest)
    public static User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (User) session.getAttribute("currentUser");
    }

    // Bat buoc da dang nhap (chan Guest vao Cart, Order, Profile)
    public static boolean requireLogin(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        if (getCurrentUser(request) == null) {
            response.sendRedirect(request.getContextPath() + "/auth?action=loginForm");
            return false;
        }
        return true;
    }

    // Bat buoc quyen Admin (chan Guest va User thuong)
    public static boolean requireAdmin(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        User u = getCurrentUser(request);
        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/auth?action=loginForm");
            return false;
        }
        if (!"admin".equals(u.getRole())) {
            response.sendRedirect(request.getContextPath() + "/home?error=forbidden");
            return false;
        }
        return true;
    }
}