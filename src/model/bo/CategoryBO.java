package model.bo;

import java.util.ArrayList;
import model.bean.Category;
import model.dao.CategoryDAO;

public class CategoryBO {
    private CategoryDAO categoryDAO = new CategoryDAO();

    public ArrayList<Category> getAllCategories() {
        return categoryDAO.getAllCategories();
    }

    public Category getCategoryById(int id) {
        return categoryDAO.getCategoryById(id);
    }

    public ArrayList<Category> searchCategories(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return categoryDAO.getAllCategories();
        }
        return categoryDAO.searchCategories(keyword.trim());
    }

    public boolean insertCategory(Category c) {
        if (c == null || c.getName() == null || c.getName().trim().isEmpty()) {
            return false;
        }
        c.setName(c.getName().trim());
        c.setDescription(c.getDescription() == null ? "" : c.getDescription().trim());
        return categoryDAO.insertCategory(c);
    }

    public boolean updateCategory(Category c) {
        if (c == null || c.getId() <= 0 || c.getName() == null || c.getName().trim().isEmpty()) {
            return false;
        }
        c.setName(c.getName().trim());
        c.setDescription(c.getDescription() == null ? "" : c.getDescription().trim());
        return categoryDAO.updateCategory(c);
    }

    // Tra ve "OK" neu xoa thanh cong; tra ve thong bao loi ro rang neu vi pham ON DELETE RESTRICT
    public String deleteCategory(int id) {
        int productCount = categoryDAO.countProductsByCategory(id);
        if (productCount > 0) {
            return "Không thể xóa danh mục này vì đang chứa " + productCount + " món ăn!";
        }
        boolean deleted = categoryDAO.deleteCategory(id);
        return deleted ? "OK" : "Xóa danh mục thất bại hoặc danh mục không tồn tại!";
    }

    public int countAllCategories() {
        return categoryDAO.countAllCategories();
    }
}