package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.bean.Product;

public class ProductDAO {
    private static final String BASE_SELECT =
            "SELECT p.id, p.name, p.category_id, c.name AS category_name, "
            + "p.price, p.image, p.description, p.status "
            + "FROM products p INNER JOIN categories c ON p.category_id = c.id ";

    public ArrayList<Product> getActiveProducts() {
        ArrayList<Product> list = new ArrayList<Product>();
        String sql = BASE_SELECT + "WHERE p.status = 1 ORDER BY p.id DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    public ArrayList<Product> getAllProducts() {
        ArrayList<Product> list = new ArrayList<Product>();
        String sql = BASE_SELECT + "ORDER BY p.id DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    public Product getProductById(int id) {
        String sql = BASE_SELECT + "WHERE p.id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return null;
    }

    // Tim kiem & loc ket hop cho Khach hang (chi lay status = 1)
    public ArrayList<Product> searchActiveProducts(String keyword, Integer categoryId,
                                                   Double minPrice, Double maxPrice) {
        ArrayList<Product> list = new ArrayList<Product>();
        StringBuilder sql = new StringBuilder(BASE_SELECT + "WHERE p.status = 1 ");
        ArrayList<Object> params = new ArrayList<Object>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND (p.name LIKE ? OR p.description LIKE ?) ");
            String kw = "%" + keyword.trim() + "%";
            params.add(kw);
            params.add(kw);
        }
        if (categoryId != null && categoryId.intValue() > 0) {
            sql.append("AND p.category_id = ? ");
            params.add(categoryId);
        }
        if (minPrice != null && minPrice.doubleValue() >= 0) {
            sql.append("AND p.price >= ? ");
            params.add(minPrice);
        }
        if (maxPrice != null && maxPrice.doubleValue() >= 0) {
            sql.append("AND p.price <= ? ");
            params.add(maxPrice);
        }
        sql.append("ORDER BY p.id DESC");

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                Object val = params.get(i);
                if (val instanceof String) {
                    ps.setString(i + 1, (String) val);
                } else if (val instanceof Integer) {
                    ps.setInt(i + 1, ((Integer) val).intValue());
                } else if (val instanceof Double) {
                    ps.setDouble(i + 1, ((Double) val).doubleValue());
                }
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    // Tim kiem theo tieu chi cho Admin (whitelist cot chong SQL Injection)
    public ArrayList<Product> searchAdminProducts(String criteria, String keyword) {
        ArrayList<Product> list = new ArrayList<Product>();
        String sql;
        boolean searchById = "id".equals(criteria);

        if (searchById) {
            sql = BASE_SELECT + "WHERE p.id = ? ORDER BY p.id DESC";
        } else if ("category".equals(criteria)) {
            sql = BASE_SELECT + "WHERE c.name LIKE ? ORDER BY p.id DESC";
        } else {
            sql = BASE_SELECT + "WHERE p.name LIKE ? ORDER BY p.id DESC";
        }

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            if (searchById) {
                ps.setInt(1, Integer.parseInt(keyword.trim()));
            } else {
                ps.setString(1, "%" + keyword.trim() + "%");
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (NumberFormatException nfe) {
            return list; // Nhap chu vao tim theo ID -> tra danh sach rong an toan
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    public boolean insertProduct(Product p) {
        String sql = "INSERT INTO products (name, category_id, price, image, description, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getCategoryId());
            ps.setDouble(3, p.getPrice());
            ps.setString(4, p.getImage());
            ps.setString(5, p.getDescription());
            ps.setInt(6, p.getStatus());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(null, ps, conn);
        }
        return false;
    }

    public boolean updateProduct(Product p) {
        String sql = "UPDATE products SET name = ?, category_id = ?, price = ?, "
                   + "image = ?, description = ?, status = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getCategoryId());
            ps.setDouble(3, p.getPrice());
            ps.setString(4, p.getImage());
            ps.setString(5, p.getDescription());
            ps.setInt(6, p.getStatus());
            ps.setInt(7, p.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(null, ps, conn);
        }
        return false;
    }

    public int countOrderDetailsByProduct(int productId) {
        String sql = "SELECT COUNT(*) FROM order_details WHERE product_id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, productId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return 0;
    }

    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(null, ps, conn);
        }
        return false;
    }

    public int countAllProducts() {
        String sql = "SELECT COUNT(*) FROM products";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return 0;
    }

    private Product mapRow(ResultSet rs) throws Exception {
        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("category_id"),
                rs.getString("category_name"),
                rs.getDouble("price"),
                rs.getString("image"),
                rs.getString("description"),
                rs.getInt("status")
        );
    }
}