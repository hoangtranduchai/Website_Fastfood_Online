package controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import model.bean.Category;
import model.bean.Product;
import model.bo.CategoryBO;
import model.bo.ProductBO;

@WebServlet("/admin/products")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 10 * 1024 * 1024)
public class AdminProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ProductBO productBO = new ProductBO();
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
            case "deleteMany":
                handleDeleteMany(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/admin/products");
                break;
        }
    }

    private void showList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String criteria = req.getParameter("criteria");
        String keyword = req.getParameter("keyword");
        if (criteria == null || criteria.trim().isEmpty()) {
            criteria = "name";
        }
        ArrayList<Product> products = productBO.searchAdminProducts(criteria, keyword);
        req.setAttribute("products", products);
        req.setAttribute("criteria", criteria);
        req.setAttribute("keyword", keyword == null ? "" : keyword.trim());
        req.setAttribute("pageTitle", "Quản lý Món ăn - Admin");
        forward(req, resp, "/WEB-INF/views/admin/productList.jsp");
    }

    private void showAddForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ArrayList<Category> categories = categoryBO.getAllCategories();
        req.setAttribute("categories", categories);
        req.setAttribute("mode", "add");
        req.setAttribute("pageTitle", "Thêm Món ăn mới - Admin");
        forward(req, resp, "/WEB-INF/views/admin/productForm.jsp");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = parseInt(req.getParameter("id"), 0);
        Product product = productBO.getProductById(id);
        if (product == null) {
            req.getSession().setAttribute("flashError", "Không tìm thấy món ăn cần cập nhật!");
            resp.sendRedirect(req.getContextPath() + "/admin/products");
            return;
        }
        req.setAttribute("product", product);
        req.setAttribute("categories", categoryBO.getAllCategories());
        req.setAttribute("mode", "edit");
        req.setAttribute("pageTitle", "Cập nhật Món ăn - Admin");
        forward(req, resp, "/WEB-INF/views/admin/productForm.jsp");
    }

    private void handleInsert(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Product p = readProductFromRequest(req, "");
        if (productBO.insertProduct(p)) {
            req.getSession().setAttribute("flashSuccess", "Thêm món ăn mới thành công!");
        } else {
            req.getSession().setAttribute("flashError", "Thêm món ăn thất bại! Kiểm tra tên và giá (> 0).");
        }
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    private void handleUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = parseInt(req.getParameter("id"), 0);
        Product existing = productBO.getProductById(id);
        String oldImage = (existing != null && existing.getImage() != null) ? existing.getImage() : "";

        Product p = readProductFromRequest(req, oldImage);
        p.setId(id);

        if (productBO.updateProduct(p)) {
            req.getSession().setAttribute("flashSuccess", "Cập nhật món ăn thành công!");
        } else {
            req.getSession().setAttribute("flashError", "Cập nhật món ăn thất bại!");
        }
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    private void handleDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = parseInt(req.getParameter("id"), 0);
        String result = productBO.deleteProduct(id);
        if ("OK".equals(result)) {
            req.getSession().setAttribute("flashSuccess", "Đã xóa món ăn thành công!");
        } else {
            req.getSession().setAttribute("flashError", result);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    private void handleDeleteMany(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String[] selected = req.getParameterValues("selectedIds");
        if (selected == null || selected.length == 0) {
            req.getSession().setAttribute("flashError", "Vui lòng tích chọn ít nhất 1 món để xóa!");
            resp.sendRedirect(req.getContextPath() + "/admin/products");
            return;
        }
        int[] ids = new int[selected.length];
        for (int i = 0; i < selected.length; i++) {
            ids[i] = parseInt(selected[i], 0);
        }
        String summary = productBO.deleteMultipleProducts(ids);
        req.getSession().setAttribute("flashSuccess", summary);
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    private Product readProductFromRequest(HttpServletRequest req, String fallbackImage)
            throws ServletException, IOException {
        Product p = new Product();
        p.setName(req.getParameter("name"));
        p.setCategoryId(parseInt(req.getParameter("categoryId"), 1));
        p.setPrice(parseDouble(req.getParameter("price"), 0));
        p.setDescription(req.getParameter("description"));
        p.setStatus(parseInt(req.getParameter("status"), 1));
        p.setImage(saveUploadedImage(req, fallbackImage));
        return p;
    }

    private String saveUploadedImage(HttpServletRequest req, String fallbackImage)
            throws ServletException, IOException {
        Part imagePart = req.getPart("imageFile");
        if (imagePart != null && imagePart.getSize() > 0) {
            String submitted = Paths.get(imagePart.getSubmittedFileName()).getFileName().toString();
            String fileName = System.currentTimeMillis() + "_" + submitted.replaceAll("\\s+", "_");
            File uploadDir = new File(System.getProperty("user.home"), "fastfood_uploads");
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            imagePart.write(new File(uploadDir, fileName).getAbsolutePath());
            return fileName;
        }
        return fallbackImage;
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

    private double parseDouble(String val, double fallback) {
        try {
            return Double.parseDouble(val.trim());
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