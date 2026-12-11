package controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bean.Category;
import model.bo.CategoryBO;

@WebServlet("/admin/categories")
public class AdminCategoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryBO categoryBO = new CategoryBO();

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
            case "delete":
                handleDelete(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/admin/categories");
                break;
        }
    }

    private void showList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        ArrayList<Category> categories = categoryBO.searchCategories(keyword);
        req.setAttribute("categories", categories);
        req.setAttribute("keyword", keyword == null ? "" : keyword.trim());
        req.setAttribute("pageTitle", "Quản lý Danh mục - Admin");
        forward(req, resp, "/WEB-INF/views/admin/categoryList.jsp");
    }

    private void showAddForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("mode", "add");
        req.setAttribute("pageTitle", "Thêm Danh mục mới - Admin");
        forward(req, resp, "/WEB-INF/views/admin/categoryForm.jsp");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = parseInt(req.getParameter("id"), 0);
        Category category = categoryBO.getCategoryById(id);
        if (category == null) {
            req.getSession().setAttribute("flashError", "Không tìm thấy danh mục cần sửa!");
            resp.sendRedirect(req.getContextPath() + "/admin/categories");
            return;
        }
        req.setAttribute("mode", "edit");
        req.setAttribute("category", category);
        req.setAttribute("pageTitle", "Cập nhật Danh mục - Admin");
        forward(req, resp, "/WEB-INF/views/admin/categoryForm.jsp");
    }

    private void handleInsert(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Category c = new Category();
        c.setName(req.getParameter("name"));
        c.setDescription(req.getParameter("description"));

        if (categoryBO.insertCategory(c)) {
            req.getSession().setAttribute("flashSuccess", "Thêm danh mục mới thành công!");
        } else {
            req.getSession().setAttribute("flashError", "Thêm danh mục thất bại! Tên danh mục không được để trống.");
        }
        resp.sendRedirect(req.getContextPath() + "/admin/categories");
    }

    private void handleUpdate(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Category c = new Category();
        c.setId(parseInt(req.getParameter("id"), 0));
        c.setName(req.getParameter("name"));
        c.setDescription(req.getParameter("description"));

        if (categoryBO.updateCategory(c)) {
            req.getSession().setAttribute("flashSuccess", "Cập nhật danh mục thành công!");
        } else {
            req.getSession().setAttribute("flashError", "Cập nhật danh mục thất bại!");
        }
        resp.sendRedirect(req.getContextPath() + "/admin/categories");
    }

    private void handleDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = parseInt(req.getParameter("id"), 0);
        String result = categoryBO.deleteCategory(id);
        if ("OK".equals(result)) {
            req.getSession().setAttribute("flashSuccess", "Đã xóa danh mục thành công!");
        } else {
            req.getSession().setAttribute("flashError", result);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/categories");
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