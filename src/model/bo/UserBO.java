package model.bo;

import java.util.ArrayList;
import model.bean.User;
import model.dao.UserDAO;

public class UserBO {
    private UserDAO userDAO = new UserDAO();

    public User login(String username, String password) {
        if (username == null || password == null
                || username.trim().isEmpty() || password.trim().isEmpty()) {
            return null;
        }
        return userDAO.findByUsernameAndPassword(username.trim(), password);
    }

    // Tra ve "OK" neu dang ky thanh cong; tra ve thong bao loi neu trung/thieu du lieu
    public String register(User u) {
        if (u == null || u.getUsername() == null || u.getUsername().trim().isEmpty()
                || u.getPassword() == null || u.getPassword().length() < 4
                || u.getFullname() == null || u.getFullname().trim().isEmpty()) {
            return "Vui lòng nhập đầy đủ Tên đăng nhập, Mật khẩu (>= 4 ký tự) và Họ tên!";
        }
        u.setUsername(u.getUsername().trim());
        u.setFullname(u.getFullname().trim());
        if (userDAO.existsByUsername(u.getUsername())) {
            return "Tên đăng nhập '" + u.getUsername() + "' đã tồn tại!";
        }
        u.setRole("user");
        u.setStatus(1);
        return userDAO.insertUser(u) ? "OK" : "Đăng ký thất bại, vui lòng thử lại!";
    }

    public ArrayList<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

    public ArrayList<User> searchUsers(String criteria, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return userDAO.getAllUsers();
        }
        return userDAO.searchUsers(criteria, keyword);
    }

    public String insertUserByAdmin(User u) {
        if (u == null || u.getUsername() == null || u.getUsername().trim().isEmpty()
                || u.getPassword() == null || u.getPassword().length() < 4
                || u.getFullname() == null || u.getFullname().trim().isEmpty()) {
            return "Vui lòng nhập đầy đủ thông tin tài khoản (mật khẩu >= 4 ký tự)!";
        }
        u.setUsername(u.getUsername().trim());
        u.setFullname(u.getFullname().trim());
        if (userDAO.existsByUsername(u.getUsername())) {
            return "Tên đăng nhập '" + u.getUsername() + "' đã tồn tại!";
        }
        if (!"admin".equals(u.getRole())) {
            u.setRole("user");
        }
        return userDAO.insertUser(u) ? "OK" : "Thêm tài khoản thất bại!";
    }

    public String updateUserByAdmin(User u, int currentAdminId) {
        if (u == null || u.getId() <= 0 || u.getFullname() == null || u.getFullname().trim().isEmpty()) {
            return "Thông tin cập nhật không hợp lệ!";
        }
        if (u.getId() == currentAdminId && (u.getStatus() == 0 || !"admin".equals(u.getRole()))) {
            return "Không thể tự khóa hoặc hạ quyền tài khoản Admin đang đăng nhập!";
        }
        u.setFullname(u.getFullname().trim());
        return userDAO.updateUserByAdmin(u) ? "OK" : "Cập nhật tài khoản thất bại!";
    }

    public boolean updateProfile(User u) {
        if (u == null || u.getId() <= 0 || u.getFullname() == null || u.getFullname().trim().isEmpty()) {
            return false;
        }
        u.setFullname(u.getFullname().trim());
        return userDAO.updateProfile(u);
    }

    public String changePassword(int userId, String oldPassword, String newPassword) {
        User current = userDAO.getUserById(userId);
        if (current == null) {
            return "Không tìm thấy tài khoản!";
        }
        if (!current.getPassword().equals(oldPassword)) {
            return "Mật khẩu hiện tại không đúng!";
        }
        if (newPassword == null || newPassword.length() < 4) {
            return "Mật khẩu mới phải có ít nhất 4 ký tự!";
        }
        return userDAO.updatePassword(userId, newPassword) ? "OK" : "Đổi mật khẩu thất bại!";
    }

    public boolean resetPassword(int userId, String newPassword) {
        if (userId <= 0 || newPassword == null || newPassword.length() < 4) {
            return false;
        }
        return userDAO.updatePassword(userId, newPassword);
    }

    public String deleteUser(int id, int currentAdminId) {
        if (id == currentAdminId) {
            return "Không thể tự xóa tài khoản Admin đang đăng nhập!";
        }
        int orderCount = userDAO.countOrdersByUser(id);
        if (orderCount > 0) {
            return "Không thể xóa tài khoản này vì đã phát sinh " + orderCount
                 + " đơn hàng! Vui lòng chuyển trạng thái sang Bị khóa.";
        }
        return userDAO.deleteUser(id) ? "OK" : "Xóa tài khoản thất bại!";
    }

    public String deleteMultipleUsers(int[] ids, int currentAdminId) {
        if (ids == null || ids.length == 0) {
            return "Vui lòng chọn ít nhất 1 tài khoản để xóa!";
        }
        int deleted = 0;
        int skipped = 0;
        for (int i = 0; i < ids.length; i++) {
            int uid = ids[i];
            if (uid == currentAdminId || userDAO.countOrdersByUser(uid) > 0) {
                skipped++;
            } else if (userDAO.deleteUser(uid)) {
                deleted++;
            }
        }
        if (skipped > 0) {
            return "Đã xóa " + deleted + " tài khoản; bỏ qua " + skipped
                 + " tài khoản (đang đăng nhập hoặc đã phát sinh đơn hàng).";
        }
        return "Đã xóa thành công " + deleted + " tài khoản!";
    }

    public int countAllUsers() {
        return userDAO.countAllUsers();
    }
}