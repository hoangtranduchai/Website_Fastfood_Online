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
import model.bean.Product;
import model.bo.CategoryBO;
import model.bo.ProductBO;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryBO categoryBO = new CategoryBO();
    private ProductBO productBO = new ProductBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = getAction(req, "list");
        switch (action) {
            case "detail":
                showDetail(req, resp);
                break;
            default:
                showListAndFilter(req, resp);
                break;
        }
    }

    private void showListAndFilter(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        String categoryIdStr = req.getParameter("categoryId");
        String minPriceStr = req.getParameter("minPrice");
        String maxPriceStr = req.getParameter("maxPrice");

        Integer categoryId = parseIntOrNull(categoryIdStr);
        Double minPrice = parseDoubleOrNull(minPriceStr);
        Double maxPrice = parseDoubleOrNull(maxPriceStr);

        ArrayList<Category> categories = categoryBO.getAllCategories();
        ArrayList<Product> products = productBO.searchActiveProducts(keyword, categoryId, minPrice, maxPrice);

        req.setAttribute("categories", categories);
        req.setAttribute("products", products);
        req.setAttribute("keyword", keyword == null ? "" : keyword.trim());
        req.setAttribute("selectedCategoryId", categoryId);
        req.setAttribute("minPrice", minPriceStr == null ? "" : minPriceStr.trim());
        req.setAttribute("maxPrice", maxPriceStr == null ? "" : maxPriceStr.trim());
        req.setAttribute("pageTitle", "Thực đơn món ăn - FastFood DUT");

        forward(req, resp, "/WEB-INF/views/user/productList.jsp");
    }

    private void showDetail(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Integer id = parseIntOrNull(req.getParameter("id"));
        if (id == null || id.intValue() <= 0) {
            resp.sendRedirect(req.getContextPath() + "/products");
            return;
        }
        Product product = productBO.getProductById(id.intValue());
        if (product == null || product.getStatus() != 1) {
            resp.sendRedirect(req.getContextPath() + "/products?error=notfound");
            return;
        }
        req.setAttribute("product", product);
        req.setAttribute("pageTitle", product.getName() + " - FastFood DUT");
        forward(req, resp, "/WEB-INF/views/user/productDetail.jsp");
    }

    private String getAction(HttpServletRequest req, String defaultAction) {
        String action = req.getParameter("action");
        return (action == null || action.trim().isEmpty()) ? defaultAction : action.trim();
    }

    private Integer parseIntOrNull(String val) {
        if (val == null || val.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(val.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Double parseDoubleOrNull(String val) {
        if (val == null || val.trim().isEmpty()) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(val.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        RequestDispatcher rd = getServletContext().getRequestDispatcher(path);
        rd.forward(req, resp);
    }
}