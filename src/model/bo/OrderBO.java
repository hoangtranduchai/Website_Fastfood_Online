package model.bo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import model.bean.CartItem;
import model.bean.Order;
import model.bean.OrderDetail;
import model.bean.Product;
import model.dao.OrderDAO;
import model.dao.ProductDAO;

public class OrderBO {
    public static final String STATUS_PENDING = "Chờ xác nhận";
    public static final String STATUS_SHIPPING = "Đang giao";
    public static final String STATUS_COMPLETED = "Hoàn thành";
    public static final String STATUS_CANCELLED = "Đã hủy";

    private OrderDAO orderDAO = new OrderDAO();
    private ProductDAO productDAO = new ProductDAO();

    // Dat hang tu gio: kiem tra lai gia va status = 1 truc tiep tu DB
    // Tra ve: >0 la orderId moi; -1 thieu thong tin/gio rong; -2 co mon ngung ban; -3 loi DB
    public int placeOrder(int userId, String customerName, String phone, String address,
                          LinkedHashMap<Integer, CartItem> cart) {
        if (cart == null || cart.isEmpty()
                || customerName == null || customerName.trim().isEmpty()
                || phone == null || phone.trim().isEmpty()
                || address == null || address.trim().isEmpty()) {
            return -1;
        }

        ArrayList<OrderDetail> details = new ArrayList<OrderDetail>();
        double totalAmount = 0;

        for (CartItem item : cart.values()) {
            if (item == null || item.getProduct() == null || item.getQuantity() <= 0) {
                continue;
            }
            // Truy van lai DB kiem tra trang thai dang ban va don gia hien hanh
            Product liveProduct = productDAO.getProductById(item.getProduct().getId());
            if (liveProduct == null || liveProduct.getStatus() != 1) {
                return -2;
            }
            OrderDetail od = new OrderDetail();
            od.setProductId(liveProduct.getId());
            od.setQuantity(item.getQuantity());
            od.setUnitPrice(liveProduct.getPrice());
            details.add(od);
            totalAmount += liveProduct.getPrice() * item.getQuantity();
        }

        if (details.isEmpty()) {
            return -1;
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setCustomerName(customerName.trim());
        order.setPhone(phone.trim());
        order.setAddress(address.trim());
        order.setTotalAmount(totalAmount);
        order.setStatus(STATUS_PENDING);

        int newId = orderDAO.createOrder(order, details);
        return (newId > 0) ? newId : -3;
    }

    public ArrayList<Order> getOrdersByUserId(int userId) {
        return orderDAO.getOrdersByUserId(userId);
    }

    public ArrayList<Order> getAllOrders() {
        return orderDAO.getAllOrders();
    }

    public ArrayList<Order> searchAdminOrders(String criteria, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return orderDAO.getAllOrders();
        }
        return orderDAO.searchAdminOrders(criteria, keyword);
    }

    public Order getOrderById(int orderId) {
        return orderDAO.getOrderById(orderId);
    }

    public ArrayList<OrderDetail> getOrderDetailsByOrderId(int orderId) {
        return orderDAO.getOrderDetailsByOrderId(orderId);
    }

    // User tu huy don: kiem tra dung chu don (chong IDOR) va chi huy khi con "Cho xac nhan"
    public String cancelOrderByUser(int orderId, int currentUserId) {
        Order order = orderDAO.getOrderById(orderId);
        if (order == null || order.getUserId() != currentUserId) {
            return "Bạn không có quyền hủy đơn hàng này!";
        }
        if (!STATUS_PENDING.equals(order.getStatus())) {
            return "Chỉ có thể hủy đơn khi đang ở trạng thái Chờ xác nhận!";
        }
        return orderDAO.updateOrderStatus(orderId, STATUS_CANCELLED) ? "OK" : "Hủy đơn hàng thất bại!";
    }

    // Admin duyet don 1 chieu: Cho xac nhan -> Dang giao -> Hoan thanh (hoac Da huy)
    public String updateOrderStatusByAdmin(int orderId, String nextStatus) {
        Order order = orderDAO.getOrderById(orderId);
        if (order == null) {
            return "Không tìm thấy đơn hàng!";
        }
        if (!isValidTransition(order.getStatus(), nextStatus)) {
            return "Chuyển trạng thái không hợp lệ từ '" + order.getStatus() + "' sang '" + nextStatus + "'!";
        }
        return orderDAO.updateOrderStatus(orderId, nextStatus) ? "OK" : "Cập nhật trạng thái thất bại!";
    }

    public ArrayList<String> getAllowedNextStatuses(String currentStatus) {
        ArrayList<String> list = new ArrayList<String>();
        if (STATUS_PENDING.equals(currentStatus)) {
            list.add(STATUS_SHIPPING);
            list.add(STATUS_CANCELLED);
        } else if (STATUS_SHIPPING.equals(currentStatus)) {
            list.add(STATUS_COMPLETED);
            list.add(STATUS_CANCELLED);
        }
        return list; // Hoan thanh & Da huy bi khoa -> tra danh sach rong
    }

    private boolean isValidTransition(String currentStatus, String nextStatus) {
        ArrayList<String> allowed = getAllowedNextStatuses(currentStatus);
        return allowed.contains(nextStatus);
    }

    public int countAllOrders() {
        return orderDAO.countAllOrders();
    }
}