package model.bo;

import java.util.ArrayList;
import model.bean.Product;
import model.dao.ProductDAO;

public class ProductBO {
    private ProductDAO productDAO = new ProductDAO();

    public ArrayList<Product> getActiveProducts() {
        return productDAO.getActiveProducts();
    }

    public ArrayList<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    public Product getProductById(int id) {
        return productDAO.getProductById(id);
    }

    public ArrayList<Product> searchActiveProducts(String keyword, Integer categoryId,
                                                   Double minPrice, Double maxPrice) {
        return productDAO.searchActiveProducts(keyword, categoryId, minPrice, maxPrice);
    }

    public ArrayList<Product> searchAdminProducts(String criteria, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return productDAO.getAllProducts();
        }
        return productDAO.searchAdminProducts(criteria, keyword);
    }

    public boolean insertProduct(Product p) {
        if (p == null || p.getName() == null || p.getName().trim().isEmpty() || p.getPrice() <= 0) {
            return false;
        }
        p.setName(p.getName().trim());
        return productDAO.insertProduct(p);
    }

    public boolean updateProduct(Product p) {
        if (p == null || p.getId() <= 0 || p.getName() == null || p.getName().trim().isEmpty() || p.getPrice() <= 0) {
            return false;
        }
        p.setName(p.getName().trim());
        return productDAO.updateProduct(p);
    }

    // Xoa 1 mon: chan xoa neu da phat sinh don hang (ON DELETE RESTRICT)
    public String deleteProduct(int id) {
        int orderCount = productDAO.countOrderDetailsByProduct(id);
        if (orderCount > 0) {
            return "Không thể xóa món này vì đã có trong " + orderCount
                 + " dòng đơn hàng! Vui lòng chuyển trạng thái sang Ngừng bán.";
        }
        return productDAO.deleteProduct(id) ? "OK" : "Xóa món ăn thất bại!";
    }

    // Xoa nhieu bang Checkbox: xoa cac mon hop le, bo qua an toan mon da co don
    public String deleteMultipleProducts(int[] ids) {
        if (ids == null || ids.length == 0) {
            return "Vui lòng chọn ít nhất 1 món để xóa!";
        }
        int deleted = 0;
        int skipped = 0;
        for (int i = 0; i < ids.length; i++) {
            if (productDAO.countOrderDetailsByProduct(ids[i]) > 0) {
                skipped++;
            } else if (productDAO.deleteProduct(ids[i])) {
                deleted++;
            }
        }
        if (skipped > 0) {
            return "Đã xóa " + deleted + " món; bỏ qua " + skipped
                 + " món vì đã phát sinh đơn hàng (gợi ý chuyển Ngừng bán).";
        }
        return "Đã xóa thành công " + deleted + " món ăn!";
    }

    public int countAllProducts() {
        return productDAO.countAllProducts();
    }
}