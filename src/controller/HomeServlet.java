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

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryBO categoryBO = new CategoryBO();
    private ProductBO productBO = new ProductBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ArrayList<Category> categories = categoryBO.getAllCategories();
        ArrayList<Product> products = productBO.getActiveProducts();

        req.setAttribute("categories", categories);
        req.setAttribute("products", products);
        req.setAttribute("pageTitle", "Trang chủ - FastFood DUT");

        RequestDispatcher rd = getServletContext().getRequestDispatcher("/WEB-INF/views/user/home.jsp");
        rd.forward(req, resp);
    }
}