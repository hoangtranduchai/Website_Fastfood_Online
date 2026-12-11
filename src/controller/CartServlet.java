package controller;

import java.io.IOException;
import java.util.LinkedHashMap;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.bean.CartItem;
import model.bean.Product;
import model.bo.ProductBO;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ProductBO productBO = new ProductBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireLogin(req, resp)) {
            return;
        }
        showCart(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if (!AuthHelper.requireLogin(req, resp)) {
            return;
        }
        String action = getAction(req, "");
        switch (action) {
            case "add":
                handleAdd(req, resp);
                break;
            case "update":
                handleUpdate(req, resp);
                break;
            case "remove":
                handleRemove(req, resp);
                break;
            case "clear":
                handleClear(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/cart");
                break;
        }
    }

    private void showCart(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LinkedHashMap<Integer, CartItem> cart = getOrCreateCart(req.getSession());
        double totalAmount = 0;
        for (CartItem item : cart.values()) {
            totalAmount += item.getSubtotal();
        }
        req.setAttribute("cartItems", cart.values());
        req.setAttribute("totalAmount", totalAmount);
        req.setAttribute("pageTitle", "Giỏ hàng của bạn - FastFood DUT");
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/WEB-INF/views/user/cart.jsp");
        rd.forward(req, resp);
    }

    private void handleAdd(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int productId = parseInt(req.getParameter("productId"), 0);
        int quantity = parseInt(req.getParameter("quantity"), 1);
        if (quantity <= 0) {
            quantity = 1;
        }

        // Kiem tra lai DB: chi cho phep them mon dang ban (status = 1)
        Product product = productBO.getProductById(productId);
        if (product == null || product.getStatus() != 1) {
            resp.sendRedirect(req.getContextPath() + "/products?error=unavailable");
            return;
        }

        LinkedHashMap<Integer, CartItem> cart = getOrCreateCart(req.getSession());
        if (cart.containsKey(productId)) {
            CartItem existing = cart.get(productId);
            existing.setProduct(product);
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            cart.put(productId, new CartItem(product, quantity));
        }
        resp.sendRedirect(req.getContextPath() + "/cart?msg=added");
    }

    private void handleUpdate(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int productId = parseInt(req.getParameter("productId"), 0);
        int quantity = parseInt(req.getParameter("quantity"), 0);
        LinkedHashMap<Integer, CartItem> cart = getOrCreateCart(req.getSession());

        if (cart.containsKey(productId)) {
            if (quantity <= 0) {
                cart.remove(productId);
            } else {
                cart.get(productId).setQuantity(quantity);
            }
        }
        resp.sendRedirect(req.getContextPath() + "/cart?msg=updated");
    }

    private void handleRemove(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int productId = parseInt(req.getParameter("productId"), 0);
        LinkedHashMap<Integer, CartItem> cart = getOrCreateCart(req.getSession());
        cart.remove(productId);
        resp.sendRedirect(req.getContextPath() + "/cart?msg=removed");
    }

    private void handleClear(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LinkedHashMap<Integer, CartItem> cart = getOrCreateCart(req.getSession());
        cart.clear();
        resp.sendRedirect(req.getContextPath() + "/cart?msg=cleared");
    }

    @SuppressWarnings("unchecked")
    private LinkedHashMap<Integer, CartItem> getOrCreateCart(HttpSession session) {
        LinkedHashMap<Integer, CartItem> cart = (LinkedHashMap<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<Integer, CartItem>();
            session.setAttribute("cart", cart);
        }
        return cart;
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
}