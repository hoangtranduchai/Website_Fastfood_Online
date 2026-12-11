# Website Fastfood Online — Đồ án môn Công nghệ Web (Trường Đại học Bách Khoa Đà Nẵng)

Website bán đồ ăn nhanh trực tuyến xây dựng bằng **Java JSP-Servlet theo mô hình MVC** (3 vai trò: `guest`, `user`, `admin`).

## 1. Môi trường yêu cầu
- **IDE:** Eclipse IDE for Enterprise Java and Web Developers (2026-09 hoặc tương đương)
- **JDK:** JDK 21
- **Web Server:** Apache Tomcat 9.0
- **CSDL:** XAMPP MySQL (`localhost:3306`, user `root`, mật khẩu rỗng `""`, DB `fastfood_online`, collation `utf8_unicode_ci`)
- **JDBC Driver:** Đã đóng gói sẵn `WebContent/WEB-INF/lib/mysql-connector-j-8.0.33.jar`

## 2. Hướng dẫn cài đặt & chạy
1. **Nạp CSDL:** Mở XAMPP (Start Apache & MySQL) → vào `http://localhost/phpmyadmin` → Import file `Database/fastfood_online.sql`.
2. **Import vào Eclipse:** `File → Import → General → Existing Projects into Workspace` → chọn thư mục `Website_Fastfood_Online`.
   *(Nếu máy dùng phiên bản JDK hoặc tên Tomcat khác: chuột phải project → Properties → Project Facets → chọn lại Java & Targeted Runtime là Tomcat 9 trên máy.)*
3. **Chạy ứng dụng:** Chuột phải vào project → `Run As → Run on Server` (chọn `Apache Tomcat v9.0`) → truy cập `http://localhost:8080/Website_Fastfood_Online/`.

## 3. Quy trình GitHub Flow
1. Luôn tách nhánh mới từ `main`: `git switch main` → `git pull` → `git switch -c feat/ISSUE-XX-mo-ta`
2. Commit nhỏ, rõ ràng (`feat(module): ...`, `fix(module): ...`)
3. Kéo `main` mới nhất & test xanh trên Tomcat 9 local trước khi `git push -u origin <ten-nhanh>`
4. Mở Pull Request ghi `Closes #XX` → chờ 1 thành viên **Approve** → **Merge** (nhánh remote tự động xóa) → xóa nhánh local (`git branch -d <ten-nhanh>`).