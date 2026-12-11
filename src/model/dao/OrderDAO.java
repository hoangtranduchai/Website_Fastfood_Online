package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import model.bean.Order;
import model.bean.OrderDetail;

public class OrderDAO {

    // Tao don hang + chi tiet don hang trong 1 Transaction an toan; tra ve orderId moi (hoac -1 neu loi)
    public int createOrder(Order order, ArrayList<OrderDetail> details) {
        String sqlOrder = "INSERT INTO orders (user_id, customer_name, phone, address, total_amount, status) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";
        String sqlDetail = "INSERT INTO order_details (order_id, product_id, quantity, unit_price) "
                         + "VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement psOrder = null;
        PreparedStatement psDetail = null;
        ResultSet rsKeys = null;
        try {
            conn = DBConnect.getConnection();
            conn.setAutoCommit(false);

            psOrder = conn.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS);
            psOrder.setInt(1, order.getUserId());
            psOrder.setString(2, order.getCustomerName());
            psOrder.setString(3, order.getPhone());
            psOrder.setString(4, order.getAddress());
            psOrder.setDouble(5, order.getTotalAmount());
            psOrder.setString(6, order.getStatus());
            psOrder.executeUpdate();

            rsKeys = psOrder.getGeneratedKeys();
            int newOrderId = -1;
            if (rsKeys.next()) {
                newOrderId = rsKeys.getInt(1);
            }
            if (newOrderId <= 0) {
                conn.rollback();
                return -1;
            }

            psDetail = conn.prepareStatement(sqlDetail);
            for (int i = 0; i < details.size(); i++) {
                OrderDetail d = details.get(i);
                psDetail.setInt(1, newOrderId);
                psDetail.setInt(2, d.getProductId());
                psDetail.setInt(3, d.getQuantity());
                psDetail.setDouble(4, d.getUnitPrice());
                psDetail.executeUpdate();
            }

            conn.commit();
            return newOrderId;
        } catch (Exception e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return -1;
        } finally {
            if (psDetail != null) {
                try {
                    psDetail.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DBConnect.closeResources(rsKeys, psOrder, conn);
        }
    }

    public ArrayList<Order> getOrdersByUserId(int userId) {
        ArrayList<Order> list = new ArrayList<Order>();
        String sql = "SELECT id, user_id, customer_name, phone, address, total_amount, status, created_at "
                   + "FROM orders WHERE user_id = ? ORDER BY id DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapOrder(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    public ArrayList<Order> getAllOrders() {
        ArrayList<Order> list = new ArrayList<Order>();
        String sql = "SELECT id, user_id, customer_name, phone, address, total_amount, status, created_at "
                   + "FROM orders ORDER BY id DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapOrder(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    // Tim kiem don hang cho Admin (whitelist tieu chi chong SQL Injection)
    public ArrayList<Order> searchAdminOrders(String criteria, String keyword) {
        ArrayList<Order> list = new ArrayList<Order>();
        String sql;
        boolean searchById = "id".equals(criteria);

        if (searchById) {
            sql = "SELECT id, user_id, customer_name, phone, address, total_amount, status, created_at "
                + "FROM orders WHERE id = ? ORDER BY id DESC";
        } else if ("status".equals(criteria)) {
            sql = "SELECT id, user_id, customer_name, phone, address, total_amount, status, created_at "
                + "FROM orders WHERE status LIKE ? ORDER BY id DESC";
        } else {
            sql = "SELECT id, user_id, customer_name, phone, address, total_amount, status, created_at "
                + "FROM orders WHERE customer_name LIKE ? OR phone LIKE ? ORDER BY id DESC";
        }

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            if (searchById) {
                ps.setInt(1, Integer.parseInt(keyword.trim()));
            } else if ("status".equals(criteria)) {
                ps.setString(1, "%" + keyword.trim() + "%");
            } else {
                String kw = "%" + keyword.trim() + "%";
                ps.setString(1, kw);
                ps.setString(2, kw);
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapOrder(rs));
            }
        } catch (NumberFormatException nfe) {
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    public Order getOrderById(int orderId) {
        String sql = "SELECT id, user_id, customer_name, phone, address, total_amount, status, created_at "
                   + "FROM orders WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, orderId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapOrder(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return null;
    }

    public ArrayList<OrderDetail> getOrderDetailsByOrderId(int orderId) {
        ArrayList<OrderDetail> list = new ArrayList<OrderDetail>();
        String sql = "SELECT od.id, od.order_id, od.product_id, p.name AS product_name, "
                   + "p.image AS product_image, od.quantity, od.unit_price "
                   + "FROM order_details od INNER JOIN products p ON od.product_id = p.id "
                   + "WHERE od.order_id = ? ORDER BY od.id ASC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, orderId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new OrderDetail(
                        rs.getInt("id"),
                        rs.getInt("order_id"),
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("product_image"),
                        rs.getInt("quantity"),
                        rs.getDouble("unit_price")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(rs, ps, conn);
        }
        return list;
    }

    public boolean updateOrderStatus(int orderId, String newStatus) {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, newStatus);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnect.closeResources(null, ps, conn);
        }
        return false;
    }

    public int countAllOrders() {
        String sql = "SELECT COUNT(*) FROM orders";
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

    private Order mapOrder(ResultSet rs) throws Exception {
        return new Order(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("customer_name"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getDouble("total_amount"),
                rs.getString("status"),
                rs.getTimestamp("created_at")
        );
    }
}