# TÀI LIỆU KIẾN THỨC CHUẨN & QUY CHUẨN PHONG CÁCH CODE — MÔN CÔNG NGHỆ WEB (ĐH BÁCH KHOA ĐÀ NẴNG)

> **Mục đích tài liệu:** Đây là **Nguồn chân lý duy nhất (Single Source of Truth)** tổng hợp đầy đủ 100% kiến thức từ **toàn bộ 8 tệp Slide PDF (~368 trang)**, **toàn bộ 126 ảnh độc lập trên lớp** (lọc từ 183 tệp ảnh `.jpg`) và **toàn bộ 4 video bài giảng độc lập** (lọc từ 7 tệp `.mp4`, tổng thời lượng **7 phút 51 giây**, đã phân tích nguyên văn lời giảng của **Thầy Mai Văn Hà** cùng toàn bộ khung hình độ phân giải gốc 720×1280 — gồm bảng phấn, vở ghi, slide chiếu, EditPlus, Eclipse Indigo, phpMyAdmin và trình duyệt demo).
>
> **Đối tượng sử dụng:** Sinh viên và trợ lý AI khi xây dựng dự án môn học **`Website_Fastfood_Online`** (và các bài thực hành / đồ án môn Công nghệ Web).

---

## MỤC LỤC NHANH

- [PHẦN 0: GIAO THỨC BẮT BUỘC DÀNH CHO AI (STRICT COURSE-ONLY PROTOCOL)](#phần-0-giao-thức-bắt-buộc-dành-cho-ai-strict-course-only-protocol)
- [PHẦN 1: CHƯƠNG 1 — INTERNET, MẠNG MÁY TÍNH & KIẾN TRÚC WEB](#phần-1-chương-1--internet-mạng-máy-tính--kiến-trúc-web)
- [PHẦN 2: CHƯƠNG 2 — NGÔN NGỮ HTML](#phần-2-chương-2--ngôn-ngữ-html)
- [PHẦN 3: CHƯƠNG 3 — NGÔN NGỮ JAVASCRIPT & DOM LEVEL 0](#phần-3-chương-3--ngôn-ngữ-javascript--dom-level-0)
- [PHẦN 4: CHƯƠNG 4A — PHP, MYSQL, SQL & BÀI THỰC HÀNH SỐ 3 (`QuanLyNSPB`)](#phần-4-chương-4a--php-mysql-sql--bài-thực-hành-số-3-quanlynspb)
- [PHẦN 5: MÔ HÌNH MVC TRONG PHP THUẦN (`MVC_EXAMPLE` & `MVC_EXAMPLE1`)](#phần-5-mô-hình-mvc-trong-php-thuần-mvc_example--mvc_example1)
- [PHẦN 6: CHƯƠNG 4B — JAVA WEB: JSP, SERVLET, JDBC & MÔ HÌNH MVC JAVA](#phần-6-chương-4b--java-web-jsp-servlet-jdbc--mô-hình-mvc-java)
- [PHẦN 7: CHƯƠNG 5 — CÀI ĐẶT & CẤU HÌNH WEB SERVER (PHẠM VI HỌC THỰC TẾ)](#phần-7-chương-5--cài-đặt--cấu-hình-web-server-phạm-vi-học-thực-tế)
- [PHẦN 8: "DNA PHONG CÁCH GIẢNG VIÊN", BẢNG LỖI SLIDE & KHUNG ÁP DỤNG CHO `Website_Fastfood_Online`](#phần-8-dna-phong-cách-giảng-viên-bảng-lỗi-slide--khung-áp-dụng-cho-website_fastfood_online)
- [PHẦN 9: NGÂN HÀNG 20 CÂU HỎI VẤN ĐÁP & CHECKLIST BẢO VỆ ĐỒ ÁN CHUẨN GIẢNG VIÊN](#phần-9-ngân-hàng-20-câu-hỏi-vấn-đáp--checklist-bảo-vệ-đồ-án-chuẩn-giảng-viên)
- [PHẦN 10: QUY CHUẨN TRIỂN KHAI CHÍNH THỨC DỰ ÁN `Website_Fastfood_Online` (JSP-SERVLET MVC — TEAM 3 NGƯỜI — PHIÊN BẢN v2.1)](#phần-10-quy-chuẩn-triển-khai-chính-thức-dự-án-website_fastfood_online-jsp-servlet-mvc--team-3-người--phiên-bản-v21)

---

# PHẦN 0: GIAO THỨC BẮT BUỘC DÀNH CHO AI (STRICT COURSE-ONLY PROTOCOL)

## 0.1. Luật Tối Thượng Khi AI Phát Triển Dự Án Môn Học

Khi nhận yêu cầu thiết kế, viết mã, sửa lỗi hoặc mở rộng dự án môn học **`Website_Fastfood_Online`** dựa trên tệp tài liệu này, **AI BẮT BUỘC PHẢI TUÂN THỦ 4 QUY TẮC SAU:**

1. **CHỈ DÙNG KIẾN THỨC TRONG TÀI LIỆU NÀY (COURSE-ONLY GROUNDING):**
   - Mọi kiến trúc, cấu trúc thư mục, cú pháp ngôn ngữ, cách kết nối CSDL, cách truyền dữ liệu, cách điều hướng và phong cách đặt tên **phải bám sát 100%** các mẫu đã dạy trong Slide, ảnh chụp và video giảng trên lớp (liệt kê ở các Phần 1–8).
   - **KHÔNG** tự ý áp dụng kỹ thuật hiện đại, design pattern nâng cao, thư viện bên thứ ba hay framework ngoài chương trình.
2. **DANH SÁCH ĐƯỢC PHÉP vs. BỊ CẤM:**

| Nhóm | ✅ ĐƯỢC PHÉP SỬ DỤNG (Chuẩn bài giảng) | ❌ BỊ CẤM TỰ Ý SỬ DỤNG (Kiến thức bên ngoài) |
|---|---|---|
| **Frontend** | HTML thuần (**đuôi `.html`, không dùng `.htm`**), CSS thuần, JavaScript thuần (DOM Level 0 `document.<form>.<input>` hoặc DOM cơ bản) | React, Vue, Angular, Next.js, TypeScript, jQuery, Bootstrap, Tailwind CSS, Sass/SCSS, Webpack/Vite, **AJAX (`XMLHttpRequest` / `fetch()` — không học trên lớp, cấm dùng trong `Website_Fastfood_Online`)** |
| **Backend Nhánh PHP** | PHP thuần (không framework), cấu trúc thủ tục `QuanLyNSPB` (`<chucnang>.php` + `xuli<chucnang>.php`) **HOẶC** PHP MVC thuần kiểu thầy (`Controller/C_*.php` viết gọn kiểu Thin Dispatcher, `Model/M_*.php`, `Model/E_*.php`, `View/*.html` hoặc `.php`, `index.php`), kết nối MySQL bằng **`mysqli_*` dạng thủ tục** (`mysqli_connect`, `mysqli_select_db`, `mysqli_query`, `mysqli_fetch_array`, `mysqli_free_result`, `mysqli_close`), điều hướng `header("Location: ...")` kèm `exit;` | Laravel, CodeIgniter, Symfony, Composer, PSR-4 Autoloading, Namespace phức tạp, PDO, ORM (Eloquent/Doctrine), Blade/Twig, REST API JSON phức tạp, JWT, Dependency Injection Container |
| **Backend Nhánh Java** | Dynamic Web Project (Eclipse + Apache Tomcat), JSP thuần (Model 1) **HOẶC** Java MVC Model 2 chuẩn thầy (`src/controller/*Servlet.java`, `src/model/bo/*BO.java`, `src/model/dao/*DAO.java`, `src/model/bean/*.java`, `WebContent/WEB-INF/views/*.jsp`), Servlet kế thừa `HttpServlet` với `@WebServlet(...)`, tách sạch `doGet`/`doPost`, `RequestDispatcher.forward()`, `response.sendRedirect()`, `HttpSession`, JDBC (`Class.forName`, `DriverManager.getConnection`, `Statement`/`PreparedStatement`, `ResultSet`), JSP Scriptlet `<% %>` & Expression `<%= %>` | Spring Boot, Spring MVC, Hibernate/JPA, Maven/Gradle, đóng gói `.war` (chưa học), Connection Pool / Allaire JRun (không học trên lớp), Thymeleaf, JSF, Lombok, Microservices, GraphQL, JSTL/EL |
| **CSDL & Môi trường** | MySQL (XAMPP + phpMyAdmin, **`CHARACTER SET utf8 COLLATE utf8_unicode_ci`**), câu lệnh SQL cơ bản (`SELECT`, `INSERT INTO`, `UPDATE`, `DELETE`, `WHERE`, `GROUP BY`, `HAVING`, `ORDER BY`, `BETWEEN`, `LIKE`) | MongoDB/NoSQL, PostgreSQL, Prisma, Migration CLI, Docker Compose phức tạp |

3. **GIAO THỨC NGOẠI LỆ BẮT BUỘC (MANDATORY EXTERNAL KNOWLEDGE DISCLOSURE):**
   - Trong trường hợp **BẮT BUỘC** phải dùng một kiến thức/kỹ thuật không có trong slide, ảnh hoặc video lớp học (ví dụ: PHP 7/8 đã xóa `mysql_*`, cần `session_start()` cho giỏ hàng/đăng nhập trong PHP, cần `mysqli_set_charset($link, "utf8")` / `utf8_unicode_ci` để không vỡ tiếng Việt, cần upload ảnh món ăn bằng `enctype="multipart/form-data"` + `$_FILES` / `@MultipartConfig`, cần `isset()` để PHP 8 không báo lỗi, cần `PreparedStatement` chống lỗi SQL khi tên món có dấu nháy đơn `'`, cần `jakarta.servlet.*` trên Tomcat 10+, hoặc CSS Flexbox/Grid cho giao diện Fastfood đẹp mắt):
   - **AI PHẢI DỪNG LẠI / TÁCH RIÊNG MỘT KHỐI CẢNH BÁO TƯỜNG MINH** theo đúng mẫu sau trước hoặc ngay bên cạnh phần code đó:

   ```markdown
   > ⚠️ [KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]
   > - **Tên kỹ thuật / hàm / cú pháp:** ...
   > - **Tại sao bắt buộc phải dùng (vì sao kiến thức trong slide/lớp chưa đủ hoặc sẽ bị lỗi):** ...
   > - **Giải thích chi tiết, dễ hiểu (từng dòng / từng tham số để trả lời vấn đáp):** ...
   > - **Cách đối chiếu với code của giảng viên:** ...
   ```

4. **ƯU TIÊN DỄ HIỂU KHI VẤN ĐÁP:**
   - Mọi đoạn code viết cho dự án phải đơn giản, sáng sủa, theo đúng luồng tư duy của thầy (không viết "mánh khóe" khó hiểu), để sinh viên đọc vào hiểu 100% và giải thích được từng dòng trước giảng viên.

## 0.2. Kiểm Kê Nguồn Tài Liệu Đã Phân Tích

| Nguồn | Tệp / Nhóm | Quy mô | Nội dung chính |
|---|---|---|---|
| **Slide PDF** | `CongNgheWeb_Session1.pdf` | 41 trang | Chương 1: Mạng máy tính, Internet, TCP/IP, IP, Domain, Dịch vụ Internet, Kiến trúc WWW, URL, HTTP, 3 lớp & 4 mô hình Client/Server |
| **Slide PDF** | `CongNgheWeb_Session2.pdf` | 29 trang | Chương 2: HTML, SGML, Tag, Head/Body, Heading, Table, Form/Input, Frameset/Frame, Hyperlink |
| **Slide PDF** | `CongNgheWeb_Session3.pdf` | 40 trang | Chương 3: JavaScript cơ bản, 9 sự kiện, Cây DOM Level 0 (`window`, `document`, `form`, `links`, các control), Đối tượng tự định nghĩa (`new`, `this`, `with`), 6 đối tượng có sẵn |
| **Slide PDF** | `CongNgheWeb_Session4.pdf` | 156 trang | Chương 4A: PHP cơ bản, MySQL trong PHP, Hàm, `header()`, `include/require`, Chuỗi, Công nghệ AJAX (XML/DOM/XHTML/CSS/DHTML/`XMLHttpRequest`), SQL |
| **Slide PDF** | `CongNgheWeb_Session5.pdf` | 65 trang | Chương 4B & 5: JSP cơ bản, 5 đối tượng mặc định, JDBC (4 loại driver & kết nối), Web Server Allaire JRun 3.1 & Connection Pool |
| **Slide PDF** | `Mô Hinh MVC-PHP.pdf` | 31 trang | Lý thuyết MVC, mối quan hệ 3 tầng, ứng dụng mẫu PHP thuần `MVC-EXAMPLE` (full code 5 file) |
| **Slide PDF** | `Minh Hoạ JSP Có Kết Nối Cơ Sở Dữ Liệu MySQL.pdf` | 2 trang | Code mẫu JSP Model 1 kết nối MySQL `DULIEU`: `login.jsp`, `checkLogin.jsp`, `welcome.jsp` |
| **Slide PDF** | `Minh hoạ ví dụ MVC.pdf` | 4 trang | Code mẫu Java JSP/Servlet MVC (`MVCSample`): `CheckLoginServlet`, `CheckLoginBO`, `CheckLoginDAO`, `Wife`, `login.jsp`, `welcome.jsp` |
| **Ảnh lớp học** | `Anh_va_Video_tren_lop\*.jpg` | 183 tệp (**126 ảnh độc lập**, 57 bản trùng lặp SHA-256) | Bảng phấn IPv4 5 lớp/Subnet/MAC/OSI/TCP-IP/DNS/Email/Hình XYZ/JS DOM; Đề & code thật **Bài TH Số 3 (`QuanLyNSPB`)** (`connect.php`, `capnhat.php`, `form_capnhat.php`, `xulicapnhat.php`, `xoatatca.php`, `xulixoatatca1.php`, danh sách 32 file); Buổi **PHP MVC** (`MVC_EXAMPLE` & `MVC_EXAMPLE1` có thêm `insertStudent`/`updateStudent`); Buổi **JSP & Java MVC** (`JSPSample1`, 5 bước JDBC, **4 slide lý thuyết + 7 nguyên tắc bắt buộc của MVC**, demo chạy thật trên Eclipse + Tomcat v7.0) |
| **Video lớp học** | `Anh_va_Video_tren_lop\*.mp4` | 7 tệp (**4 video độc lập**, 3 bản trùng/SD; tổng **07:51** âm thanh + 720×1280) | • **Video 1 (02:48)** `...1793669620056_...mp4` *(SD trùng: `...1793594265983_...mp4`)*: Demo thật `QuanLyNSPB` (`chen.php` dùng `<select>` khóa ngoại → `xemthongtinnv.php`; `capnhat.php` → `form_capnhat.php` khóa chính `readonly`), **cảnh báo bắt buộc truy vấn lại DB trong `form_capnhat.php` (chống dữ liệu cũ đa người dùng)**, soi nguyên văn 20 dòng `xulixoatatca1.php` & `xoatatca.php`, xác nhận 5 thư mục & 32 file trong `phpcode/`.<br>• **Video 2a (01:58)** `...1794198355879_...mp4` *(bản re-encode trùng: `...1794655785338_...mp4`)*: Lộ **đủ 8 file View `.html`** trong `MVC_EXAMPLE1\View\`, phạm vi buổi đầu (`StudentList` + `StudentDetail`), khởi chạy `xampp-control.exe`, soi `phpMyAdmin 3.3.9` CSDL `dulieu` (5 bảng, 4 dòng mẫu `sinhvien`), chạy thật `localhost/MVC_EXAMPLE1/` (`index.php`, query `?mod3='1'`, `C_Student.php`).<br>• **Video 2b (00:08)** `...1794198355881_...mp4` *(trùng SHA-256: `...1794655785344_...mp4`)*: Duyệt `E:\xampp\htdocs\` (lộ lộ trình `QuanLyNSPB` → `QLNSPB_MVC` / `BaiTapMVC` / `MVC_EXAMPLE` / `MVC_EXAMPLE1`), mở `MVC_EXAMPLE\index.php` trong EditPlus.<br>• **Video 3 (02:57)** `...1794802391270_...mp4`: Quy trình **8 bước tạo Dynamic Web Project** (`JSPSample555`) trên **Eclipse Indigo portable + Tomcat v7.0** (vào `Other... → Web`, **bắt buộc tích `Generate web.xml`**, đổi `ISO-8859-1` → `UTF-8`), **cảnh báo bắt buộc add `mysql-connector-java-bin.jar`**, mở code thật `JSPSample1` (`checkLogin1.jsp`, `login/checkLogin/welcome.jsp`) & bảng phấn lộ mốc `Session & Cookies`. |

---

# PHẦN 1: CHƯƠNG 1 — INTERNET, MẠNG MÁY TÍNH & KIẾN TRÚC WEB

*(Nguồn: `CongNgheWeb_Session1.pdf` + Bảng đen/Vở ghi các buổi tháng 09/2026: `1.jpg`, `2.jpg`, `3.jpg`, `4.jpg`, `IMG_17887081...`, `IMG_17887084...`, `IMG_17887561...`)*

## 1.1. Chương Trình Môn Học (Slide 2 — Session 1)
1. **Chương 1: Internet và Web** — Tầm nhìn mạng Internet, vai trò trang web, các thành phần hệ thống Website.
2. **Chương 2: HTML và CSS** — Ngôn ngữ HTML và CSS để tạo các trang web sống động.
3. **Chương 3: Ngôn ngữ JavaScript** — Kỹ thuật lập trình đơn giản điều khiển sự kiện trên trang web.
4. **Chương 4: Công nghệ Web động** — PHP, JSP, Servlet, ... (MVC).
5. **Chương 5: Cài đặt và cấu hình Web Server** — Cài đặt, cấu hình Web Server để quản lý và vận hành Website.

## 1.2. Mạng Máy Tính & Phân Loại Mạng

- **Định nghĩa (Slide 3):** Mạng máy tính (*network*) bao gồm các máy tính được nối với nhau sao cho chúng có thể **dùng chung dữ liệu và các thiết bị** (dữ liệu, thông điệp, hình ảnh, máy fax, modem, máy in, tài nguyên phần cứng khác).
- **Phân loại mạng (Slide 5 + Vở lớp `IMG_1788708466371`):**
  1. **Theo phạm vi địa lý:**
     - **LAN** (*Local Area Network* — Mạng nội bộ): phạm vi hẹp (toà nhà, công sở), dùng cáp dẫn, không dùng thuê bao điện thoại.
     - **MAN** (đô thị), **WAN** (*Wide Area Network* — Mạng diện rộng: nối nhiều LAN qua đường dây điện thoại, viễn thông, vệ tinh), **GAN**, **Intranet**, **Internet**.
  2. **Theo kiến trúc hệ thống mạng:**
     - Giao thức mạng: TCP/IP, NetBios,...
     - Hình trạng mạng (Topology): hình sao (star), tuyến tính (bus), vòng thẻ bài (token ring),...
  3. **Theo cách thức chuyển mạch dữ liệu:**
     - Chuyển mạch kênh (chuyển mạch điện): gồm 3 bước *Thiết lập → Truyền → Giải phóng mạch*.
     - Chuyển mạch thông báo.
     - Chuyển mạch gói.
  4. **Theo hệ điều hành mạng:** Unix, Linux, Windows (Windows NT 4.0),...
  5. **Mô hình tổ chức:** Client / Server, Peer to Peer,...
- **Internet & Lịch sử (Slide 7–11):**
  - Internet là liên mạng toàn cầu lớn nhất bao trùm tất cả các mạng khác.
  - Mốc lịch sử theo slide: Tiền thân **ARPANET (1960)**; **1983** TCP/IP thành chuẩn; **1984** tách ARPANET (nghiên cứu) và MILNET (quân sự); **1989** WWW ra đời.
  - Phân cấp cung cấp dịch vụ: **INTERNET ← IAP** (*Internet Access Provider* — Nhà cung cấp khả năng truy cập Internet) **↔ ISP** (*Internet Service Provider* — Nhà cung cấp dịch vụ Internet, VD: VNPT/VDC, FPT, Viettel, Netnam...) **↔ Máy chủ ↔ Người dùng** (trực tiếp / từ xa / mạng công cộng).
  - 4 yếu tố kết nối Internet: Máy tính, Modem, Nhà cung cấp dịch vụ (ISP), Các phần mềm Internet.

## 1.3. Bộ Giao Thức TCP/IP, Mô Hình Mạng & Ánh Xạ Sang MVC (Kiến Thức Trọng Tâm Trên Bảng)

### Đối chiếu 3 Góc Nhìn Mô Hình Mạng (Vở & Bảng `IMG_1788708134126`, `...8168398`, `...8176409`)

| Mô hình OSI (7 tầng — Chuẩn quốc tế ISO) | Mô hình TCP/IP (4 tầng) | Bộ giao thức TCP/IP theo tầng | Góc nhìn Lập trình viên (3 tầng) |
|---|---|---|---|
| 7. Ứng dụng (*Application*)<br>6. Trình diễn (*Presentation*)<br>5. Phiên (*Session*) | Ứng dụng | HTTP, HTTPS, FTP, SMTP, POP3, IMAP, DNS, Telnet... | **Ứng dụng** → Tách thành **Mô hình 3 lớp / MVC**:<br>• **Giao diện** (*Presentation* / View) — máy trạm<br>• **Module xử lý** (*Application Logic* / Controller) — server / máy trạm / cả 2<br>• **Quản lý dữ liệu** (*Data Management* / Model) — server / nhiều nơi |
| 4. Giao vận (*Transport*) | Giao vận | **TCP** (có liên kết — thiết lập liên kết trước khi truyền), **UDP** (không kết nối) | Giao vận |
| 3. Mạng (*Network*) | Internet | **IP** (không liên kết — nối các mạng con thành liên mạng), **ICMP** | *(gộp)* |
| 2. Liên kết dữ liệu (*Data Link*)<br>1. Vật lý (*Physical*) | Tiếp cận mạng | **ARP** (`IP → Địa chỉ vật lý MAC`)<br>**RARP** (`Địa chỉ vật lý MAC → IP`) | Tiếp cận mạng |

## 1.4. Địa Chỉ IP (IPv4), 5 Lớp IP, Subnet Mask & Địa Chỉ Vật Lý MAC

*(Nguồn: Session 1 Slide 13 + Bảng phấn `1.jpg`, `2.jpg`, `IMG_1788708146881` + Vở `3.jpg`, `IMG_1788708168398`)*

- **Địa chỉ IP (IPv4):** Chuỗi **32 bit** chia làm **4 Byte (4 nhóm)** phân cách bởi dấu chấm `.`, mỗi nhóm có giá trị thập phân từ **`0..255`** (VD: `192.168.1.5`, `172.23.131.250`, `10.10.72.124`).
- **2 loại IP:** **IP tĩnh** và **IP động** (**DHCP** cung cấp địa chỉ IP động).
- **2 phần của địa chỉ IP:**
  - **`NetID`**: định danh mạng (do **Trung tâm NIC** — *Net Information Center* cấp).
  - **`HostID`**: định danh máy trạm trong mạng.
- **Địa chỉ vật lý (MAC):** dài **48 bit**, cấy cứng trên **Card NIC** (*Net Interface Card*), gồm **24 bit mã nhà sản xuất** + **24 bit mã thiết bị (mã máy)**.
  - **Lưu ý giảng viên nhấn mạnh:** **Card NIC (*Net Interface Card*) ≠ Trung tâm NIC (*Net Information Center*)**!

### Bảng 5 Lớp Địa Chỉ IP (Chuẩn Bảng Phấn Giảng Viên)

| Lớp | Cấu trúc Byte (`N`=Net, `H`=Host) | Bit nhận dạng đầu | Dải Byte đầu | Số lượng Mạng (Net) | Số lượng Máy trạm (Host) | Subnet Mask mặc định | Ghi chú |
|---|---|---|---|---|---|---|---|
| **A** | `1N - 3H` | `0` (7 bit Net, 24 bit Host) | `0 .. 127` | `2^7 = 128 Net` | `2^24 Host` | `255.0.0.0` | Mạng rất lớn |
| **B** | `2N - 2H` | `10` (14 bit Net, 16 bit Host) | `128 .. 191` | `2^14 = 16384 Net` | `2^16 = 65536 Host` | `255.255.0.0` | Mạng trung bình |
| **C** | `3N - 1H` | `110` (21 bit Net, 8 bit Host) | `192 .. 223` | `2^21 Net` | `2^8 = 256 Host` | `255.255.255.0` | Mạng nhỏ |
| **D** | — | — | `224 .. 239` | — | — | — | **MC (Multicast)** |
| **E** | — | — | `240 .. 255` | — | — | — | **F (Future — dự phòng)** |

- **Công thức tính NetID (Bảng `1.jpg`, `2.jpg`):**
  $$\text{NetID} = \text{Địa chỉ IP} \;\text{AND}\; \text{SUBNET}$$
  - *Ví dụ trên bảng:* IP `172.5.19.25` → Byte đầu `172` thuộc **Lớp B (`2N - 2H`)** → Subnet: `255.255.0.0` → `NetID = 172.5.0.0`.
- **3 loại địa chỉ trong một mạng (`2.jpg`, `3.jpg`):**
  1. **Địa chỉ mạng** (*Network address*)
  2. **Địa chỉ máy trạm** (*Host address*)
  3. **Địa chỉ quảng bá** (*Broadcast address*): địa chỉ cuối cùng của một mạng, giúp router cập nhật bảng định tuyến.
- **Điều kiện cùng mạng / khác mạng (`3.jpg`):**
  - Các máy **cùng mạng** có **cùng NetID**, **cùng Subnet Mask** và **khác HostID**.
  - Hai máy **khác mạng** khi **khác NetID** hoặc **khác Subnet Mask**.

## 1.5. Tên Miền (Domain Name), DNS & Các Dịch Vụ Internet

- **Tên miền (Domain Name — Slide 14–15):** Ánh xạ sang địa chỉ IP cho người dùng dễ nhớ (cốt lõi vẫn là IP). Khuôn dạng phân cách bởi dấu `.`: `xxx.xxx.xxx.xxx` (VD: `www.ud.edu.vn`: `vn` = tên nước, `edu` = loại cơ quan, `ud` = tên cơ quan, `www` = tên máy tính).
- **Dịch vụ DNS (Vở lớp `IMG_1788708466554`):** Gồm `FL Zone` (*Forward Lookup Zone*) và `RL Zone` (*Reverse Lookup Zone*), lập trình hoạt động trên giao thức **UDP (không kết nối)**.
- **Các dịch vụ Internet (Slide 17–27 + Vở lớp):**
  1. **E-mail:** Gửi thư dùng **SMTP** (*Simple Mail Transfer Protocol*); Nhận thư dùng **POP3**, **IMAP**. 3 mô hình: *Thông điệp trực tiếp* (LAN, không qua server), *Hộp thư lưu* (qua `Mail SERVER`), *Internet*. Thành phần: Mail Server, Mail Client, cách thức giao nhận. Địa chỉ: `tên_đăng_ký@tên_miền`.
  2. **WWW (World Wide Web):** Dịch vụ cung cấp thông tin toàn diện (văn bản, hình ảnh, âm thanh, video).
  3. **Chat:** Hội thoại trực tuyến giữa 2 hay nhiều người.
  4. **FTP (*File Transfer Protocol*):** Truyền tệp tin (tải về = *Download*, gửi lên = *Upload*; cổng mặc định `21`; minh họa bằng `WS_FTP LE`).
  5. **Telnet:** Đăng nhập máy chủ từ xa (`Telnet <tên host>|<địa chỉ IP>`, cổng mặc định `23`).
  6. **Khác:** **Gopher** (tra cứu theo thực đơn, cổng `70`), **WAIS** (tìm kiếm diện rộng), **Mailing list** (không quản trị / có quản trị / một chiều).

## 1.6. Kiến Trúc WWW (Hình XYZ), URL, HTTP & Mô Hình Xử Lý Client/Server

*(Nguồn: Session 1 Slide 28–40 + Bảng xanh `4.jpg`, `IMG_1788756126064`, `...6089`, `...6104`)*

```mermaid
flowchart LR
    Client["Web Client / Browser\n(IE, Chrome, Cốc Cốc, Opera, Firefox...)\n• Gửi request (URL)\n• Nhận phản hồi (Thuần HTML: HTML+CSS+JS)\n  và hiển thị khuôn dạng thích hợp"]
    Internet(("Internet"))
    Server["Web Server\n(IIS, Apache, Tomcat, JRun...)\n• Lắng nghe, đợi yêu cầu từ Client\n• Tìm tài nguyên, xử lý và gửi response"]

    Client -- "request (URL) qua HTTP/HTTPS (GET/POST)" --> Internet
    Internet -- "HTTP/HTTPS" --> Server
    Server -- "response (Thuần HTML)" --> Internet
    Internet -- "HTTP/HTTPS" --> Client
```

- **Địa chỉ URL (*Uniform Resource Locator* — Slide 29–31):**
  - Cấu trúc gồm **3 phần chính**:
    1. **Giao thức (tên dịch vụ):** `http://` (hoặc `https://`)
    2. **Tên máy chủ (và cổng):** `www.hssv.vnn.vn:80`
    3. **Đường dẫn tài nguyên:** `dethidapan/index.html`
  - **Khuôn dạng chuẩn & Cổng ngầm định:**
    - `HTTP`: `http://Host:Port/Path` → Port ngầm định **`80`**
    - `FTP`: `ftp://User:Password@Host:Port/Path` → User `Anonymous`, Password địa chỉ email, Port **`21`** *(slide in dấu `.` giữa User và Password, chuẩn đúng là `:`)*
    - `GOPHER`: `gopher://Host:Port/Path` → Port **`70`**
    - `MAILTO`: `mailto:Address@Host` → Không có cổng ngầm định
    - `TELNET`: `telnet://User:Password@Host:Port` → Port **`23`**

- **Giao thức HTTP — 4 Giai Đoạn Kết Nối (Slide 32 + Bảng `IMG_1788756126104`):**
  1. **Tạo kết nối:** Web Browser giao tiếp với Web Server nhờ địa chỉ Internet và số cổng (ngầm định `80`) trong URL.
  2. **Thực hiện yêu cầu (`GET` / `POST`):** Web Browser gửi thông tin yêu cầu phục vụ tới Web Server.
  3. **Phản hồi:** Web Server gửi kết quả đáp ứng (thuần HTML = HTML + CSS + JS) về Web Browser.
  4. **Chấm dứt (Kết thúc) kết nối:** Chấm dứt kết nối sau khi hoàn tất trao đổi.

- **Mô hình xử lý Client/Server — 3 Lớp & 4 Mô Hình Phân Bố (Slide 35–40):**
  - 3 thành phần vật lý: **Front-end Client** (Workstation), **Back-end Server** (Host), **Mạng máy tính (Network)**.
  - 3 lớp logic của chương trình (ánh xạ trực tiếp sang MVC trên Slide 35):
    1. **Presentation (Lớp trình bày)** ↔ **`View`**: Quản lý giao diện, xem thông tin/báo biểu, nhập liệu.
    2. **Application Logic (Lớp logic ứng dụng)** ↔ **`Controller`**: Trái tim ứng dụng, chứa các module chức năng.
    3. **Data Management (Lớp quản lý dữ liệu)** ↔ **`Model (DAO, BO, Bean)`**: Chứa dữ liệu và quy tắc toàn vẹn dữ liệu.
  - **4 Mô hình phân bố giữa HOST (Server) và WORKSTATION (Client):**

| STT | Tên mô hình | Nằm trên HOST (Server) | Nằm trên WORKSTATION (Client) | Đặc điểm |
|---|---|---|---|---|
| 1 | **Trình bày từ xa** | Data Management + Application Logic | Presentation | Server truy cập dữ liệu & tính toán; Client chỉ hiển thị |
| 2 | **Xử lý phân tán** | Data Management + Application Logic | Application Logic + Presentation | Chia sẻ năng lực tính toán giữa Server và Client |
| 3 | **Quản lý dữ liệu từ xa** | Data Management | Application Logic + Presentation | Server chỉ quản lý dữ liệu; Client xử lý & hiển thị |
| 4 | **Quản lý dữ liệu phân tán** | Data Management | Data Management + Application Logic + Presentation | Tính toán tập trung ở Client; dữ liệu phân tán cả 2 phía |

> **Áp dụng cho dự án `Website_Fastfood_Online` (Chuẩn trả lời vấn đáp):**
> Dự án **`Website_Fastfood_Online`** sử dụng **Mô hình 2 — Xử lý phân tán (*Distributed Processing*)**:
> - **HOST (Tomcat 9 + MySQL Server):** đảm nhận **Data Management** (MySQL `fastfood_online` + `model.dao`) **+** phần lớn **Application Logic** (`controller/*Servlet`, `model.bo`, `AuthHelper`, kiểm tra đăng nhập/phân quyền `HttpSession`, validate dữ liệu phía server, tính tổng tiền đơn hàng, CRUD).
> - **WORKSTATION (Web Browser):** đảm nhận **Presentation** (hiển thị HTML/CSS được JSP sinh ra) **+** một phần **Application Logic** ở phía Client (JavaScript DOM Level 0 `validate.js` kiểm tra rỗng/số dương, `confirm()` xác nhận xóa, chọn tất cả checkbox trước khi gửi request).
> - *Phân biệt khi bị hỏi vặn:* **Không phải Mô hình 1 (*Trình bày từ xa*)** vì máy trạm có chạy JS xử lý logic kiểm tra đầu vào chứ không chỉ hiển thị HTML thuần; **không phải Mô hình 3 hoặc 4** vì trình duyệt không gánh toàn bộ nghiệp vụ và không lưu bản sao CSDL (`Data Management` nằm 100% tại MySQL Server).

---

# PHẦN 2: CHƯƠNG 2 — NGÔN NGỮ HTML

*(Nguồn: `CongNgheWeb_Session2.pdf` — 29 trang)*

## 2.1. Khái Niệm Cốt Lõi
- **HTML** (*HyperText Markup Language* — Ngôn ngữ đánh dấu siêu văn bản): gồm các thẻ (Tag) quy ước cấu trúc trang web, hiển thị bởi trình duyệt (Web Browser). Hình thành từ **SGML** (*Standard Generalized Markup Language*, IBM, thập niên 1960).
- **Tag chứa** (*Container tag*): có cặp thẻ mở và thẻ đóng (VD: `<B>...</B>`).
- **Tag rỗng** (*Empty tag*): chỉ có 1 thẻ đơn, có hiệu lực tại vị trí xuất hiện (VD: `<BR>`).
- **Thuộc tính (Tham số) của Tag:** bổ sung/thay đổi cách hiển thị. VD: `<IMG SRC="bground.gif" WIDTH="100" HEIGHT="150">`.

## 2.2. Cấu Trúc Cơ Bản & Các Thẻ Phần `<HEAD>`

```html
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<HTML>
    <HEAD>
        <TITLE>Ví dụ cho tiêu đề tạo web</TITLE>
        <BASE HREF="http://www.pc3.com/Scripts/">
        <META HTTP-EQUIV="Refresh" Content="10">
        <SCRIPT LANGUAGE="JavaScript">
            function Vidu(){
                //các lệnh của hàm nằm ở đây.
            }
        </SCRIPT>
    </HEAD>
    <BODY>
        <!-- các tag khác nằm ở đây -->
    </BODY>
</HTML>
```
- `<!DOCTYPE>`: khai báo phiên bản HTML (dòng đầu tiên).
- `<TITLE>`: tiêu đề trang web trên thanh trình duyệt.
- `<BASE HREF="...">`: địa chỉ gốc cho các đường dẫn liên kết tương đối.
- `<META>`: siêu thông tin (`HTTP-EQUIV` gắn vào HTTP header phản hồi, `Content` là giá trị, `Name` định danh).
- `<SCRIPT LANGUAGE="JavaScript">`: chứa mã JavaScript.

## 2.3. Các Thẻ Phần `<BODY>`

1. **Thẻ `<BODY>`:** Thuộc tính trên slide gồm `Bgcolor="#RRGGBB"` *(slide gõ `#RRBBGG`)*, `BACKGROUND="Image"`, `COLOR="#RRGGBB"` *(chuẩn HTML cũ là `TEXT`, hiện đại dùng CSS `color`)*, `Topmargin="n"`, `Leftmargin="n"` (px).
2. **Thẻ Heading:** `<H1>` đến `<H6>` (độ ưu tiên & cỡ chữ giảm dần từ 1 → 6).
3. **Thẻ Bảng `<TABLE>`:**
   - Thẻ con: `<CAPTION>` (tiêu đề bảng), `<TR>` (hàng), `<TH>` (ô tiêu đề đậm), `<TD>` (ô dữ liệu).
   - Thuộc tính thường dùng của thầy: `BORDER="1"`, `WIDTH="100%"`, `HEIGHT`, `colspan`, `align="right"`.
   ```html
   <TABLE BORDER=1>
       <CAPTION>Ví dụ về cách tạo bảng</CAPTION>
       <TR>
           <TH>STT</TH>
           <TH>Nội dung</TH>
       </TR>
       <TR>
           <TD>1</TD>
           <TD>Nội dung ô thứ 2 hàng 2</TD>
       </TR>
   </TABLE>
   ```
4. **Thẻ Biểu Mẫu `<FORM>` (Cực kỳ quan trọng trong mọi bài PHP/JSP):**
   - Thuộc tính `<FORM>`:
     - `NAME="form_name"`: tên Form (dùng để JS truy xuất `document.form_name...`).
     - `ACTION="URL_execute"`: chỉ định file trên Server xử lý dữ liệu form gửi lên.
     - `METHOD="POST"` (gửi dữ liệu kín trong thân request) hoặc `METHOD="GET"` (lấy dữ liệu / truyền trên URL).
   - Toàn bộ 9 kiểu điều khiển trong Form (Slide 20–22):

| Điều khiển | Cú pháp HTML trong Slide | Chức năng |
|---|---|---|
| Text Box | `<INPUT TYPE="Text" NAME="..." VALUE="...">` | Nhập dữ liệu trên 1 dòng |
| Password Box | `<INPUT TYPE="Password" NAME="...">` | Nhập mật khẩu (hiển thị dấu `*`/`•`) |
| Hidden Box | `<INPUT TYPE="Hidden" NAME="..." VALUE="...">` | Truyền giá trị ẩn bổ sung cho xử lý |
| Check Box | `<INPUT TYPE="Checkbox" NAME="..." VALUE="...">` | Chọn **nhiều** giá trị cùng lúc |
| Radio Button | `<INPUT TYPE="Radio" NAME="..." VALUE="...">` | Chọn **1 trong nhiều** giá trị (cùng `NAME`) |
| Text Area | `<TEXTAREA NAME="...">...</TEXTAREA>` | Nhập văn bản trên nhiều dòng |
| File | `<INPUT TYPE="File" NAME="...">` | Mở hộp thoại chọn tập tin từ máy |
| Select Box | `<SELECT Name="select_name"><OPTION VALUE="nvalue">Đề mục</OPTION></SELECT>` | Danh sách thả xuống chọn mục |
| Button | `<INPUT TYPE="Submit/Reset/Button" VALUE="...">` | `Submit` gửi lên Server; `Reset` khôi phục mặc định; `Button` nút thường gọi JS |

5. **Thẻ Chia Khung `<FRAMESET>` / `<FRAME>` (Slide 24–27):**
   - Chia cửa sổ trình duyệt thành nhiều vùng (hàng `ROWS`, cột `COLS`) tải nhiều file HTML đồng thời; thuộc tính `NAME` của Frame dùng làm đích (`target`) cho thẻ `<A>` hoặc `<FORM>`.
   ```html
   <html>
   <head>
       <title>Ví dụ tạo frames</title>
   </head>
   <frameset border="false" frameborder="0" rows="80,*">
       <frame name="frame1" src="frame1.html" scrolling="no" noresize>
       <frame name="frame2" src="frame2.html" scrolling="auto" noresize>
   </frameset>
   <noframes>
       <body></body>
   </noframes>
   </html>
   ```
   *(Lưu ý kỹ thuật: Slide cũ ghi đuôi `.htm`, nhưng quy chuẩn dự án luôn dùng **đuôi file `.html`, tuyệt đối không dùng `.htm`**. Ngoài ra `<frameset>` đã lỗi thời trong HTML5; với `Website_Fastfood_Online` ta dùng bố cục `<div>` + CSS thuần và `<jsp:include>` — xem Phần 0.1 & Phần 10.)*
6. **Thẻ Siêu Liên Kết:** `<A HREF="...">...</A>` (tạo liên kết sang trang khác hoặc truyền tham số GET như `?IDPB=PB01`, `?stid=1`).

---

# PHẦN 3: CHƯƠNG 3 — NGÔN NGỮ JAVASCRIPT & DOM LEVEL 0

*(Nguồn: `CongNgheWeb_Session3.pdf` — 40 trang + Bảng xanh `IMG_1788756126115`)*

## 3.1. Cú Pháp Cơ Bản JavaScript (Slide 1–5)
- Nhúng vào HTML: `<Script Language="JavaScript"> ... </Script>` *(HTML5 hiện đại chỉ cần `<script> ... </script>`)*.
- Kiểu dữ liệu: Số nguyên (*Integer* — thập phân, `0x` hex, bát phân, nhị phân), Số thực (`3.1415`, `2e-12`), `Boolean` (`true`/`false`), Chuỗi `String` (`"..."` hoặc `'...'`, có ký tự `\n`).
- Biến: khai báo bằng từ khóa **`var`** (VD: `var x = 12;`), phân biệt chữ hoa/thường.
- Phép toán: Số học, So sánh, Thao tác bit, Logic.
- Cấu trúc điều khiển: `if ... else`, `for`, `while`, ...

## 3.2. Xử Lý Sự Kiện & Cây Phân Cấp Đối Tượng DOM Level 0

- **Quy tắc điều khiển sự kiện:** `on` + `TênSựKiện` (gắn trực tiếp dạng inline trên thẻ HTML theo style của giảng viên).
- **Bảng 9 Sự Kiện Chuẩn Bài Giảng (Slide 8):**

| Sự kiện | Điều khiển | Khi nào xảy ra | Áp dụng cho |
|---|---|---|---|
| `blur` | `onBlur` | Di chuyển focus rời khỏi phần tử | Textbox, Textarea, Select |
| `click` | `onClick` | Nhấn chuột vào phần tử / liên kết | Button, Radio, Checkbox, Submit, Reset, Link |
| `change` | `onChange` | Thay đổi giá trị của phần tử | Textbox, Textarea, Select |
| `focus` | `onFocus` | Di chuyển focus vào phần tử | Textbox, Textarea, Select |
| `select` | `onSelect` | Bôi đen chọn dữ liệu bên trong | Textbox, Textarea |
| `load` | `onLoad` | Nạp trang web vào trình duyệt | Document (`<BODY>`) |
| `unload` | `onUnload` | Thoát khỏi trang web | Document (`<BODY>`) |
| `mouseover` | `onMouseOver` | Di chuột lên liên kết | Link |
| `submit` | `onSubmit` | Thực thi gửi form | Form *(slide ghi Submit button)* |

- **Sơ đồ Cây Phân Cấp Đối Tượng (Slide 12 + Bảng `IMG_1788756126115`):**
  ```text
  window
   └── document
        ├── form ──► elements (text, textarea, password, select, button, submit, reset, checkbox, radio)
        └── links
  ```
- **Cách tham chiếu chuẩn style giảng viên (Slide 13):**
  Gọi từ đối tượng cha đến con theo thuộc tính `name` (thầy hay đặt tên ngắn `f1`, `t1`, `b1`, `form1`, `txtbox`):
  ```javascript
  document.form1.txtbox.value = "Hello";
  ```

## 3.3. Chi Tiết 8 Nhóm Đối Tượng DOM (Slide 14–30)

> ⚠️ **Lưu ý cực kỳ quan trọng về chữ hoa/thường trong Slide Session 3:** JavaScript **phân biệt chữ hoa/thường**. Bảng dưới ghi đúng tên **chạy được trong JS** (và ghi chú tên bị viết hoa trên slide trong ngoặc đơn).

| Đối tượng | Phương thức | Thuộc tính | Sự kiện |
|---|---|---|---|
| **`window`** | `alert("msg")`, `confirm("msg")` *(trả `true`/`false`)*, `prompt("msg", defaultVal)` *(slide viết nhầm tham số 2 là biến nhận kết quả; đúng phải viết `var v = prompt("msg", "")`)*, `close()`, `open("URL", "name")` | `status` *(lỗi thời trên trình duyệt mới)* | `onLoad`, `onUnload` |
| **`document`** | `write(expr1, expr2, ...)`, `writeln(expr)` | `bgColor` *(slide: `bgcolor`)*, `fgColor` *(slide: `fgcolor`)*, `linkColor`, `vlinkColor`, `alinkColor` *(slide gõ dư `==`)* | — |
| **`form`** | `submit()` *(thêm `reset()`)* | `action`, `method`, `name`, `target` *(slide viết hoa chữ đầu)* | `onSubmit` |
| **`links`** | — | `target` *(slide: `Target`)* | `onClick`, `onMouseOver` |
| **`text`, `textarea`, `password`** | `blur()`, `focus()`, `select()` *(slide viết hoa chữ đầu)* | `defaultValue`, `name`, `value` | `onBlur`, `onChange`, `onFocus`, `onSelect` |
| **`select`** | — | `length`, `name`, `selectedIndex` *(0-based; slide: `SelectedIndex`)* | `onBlur`, `onChange`, `onFocus` |
| **`button`, `submit`, `reset`** | — | `name`, `value` | `onClick` |
| **`checkbox`, `radio`** | — | `checked` *(true/false; slide: `Checked`)*, `defaultChecked`, `name`, `value` | `onClick` |

## 3.4. Các Ví Dụ Mẫu & Bài Tập Kinh Điển Theo Style Giảng Viên

### Ví dụ 1: Bấm nút hiển thị hộp thoại (Slide 9–10 — Nguyên văn)
```html
<Script language="JavaScript">
    function thongbao()
    {
        alert("Hello...");
    }
</Script>
<BODY>
    <Form name="form1">
        <input type="button" value="Click here" onClick="thongbao()">
    </Form>
</BODY>
```

### Ví dụ 2: Đổi màu nền khi nhập tên màu (`f1`, `t1`, `b1`) (Slide 19–20 + Bảng `IMG_1788756126115`)
```html
<html>
<head>
    <script language="JavaScript">
        function doiMau() {
            var mau = document.f1.t1.value;
            document.bgColor = mau;
        }
    </script>
</head>
<body>
    <form name="f1">
        <input type="text" name="t1" value="">
        <input type="button" name="b1" value="OK" onClick="doiMau()">
    </form>
</body>
</html>
```

### Ví dụ 3: Tự đặt focus khi tải trang & tự chuyển chữ HOA khi rời ô nhập (Slide 24–25)
```html
<html>
<head>
    <script language="JavaScript">
        function chuyenHoa() {
            document.f1.t1.value = document.f1.t1.value.toUpperCase();
        }
    </script>
</head>
<body onLoad="document.f1.t1.focus()">
    <form name="f1">
        <input type="text" name="t1" onBlur="chuyenHoa()">
    </form>
</body>
</html>
```

### Ví dụ 4: Nhập chỉ số chọn phần tử trong `<select>` (Slide 27–28)
```html
<html>
<head>
    <script language="JavaScript">
        function chonMuc() {
            var idx = parseInt(document.f1.t1.value);
            if (idx >= 0 && idx < document.f1.s1.length) {
                document.f1.s1.selectedIndex = idx;
            }
        }
    </script>
</head>
<body onLoad="document.f1.t1.focus()">
    <form name="f1">
        <select name="s1">
            <option value="0">Muc 0</option>
            <option value="1">Muc 1</option>
            <option value="2">Muc 2</option>
            <option value="3">Muc 3</option>
        </select>
        <input type="text" name="t1">
        <input type="button" name="b1" value="Chon" onClick="chonMuc()">
    </form>
</body>
</html>
```

### Ví dụ 5: Sự kiện `onMouseOver` trên Liên kết (Slide 22 — Nguyên văn)
```html
<a href="" onMouseOver="window.status='Click here'">onMouseOver Sample</a>
```
*(Lưu ý: `window.status` bị trình duyệt hiện đại chặn thay đổi thanh trạng thái; dùng để biết đúng cú pháp sự kiện `onMouseOver` trên slide.)*

### Ví dụ 6: Kiểm tra dữ liệu Form & Xác nhận Xóa (🧩 Mẫu hoàn thiện 100% DOM Level 0 chuẩn Session 3)
*(Áp dụng trực tiếp cho mọi form Đăng nhập, Đặt hàng, Thêm/Sửa món ăn, Xóa bản ghi trong `Website_Fastfood_Online` — không cần jQuery hay thư viện ngoài!)*
```html
<html>
<head>
    <meta charset="UTF-8">
    <script language="JavaScript">
        function kiemTraForm() {
            var ten = document.form1.txtTenMon.value;
            var gia = document.form1.txtGia.value;
            if (ten == "") {
                alert("Vui long nhap ten mon an!");
                document.form1.txtTenMon.focus();
                return false; // Chan khong cho submit form
            }
            if (gia == "" || isNaN(gia) || parseFloat(gia) <= 0) {
                alert("Gia ban phai la so duong!");
                document.form1.txtGia.focus();
                document.form1.txtGia.select();
                return false;
            }
            return true; // Hop le -> gui form len Server
        }
        function xacNhanXoa() {
            return confirm("Ban co chac chan muon xoa muc nay khong?");
        }
    </script>
</head>
<body onLoad="document.form1.txtTenMon.focus()">
    <form name="form1" action="xulichen.php" method="post" onSubmit="return kiemTraForm()">
        Ten mon: <input type="text" name="txtTenMon"><br>
        Gia ban: <input type="text" name="txtGia"><br>
        <input type="submit" value="OK">
        <input type="reset" value="Reset">
    </form>
    <a href="xulixoa.php?id=1" onClick="return xacNhanXoa()">Xoa</a>
</body>
</html>
```

## 3.5. Đối Tượng Tự Định Nghĩa & 6 Đối Tượng Có Sẵn (Slide 31–39)

- **Cách 1 — Dùng `new Object()` (Slide 33 — Nguyên văn):**
  ```javascript
  var Book = new Object();
  Book.title = "Java";
  Book.author = "Sun";
  Book.content = "OOP";
  document.write("Book title is : " + Book.title + "<br>");
  ```
- **Cách 2 — Hàm Constructor với `this` và gán phương thức (Slide 34, 36 — Nguyên văn):**
  ```javascript
  function AddPrice(amount){
      this.price = amount;
  }
  function Book(title, author, content){
      this.title = title;
      this.author = author;
      this.content = content;
      this.AddPrice = AddPrice;
  }
  var MyBook = new Book("Java", "Sun", "OOP");
  MyBook.AddPrice(500);
  document.write("Book title is : " + MyBook.title + "<br>");
  document.write("Book price is : " + MyBook.price + "<br>");
  ```
- **Từ khóa `with(object)` (Slide 37–38):** Cho phép dùng thuộc tính/phương thức trong khối mà không cần gõ tên đối tượng (VD: `with(this){ price = amount; }` với điều kiện đã khởi tạo `this.price = 0;`). *(Ghi chú kỹ thuật: `with` đã bị deprecated và cấm trong strict mode — nên dùng `this.price` trực tiếp).*
- **6 Đối tượng có sẵn (Slide 39):** `Number`, `Boolean`, `String`, `Array`, `Date`, `Math`.

---

# PHẦN 4: CHƯƠNG 4A — PHP, MYSQL, SQL & BÀI THỰC HÀNH SỐ 3 (`QuanLyNSPB`)

*(Nguồn: `CongNgheWeb_Session4.pdf` [156 trang; lưu ý mục AJAX chỉ có trong PDF, không học trên lớp] + Ảnh lớp các buổi 19/10/2026 & 02/11/2026: `IMG_20261130_211401.jpg`, Batch 2, Batch 3, Batch 4)*

## 4.1. Ngôn Ngữ Lập Trình PHP Cơ Bản (Session 4, Trang 1–50)

### 4.1.1. Tổng quan & Cách nhúng PHP
- **PHP** (*Personal Home Page*): ngôn ngữ kịch bản phía Server (*Server Script*), mã nguồn mở (*Open Source*), đuôi `*.php`, cú pháp gần giống C, chạy trên Web Server **Apache** (XAMPP) theo mô hình Request / Response.
- **So sánh HTML tĩnh vs PHP động:**
  - HTML tĩnh: `Web Browser → URL (.html) → Web Server → trả file tĩnh Home.html` *(luôn dùng đuôi `.html`, không dùng `.htm`)*.
  - PHP động: `Web Browser → Request (.php) → Web Server → thực thi PHP ↔ Database → trả kết quả thuần HTML về Browser`.
- **4 cách nhúng PHP (tr. 7):** `<?php ... ?>` *(chuẩn dùng xuyên suốt)*, `<? ... ?>`, `<script language="php">...</script>` *(đã bỏ từ PHP 7)*, `<% ... %>` *(đã bỏ từ PHP 7)*.
- **Lệnh cơ bản (tr. 8–11):**
  - Xuất dữ liệu: `echo "Hello, world!";`, `echo 5+2, "Hello world!";`.
  - **Quy chuẩn viết lệnh `echo` đẹp, sạch trong PHP (linh động 2 cách):**
    - **Cách 1 — Nối chuỗi bằng dấu chấm `.`:** phù hợp khi cần ghép kết quả hàm hoặc biểu thức (`echo "<p>" . $stt . ". " . htmlspecialchars($st->name) . "</p>";`).
    - **Cách 2 — Bọc biến / thuộc tính đối tượng trong cặp ngoặc nhọn `{ ... }` bên trong chuỗi nháy kép:** giúp chuỗi HTML gọn, dễ đọc hơn hẳn khi xuất nhiều thuộc tính liên tiếp:
      ```php
      echo "<p>{$i}. <a href='?stid={$studentList[$i]->id}'>{$studentList[$i]->name}</a></p>";
      ```
  - Kết thúc câu lệnh bằng dấu chấm phẩy `;`.
  - Chú thích: 1 dòng `//` hoặc `#`; nhiều dòng `/* ... */`.

### 4.1.2. Kiểu dữ liệu, Biến, Hằng, Toán tử & Điều khiển (tr. 12–50)
- **8 kiểu dữ liệu:**
  - 4 vô hướng: `boolean` (`TRUE`/`FALSE`), `integer` (32-bit), `float`/`double` (64-bit, hỗ trợ `1.2e3`, `7E-10`), `string` (nháy đơn `'...'` giữ nguyên chữ; nháy kép `"..."` nội suy biến `"$a $b $c"`; escape `\'`, `\"`, `\\`).
  - 2 tổ hợp: `array` (mảng chỉ số `Array(1,2,3)` và mảng kết hợp `Array("khoá 1" => "giá trị 1", ...)`), `object`.
  - 2 đặc biệt: `resource`, `NULL` (hàm `unset($a);` xóa biến về `NULL`).
- **Biến:** Bắt đầu bằng `$`, phân biệt hoa/thường (`$Abc` ≠ `$abc`). Theo quy tắc slide (tr. 22–23): chỉ gồm `a..z`, `A..Z`, `0..9`, `_`, **không bắt đầu bằng chữ số hay `_`**, không chứa dấu tiếng Việt (`$nguyễn` sai). Tầm vực biến trải dài sang file được `include`.
- **Hằng số (tr. 85):** Viết chữ HOA, `define("TENHANG", giá_trị);` (VD: `define("PI", 3.14);`).
- **Toán tử (tr. 25–30):**
  - Số học: `+`, `-`, `*`, `/`, `%`, `++`, `--`.
  - Gán kết hợp: `+=`, `-=`, `*=`, `/=`, `%=`, `.=`.
  - Nối chuỗi: dấu chấm **`.`** (VD: `$a = $a . "tat ca";`).
  - So sánh: `==`, `===` (bằng và cùng kiểu), `!=`, `<>`, `<`, `<=`, `>`, `>=`.
  - Logic: `!`, `&&`, `||`, `and`, `or`.
  - Toán tử 3 ngôi: `?:`.
  - Toán tử ẩn lỗi (Error): **`@`** đặt trước biểu thức (`$c = @($a / $b);`).
- **Hàm kiểm tra kiểu (tr. 31):** `is_array()`, `is_double()`, `is_float()`, `is_integer()`, `is_string()`, `is_object()`.
- **Cấu trúc điều khiển (tr. 32–50):**
  - `if (...) ... else if (...) / elseif (...) ... else ...`
  - `switch ($bt) { case h1: ... break; ... default: ... } //end switch`
  - `while (...) { ... } //end while`, `do { ... } while (...);`
  - `for ($i = 0; $i < 10; $i++) { ... } //end for`
  - `foreach ($array as $value)` và `foreach ($array as $key => $value) //end foreach`
  - `break;` và `continue;`

### 4.1.3. Hàm, Hàm Thông Dụng, Chuyển Trang, Tái Sử Dụng Mã & Xử Lý Chuỗi (tr. 70–101)
- **Hàm người dùng:**
  ```php
  function binh_phuong($a = 1) {
      $ketqua = $a * $a;
      return $ketqua;
  } //end binh_phuong
  ```
  - Bên trong hàm dùng biến cục bộ; muốn truy cập biến toàn cục dùng `global $a;` hoặc `$GLOBALS['a']`.
- **Hàm thông dụng & Biến siêu toàn cục:**
  - `phpinfo()` (`INFO_GENERAL`, `INFO_ALL`, ...).
  - `$_SERVER["HTTP_REFERER"]`, `$_SERVER["HTTP_USER_AGENT"]`, `$_SERVER["REMOTE_ADDR"]`.
  - **Chuyển trang `header("Location: ...")` (tr. 82):**
    ```php
    header("Location: capnhat.php");
    ```
    > **QUY TẮC VÀNG CỦA SLIDE:** Trước khi gọi `header("Location: ...")` **tuyệt đối không được xuất bất kỳ dữ liệu nào ra trình duyệt** (kể cả thẻ HTML hay khoảng trắng trước `<?php`).
  - **Truy cập dữ liệu từ Form / URL:**
    - Slide cũ (tr. 83–84) nhắc `$txtUser`, `$HTTP_POST_VARS["txtUser"]`, `$HTTP_GET_VARS["txtUser"]` *(đã bị loại bỏ từ PHP 5.4+)*.
    - **Chuẩn thầy dùng thực tế trên lớp:** **`$_REQUEST['...']`** (đọc cả GET lẫn POST — thầy nhấn mạnh viết to trên bảng `$_REQUEST`!) và **`$_GET['...']`** / **`$_POST['...']`**.
- **Tái sử dụng mã — `include` vs `require` (tr. 86–93):**
  - `require("file.php")` / `require_once("file.php")`: Nếu file không tồn tại → **Fatal Error, dừng chương trình ngay lập tức**.
  - `include("file.php")` / `include_once("file.php")`: Nếu file không tồn tại → **Warning, chương trình vẫn tiếp tục chạy**.
  - Đuôi `_once` (`require_once`, `include_once`): chỉ nạp **đúng 1 lần duy nhất**, tránh xung đột khai báo lại lớp/hàm (thầy dùng `include_once` xuyên suốt trong PHP MVC!).
- **Các hàm xử lý chuỗi (tr. 94–101 — đối chiếu Slide vs PHP chạy thật):**

| Nhóm | Ghi trên Slide | Tên hàm chuẩn chạy trong PHP | Công dụng |
|---|---|---|---|
| Rỗng / Khoảng trắng | `isempty($str)`, `ltrim($str)`, `chop($str)` | `empty($str)`, `ltrim($str)`, `chop($str)` (`rtrim`) | Kiểm tra rỗng / cắt trắng trái / cắt trắng phải |
| Kiểu chữ | `strupper`, `strlower`, `ucfirst`, `ucword` | `strtoupper`, `strtolower`, `ucfirst`, `ucwords` | In HOA, thường, hoa chữ đầu, hoa đầu mỗi từ |
| Escape CSDL | `AddSlashes($str)`, `StripSlashes($str)` | `addslashes($str)`, `stripslashes($str)` | Thêm/bỏ `\` trước `'`, `"`, `\` |
| Tách / Cắt | `expode` (cú pháp) / `explode` (VD), `substr($str, $i, $l)` | `explode($delim, $str)`, `substr($str, $start, $len)` | Tách chuỗi thành mảng / lấy chuỗi con |
| So sánh & Độ dài | `strcmp`, `strcasecmp`, `strnatcmp`, `strlen` | Giữ nguyên | So sánh (`=0`, `>0`, `<0`) / đo chiều dài |
| Tìm & Thay thế | `strstr`, `strpos` *(slide ghi trả `-1`, thực tế trả `false`)*, `str_replace`, `substr_replace` | Giữ nguyên | Tìm chuỗi con, vị trí, thay thế toàn bộ / theo vị trí |

---

## 4.2. Ngôn Ngữ Truy Vấn Dữ Liệu SQL (Session 4, Trang 138–155)

- **SQL** (*Structured Query Language*) do IBM đưa ra năm 1970.
- **4 câu lệnh DML cơ bản (minh họa bảng `NHANSU(Maso, Hoten, Ngaysinh, Nghenghiep)`):**
  1. **Lấy dữ liệu (`SELECT`):**
     ```sql
     SELECT [* | col1, col2] FROM tablename
     [WHERE expression]
     [GROUP BY fields1]
     [HAVING expression1]
     [ORDER BY colname [ASC | DESC]]
     ```
  2. **Chèn mới (`INSERT INTO`):**
     ```sql
     INSERT INTO Nhansu(Hoten, Ngaysinh, Nghenghiep)
     VALUES('Nguyễn Văn An', '10/7/1995', 'Học sinh')
     ```
  3. **Cập nhật (`UPDATE`):**
     ```sql
     UPDATE Nhansu SET Nghenghiep='CNVC' WHERE Ngaysinh='07/08/1970'
     ```
  4. **Xóa (`DELETE`):**
     ```sql
     DELETE FROM nhansu WHERE Nghenghiep='Học sinh'
     ```
     > *(Ghi chú kỹ thuật: Slide tr. 69 và 149–150 viết `DELETE * FROM ...` theo cú pháp MS Access; trên **MySQL thực tế bắt buộc viết `DELETE FROM ...` KHÔNG có dấu `*`**, giống hệt code chạy thật của thầy trong `xulixoatatca1.php`: `DELETE FROM PhongBan WHERE IDPB='$myID'`!)*
- **Toán tử trong `WHERE`:** `=`, `<>` (hoặc `!=`), `>`, `<`, `>=`, `<=`, `BETWEEN`, `LIKE`.
- **Quy tắc dấu nháy:** Chuỗi văn bản đặt trong dấu nháy đơn `'...'`; **số KHÔNG đặt trong dấu nháy** (`WHERE Year > 1965`).
- **`LIKE` với `%`:** `'O%'` (bắt đầu bằng `O`), `'%a'` (kết thúc bằng `a`), `'%la%'` (chứa chuỗi `la`).

---

## 4.3. Kết Nối & Truy Xuất CSDL MySQL Bằng PHP (5 Bước Chuẩn Lớp Học)

*(Nguồn: Bảng đen ngày 19/10/2026 `IMG_1793594319435` + Session 4 tr. 51–69)*

### Quy trình 5 bước truy xuất CSDL bằng PHP (Bảng phấn thầy):
1. **Tạo kết nối & cung cấp thông tin để kết nối** (`host="localhost"`, `user="root"`, `pass=""`)
2. **Lựa chọn cơ sở dữ liệu** (`DULIEU`)
3. **Thực hiện truy vấn** (`SELECT` / `INSERT` / `UPDATE` / `DELETE`)
4. **Xử lý dữ liệu** (đếm dòng, duyệt từng dòng kết quả)
5. **Giải phóng kết quả & Đóng kết nối**

### Bảng chuyển đổi 1–1 từ `mysql_*` (máy XAMPP cũ của thầy) sang `mysqli_*` (PHP 7/8 BẮT BUỘC)

> ⚠️ **Lưu ý sống còn:** Máy thầy dùng XAMPP PHP 5 nên chạy `mysql_*`, nhưng chính thầy đã comment sẵn dòng `mysqli_*` ngay bên dưới trong mọi file code (`connect.php`, `capnhat.php`, `xoatatca.php`) và dùng thuần `mysqli_*` trong toàn bộ `MVC_EXAMPLE`! Khi lập trình trên PHP 7/8, **BẮT BUỘC dùng đồng bộ `mysqli_*`** và **CHÚ Ý ĐẢO THỨ TỰ THAM SỐ `$link` LÊN ĐẦU**.

| Bước | Cú pháp cũ trên máy thầy (`mysql_*`) | Cú pháp chuẩn PHP 7/8 (`mysqli_*`) — DÙNG CHO DỰ ÁN |
|---|---|---|
| 1. Kết nối | `$link = mysql_connect("localhost","root","") or die("Khong the ket noi...");` | `$link = mysqli_connect("localhost","root","") or die("Khong the ket noi den CSDL MySQL");` |
| 2. Chọn DB | `mysql_select_db("DULIEU", $link);` | `mysqli_select_db($link, "DULIEU");` *(đảo `$link` lên trước!)* |
| 3. Truy vấn | `$rs = mysql_query($sql, $link);` | `$rs = mysqli_query($link, $sql);` *(đảo `$link` lên trước!)* |
| 4a. Đếm dòng | `mysql_num_rows($rs)` / `mysql_affected_rows($link)` | `mysqli_num_rows($rs)` / `mysqli_affected_rows($link)` |
| 4b. Đọc dòng | `mysql_fetch_array($rs, MYSQL_BOTH)` / `mysql_fetch_assoc($rs)` / `mysql_fetch_row($rs)` | `mysqli_fetch_array($rs, MYSQLI_BOTH)` / `mysqli_fetch_assoc($rs)` / `mysqli_fetch_row($rs)` |
| 4c. Báo lỗi | `mysql_error($link)` | `mysqli_error($link)` |
| 5. Đóng | `mysql_free_result($rs);` và `mysql_close($link);` | `mysqli_free_result($rs);` và `mysqli_close($link);` |

### Code mẫu mở đầu: `connect.php` (Nguyên văn 32 dòng từ lớp ngày 19/10/2026)
```php
<?php
//Khai báo ket noi
$link = mysqli_connect("localhost","root","") or die ("Khong the ket noi den CSDL MySQL");
//Lua chon co so du lieu
mysqli_select_db($link,"DULIEU");
$sql="select * from Table1";
$rs=mysqli_query($link,$sql);
echo '<table border="1" width="100%">';
echo '<caption>Du lieu truy xuat tu bang Nhan su</caption>';
//in Tieu de cua bang
echo '<TR><TH>Ma So</TH><TH>Ho ten</TH><TH>Ngay sinh</TH><TH>Nghe nghiep</TH></TR>';
while($row=mysqli_fetch_array($rs)){
    echo '<TR><TD>'.$row['maso'].'</TD><TD>'.$row['hoten'].'</TD><TD>'.$row['ngaysinh'].'</TD><TD>'.$row['nghenghiep'].'</TD></TR>';
}
echo '</TABLE>';
//Giai phong tap cac ban ghi trong $rs
mysqli_free_result($rs);
mysqli_close($link);
?>
```
*(Bản nguyên văn trên máy thầy dùng `mysql_*` và comment các dòng `mysqli_*` song song; đoạn trên đã đồng bộ `mysqli_*` để chạy được ngay trên XAMPP hiện đại.)*

### Mẫu 4 thao tác DML & kiểm tra kết quả (Session 4, tr. 65–69 — đồng bộ `mysqli_*`)
```php
<?php
$link = mysqli_connect("localhost", "root", "") or die("Khong the ket noi: " . mysqli_connect_error());
mysqli_select_db($link, "DULIEU");

// 1. SELECT + dem so ban ghi
$rs = mysqli_query($link, "SELECT * FROM phongban");
$soDong = mysqli_num_rows($rs);

// 2. INSERT + kiem tra loi va so dong bi anh huong
$sqlInsert = "INSERT INTO phongban(IDPB, Tenpb, Mota) VALUES('PB04', 'Phong ban 4', 'Nhan su')";
$kq1 = mysqli_query($link, $sqlInsert) or die("Loi chen: " . mysqli_error($link));
$affected = mysqli_affected_rows($link);

// 3. UPDATE
$sqlUpdate = "UPDATE phongban SET Tenpb='Phong Nhan Su' WHERE IDPB='PB04'";
mysqli_query($link, $sqlUpdate) or die("Loi cap nhat: " . mysqli_error($link));

// 4. DELETE (LUU Y: MySQL KHONG dung dau * nhu slide tr. 69!)
$sqlDelete = "DELETE FROM phongban WHERE IDPB='PB04'";
mysqli_query($link, $sqlDelete) or die("Loi xoa: " . mysqli_error($link));

mysqli_free_result($rs);
mysqli_close($link);
?>
```

---

## 4.4. Bộ Code Mẫu Thực Chiến Bài Thực Hành Số 3 — `QuanLyNSPB` (PHP Thủ Tục Chuẩn Thầy)

*(Nguồn: Bảng phấn `IMG_20261130_211401.jpg`, `IMG_1793856644630`, `...44660`, `...45264`, `...45368`, Explorer 32 file, EditPlus & trình duyệt demo buổi 02/11/2026 + **Video 1 `02:48` Thầy Mai Văn Hà demo trực tiếp**)*

### 4.4.1. Lược đồ CSDL `DULIEU` & Dữ liệu mẫu
```sql
CREATE DATABASE DULIEU;
USE DULIEU;

-- Database `dulieu` tren may thay (phpMyAdmin 3.3.9) dung chung cho ca mon gom 5 bang:
-- `admin`, `nhanvien`, `phongban`, `sinhvien`, `table1`.
-- 1. Bang admin(username, password)
-- Du lieu mau: ('user01','123abc'), ('user02','abc456')
-- 2. Bang phongban(IDPB [PK], Tenpb, Mota)
-- Du lieu mau (de bai): ('PB01','Phong ban 1','To chuc'), ('PB02','Phong ban 2','Ke toan'), ('PB03','Phong ban 3','Ky thuat')
-- (Tren may demo Video 1: PB01='Phong ban so 123456' -> sua thanh 'Phong ban so 123')
-- 3. Bang nhanvien(IDNV [PK], Hoten, IDPB [FK -> phongban.IDPB], Diachi)
-- Du lieu mau (de bai): ('NV01','Le A','PB01','DaNa'), ('NV02','Tran B','PB02','QNgai'),
--                       ('NV03','Dinh C','PB03','Hue'), ('NV04','Mac D','PB01','GiaLai'), ('NV05','Nguyen E','PB02','DakLak')
-- Du lieu thuc te tren phpMyAdmin Video 1 truoc khi chen NV06:
--   ('NV01','Le A','PB01','Hue'), ('NV02','Tran E','PB02','Binh Dinh'), ('NV03','Nguyen B','PB03','GiaLai'),
--   ('NV04','Dinh D','PB01','HCM'), ('NV05','Mac E','PB02','HTinh')
--   -> Sau khi demo chen.php: them dong ('NV06','Tran Dai Nghien','PB03','HaNoi').
```

### 4.4.2. Cấu trúc thư mục chuẩn XAMPP & Quy ước đặt tên file của thầy (Xác minh từ Apache Index & Explorer Video 1)
- **Môi trường máy giảng viên:** `Apache/2.2.17 (Win32) ... PHP/5.3.4`, ổ `DataHamv (E:)`, chạy tại `http://localhost/QuanLyNSPB/`.
- **5 thư mục con thực tế trong `E:\xampp\htdocs\QuanLyNSPB\`** (đối chiếu từ `Index of /QuanLyNSPB` trong Video 1):
```text
E:\xampp\htdocs\QuanLyNSPB\
├── database\          # File SQL xuất từ phpMyAdmin
├── html\              # Các trang HTML tĩnh / khung giao diện (frame/menu)
├── images\            # Hình ảnh
├── require_include\   # Các ví dụ minh họa include / require dùng chung
└── phpcode\           # Toàn bộ 32 file mã nguồn PHP theo cặp <chucnang>.php + xuli<chucnang>.php (chữ 'i' ngắn!)
    ├── connect.php, connect1.php (+ .bak do EditPlus tự tạo)
    ├── form.php, form_Pb.php, formToDb.php, xuliform.php, xuliform1.php, vidu.php
    ├── login.php, xulilogin.php
    ├── xemthongtinnv.php, xemthongtinpb.php, xemthongtinNVPB.php   # chú ý viết hoa NVPB
    ├── timkiem.php, timkiem1.php, xulitimkiem.php, xulitimkiem1.php
    ├── chen.php, xulichen.php
    ├── capnhat.php, form_capnhat.php (+ .bak), xulicapnhat.php
    ├── xoa.php, xulixoa.php, xoa_pb.php, xulixoa_pb.php
    └── xoatatca.php, xulixoatatca.php, xoatatca1.php, xulixoatatca1.php
```
*(Lưu ý chữ hoa/thường chính xác trên máy thầy: `form_Pb.php`, `formToDb.php`, `xemthongtinNVPB.php`; luôn viết `xuli...` thay vì `xuly...`. Khi làm dự án lớn có thể thêm thư mục `js/` và `css/` cùng cấp.)*
- **Yêu cầu phân quyền trên bảng:**
  - **Khi chưa đăng nhập:** `xemthongtinnv.php`, `xemthongtinpb.php` (liên kết sang `xemthongtinNVPB.php?IDPB='mã phòng ban'`), `timkiem.php` (radio chọn `IDNV` / `Hoten` / `Diachi` + ô nhập + nút `Search`).
  - **Khi đã đăng nhập có thêm:** `chen.php`, `capnhat.php` (bảng `phongban`), `xoa.php` (1 nhân viên), `xoatatca.php` (nhiều nhân viên bằng checkbox).

> ### 🔥 QUY TẮC KIẾN TRÚC BẮT BUỘC TỪ LỜI GIẢNG TRỰC TIẾP (VIDEO 1 — `00:20` ĐẾN `02:48`)
> 1. **BẮT BUỘC truy vấn lại CSDL trực tiếp trong `form_capnhat.php` (Chống dữ liệu cũ / Xung đột đa người dùng — `01:58–02:48`):**
>    - Trang `capnhat.php` **CHỈ được truyền khóa chính qua GET** (`form_capnhat.php?IDPB=PB01`), tuyệt đối **không** truyền kèm `Tenpb`, `Mota` qua URL để "né" kết nối DB.
>    - Bên trong `form_capnhat.php` **BẮT BUỘC phải mở kết nối CSDL và chạy `SELECT * FROM ... WHERE IDPB='$myID'`** để lấy đúng dữ liệu mới nhất.
>    - **Nguyên văn lời cảnh báo của Thầy Mai Văn Hà:** *"Tôi đang đứng dữ liệu trên cái form này, hiện tại tôi đang nhập dữ liệu trong form này, thì anh chị phải hiểu: là anh đang cập nhật dữ liệu cho mã phòng ban PB01, nhưng một người nào đó đang thay đổi dữ liệu trong cơ sở dữ liệu thì thua cho anh chứ gì nữa! ... Tôi giả sử thôi: nó sửa cái PB01 thành là PB011 cái thì cuối cùng là mình thua luôn! ... Cho nên là toàn bộ vấn đề chỗ cái form này anh chị không kết nối cơ sở dữ liệu, anh chị không lấy lại cái mã phòng ban đó, anh chị không tương tác trực tiếp với cơ sở dữ liệu **xem như vứt đi**!"*
> 2. **Bắt buộc khóa cứng trường Khóa chính bằng `readonly` (`01:37–01:42`):** Trên `form_capnhat.php`, ô `Ma phong ban` (`PB01`) phải gắn thuộc tính `readonly` — *"PB01 này không sửa được. Nó là khóa chính rồi"* — để bảo toàn khóa tra cứu `WHERE IDPB='$myID'` khi chạy `UPDATE`.
> 3. **Quy tắc Form Chèn có Khóa Ngoại (`chen.php` → `xulichen.php` → `xemthongtinnv.php`, `00:20–00:53`):**
>    - Form `Chèn thông tin nhân viên` gồm 4 trường (`Ma nhan vien`, `Ho ten`, `Ma phong ban`, `Dia chi`) và 2 nút `OK`, `Reset`. Riêng trường khóa ngoại **`Ma phong ban`** **BẮT BUỘC dùng thẻ `<select>`** nạp danh sách các phòng ban hợp lệ (`PB01`, `PB02`, `PB03`) thay vì cho người dùng gõ tay tự do (tránh vi phạm khóa ngoại).
>    - Sau khi bấm `OK` (thêm `NV06 | Tran Dai Nghien | PB03 | HaNoi`), `xulichen.php` chuyển hướng thẳng sang `xemthongtinnv.php` (`Du lieu bang Nhan vien`) để xác nhận bản ghi vừa chèn.
> 4. **Quy tắc Cột Thao Tác (`capnhat.php`, `01:26–01:35`):** Bảng CSDL `phongban` chỉ có **3 cột** (`IDPB`, `Tenpb`, `Mota`), nhưng khi hiển thị trên trang cập nhật/xóa phải vẽ **4 cột** (thêm cột thứ 4 `Cap Nhat` chứa liên kết `xxx` trỏ sang `form_capnhat.php?IDPB=...`).

### 4.4.3. Luồng Cập Nhật 3 Bước Chuẩn Giảng Viên
```text
capnhat.php --(truyền IDPB qua link ?IDPB=...)--> form_capnhat.php (kết nối CSDL, hiện dữ liệu cũ, IDPB readonly)
     ▲                                                    │
     │ (header("Location:capnhat.php") gọi lại)           │ (truyền IDPB qua action?IDPB=... & method='post')
     └─────────────────── xulicapnhat.php ◄───────────────┘ (đọc bằng $_REQUEST)
```

#### File 1: `capnhat.php` (Chuẩn nguyên văn style thầy, đồng bộ `mysqli_*`)
```php
<?php
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
$db_selected = mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM PhongBan");
echo '<Form action="xulicapnhat.php">';
echo '<table border="1" width="100%">';
echo '<caption>Du lieu bang Phong Ban</caption>';
echo '<TR><TH>Ma Phong Ban</TH><TH>Ten Phong Ban</TH><TH>Mo ta</TH><TH>Cap Nhat</TH></TR>';
while($row = mysqli_fetch_array($rs, MYSQLI_BOTH))
{
    echo '<TR><TD>'.$row['IDPB'].'</TD><TD>'.$row['Tenpb'].'</TD><TD>'.$row['Mota'].'</TD><TD><A HREF="form_capnhat.php?IDPB='.$row['IDPB'].'">xxx</A></TD></TR>';
}
echo '</TABLE>';
echo '</Form>';
mysqli_free_result($rs);
mysqli_close($link);
?>
```

#### File 2: `form_capnhat.php` (Chuẩn nguyên văn style thầy, sửa lỗi gõ `boder` → `border`)
```php
<?php
$myID = $_REQUEST['IDPB']; // nhan ma phong ban tu trang capnhat.php
$bienketnoi = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
$db_selected = mysqli_select_db($bienketnoi, 'DULIEU');
$rs = mysqli_query($bienketnoi, "SELECT * FROM PhongBan WHERE IDPB='$myID'");
$row = mysqli_fetch_array($rs, MYSQLI_BOTH);
?>
<HTML>
<BODY>
<Form action='xulicapnhat.php?IDPB=<?php echo $row['IDPB']; ?>' method='post'>
<table width='100%' border='0'>
<TR>
    <TD>Ma phong ban</TD>
    <TD><INPUT TYPE='Text' size='20' name='txtIDPB' readonly value='<?php echo $row['IDPB']; ?>'></TD>
</TR>
<TR>
    <TD>Ten phong ban</TD>
    <TD><INPUT TYPE='Text' size='20' name='txtTenpb' value='<?php echo $row['Tenpb']; ?>'></TD>
</TR>
<TR>
    <TD>Mo ta</TD>
    <TD><INPUT TYPE='Text' size='20' name='txtMota' value='<?php echo $row['Mota']; ?>'></TD>
</TR>
<TR>
    <TD></TD>
    <TD>
        <INPUT TYPE='Submit' value='OK'>
        <INPUT TYPE='Reset' value='Reset'>
    </TD>
</TR>
</table>
</Form>
</BODY>
</HTML>
```

#### File 3: `xulicapnhat.php` (Nguyên văn 12 dòng style thầy, đồng bộ `mysqli_*`)
```php
<?php
$myID = $_REQUEST['IDPB'];
$tenpb = $_REQUEST['txtTenpb'];
$mota = $_REQUEST['txtMota'];
$bienketnoi = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
//Chon CSDL de lam viec
$db_selected = mysqli_select_db($bienketnoi, 'DULIEU');
//=================================================================
$rs = mysqli_query($bienketnoi, "UPDATE PhongBan SET Tenpb='$tenpb', Mota='$mota' WHERE IDPB='$myID'");
//chuyen ve trang hien thi danh sach phong ban
header("Location:capnhat.php");
?>
```

### 4.4.4. Luồng Xóa Nhiều Bản Ghi Bằng Checkbox Chuẩn Giảng Viên

#### File 4: `xoatatca.php` (Nguyên văn style thầy — đặc trưng: đặt `NAME` & `VALUE` bằng mã `IDNV`)
```php
<?php
//Ket noi
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
$db_selected = mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM Nhanvien");
echo '<form method="post" action="xulixoatatca.php">';
echo '<table border="1" width="100%">';
echo '<caption>Du lieu bang nhan vien</caption>';
//Tieu de cua bang chua du lieu khi hien thi tren web
echo '<TR><TH>IDNV</TH><TH>Hoten</TH><TH>IDPB</TH><TH>Diachi</TH><TH>Chon</TH></TR>';
while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
    echo '<TR><TD>'.$row['IDNV'].'</TD><TD>'.$row['Hoten'].'</TD><TD>'.$row['IDPB'].'</TD><TD>'.$row['Diachi'].'</TD><TD><INPUT TYPE="CHECKBOX" NAME="'.$row['IDNV'].'" VALUE="'.$row['IDNV'].'"></TD></TR>';
}
echo '<TR><TD align="right" colspan="5"><INPUT type="submit" value="Xoa cac nhan vien"></TD></TR>';
echo '</TABLE>';
echo '</form>';
mysqli_free_result($rs);
mysqli_close($link);
?>
```
*(Ghi chú kiểm chứng từ Video 1 `00:07`: Trên máy thầy — PHP 5.3.4 — file `xoatatca.php` dài `1.17 KB`, chạy các dòng `mysql_*` và **comment sẵn `//mysqli_*` ngay bên dưới từng dòng** để sinh viên đổi sang PHP mới; thẻ đóng ghi `</Caption>`, nút submit ghi `colspan="4"` [lệch 1 cột so với bảng 5 cột] và 2 dấu cách `Xoa  cac nhan vien`; bản trên đã đồng bộ `mysqli_*` và chỉnh `colspan="5"` cho cân bảng.)*

#### File 5: `xulixoatatca1.php` (Nguyên văn cơ chế duyệt toàn bảng của thầy — ví dụ trên `PhongBan`)
```php
<?php
//Ket noi
$bienketnoi = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
//Chon CSDL de lam viec
$db_selected = mysqli_select_db($bienketnoi, 'DULIEU');
//Lay tat ca cac ban ghi trong bang dl PhongBan
$rs = mysqli_query($bienketnoi, 'SELECT IDPB FROM PhongBan');
//======================================
while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
    //Duyet qua tat ca cac ID cua cac ban ghi de lay gia tri tuong ung tu cac check box
    if (isset($_REQUEST[$row['IDPB']])) {
        $myID = $_REQUEST[$row['IDPB']];
        $rs1 = mysqli_query($bienketnoi, "DELETE FROM PhongBan WHERE IDPB='$myID'");
    }
}
mysqli_free_result($rs);
mysqli_close($bienketnoi);
header("Location: xoatatca1.php");
?>
```
*(Ghi chú kỹ thuật — 3 lỗi thực tế trong file gốc `xulixoatatca1.php` [20 dòng, `735 bytes`] soi từ Video 1 `00:00`: (1) dòng 3 có lệnh thừa `$myID=$_REQUEST['IDPB'];` do copy-paste sót từ file xóa 1 bản ghi; (2) thiếu `if (isset($_REQUEST[$row['IDPB']]))` nên PHP 8 sẽ sinh Warning `Undefined array key` cho mọi checkbox không được tick; (3) dòng 19 redirect nhầm sang `header("Location: xoatatca.php");` [trang danh sách nhân viên] thay vì `xoatatca1.php` [trang danh sách phòng ban]. Bản trên đã khắc phục cả 3 lỗi mà vẫn giữ nguyên 100% logic của thầy.)*

### 4.4.5. Trọn Bộ Các Chức Năng Còn Lại Của `QuanLyNSPB` *(🧩 Mẫu hoàn thiện 100% theo Đề Bảng, Video 1 & DNA Style Thầy)*

> **Ghi chú minh bạch nguồn:** 5 file ở Mục 4.4.3–4.4.4 là mã nguồn **nguyên văn** soi trực tiếp từ màn hình EditPlus/Video 1 của thầy. Các file dưới đây là **bản hoàn thiện bám sát 100%** đề bảng `IMG_20261130_211401.jpg`, giao diện chạy thật trên trình duyệt Video 1 (`chen.php`, `xemthongtinnv.php`) và quy ước viết code (`$_REQUEST`, `mysqli_*`, `xuli*.php`, `header("Location: ...")`) của giảng viên để sinh viên và AI có trọn bộ mẫu CRUD tham chiếu ngay.

#### A. Xem danh sách Nhân viên (`xemthongtinnv.php` — khớp giao diện Video 1 `00:46–00:53`)
```php
<?php
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM nhanvien");
echo '<table border="1" width="100%">';
echo '<caption>Du lieu bang Nhan vien</caption>';
echo '<TR><TH>IDNV</TH><TH>Ho ten</TH><TH>IDPB</TH><TH>Dia chi</TH></TR>';
while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
    echo '<TR><TD>'.$row['IDNV'].'</TD><TD>'.$row['Hoten'].'</TD><TD>'.$row['IDPB'].'</TD><TD>'.$row['Diachi'].'</TD></TR>';
}
echo '</table>';
mysqli_free_result($rs);
mysqli_close($link);
?>
```

#### B. Xem Phòng ban & Lọc Nhân viên theo Phòng ban (`xemthongtinpb.php` → `xemthongtinNVPB.php?IDPB=...`)
```php
<?php
// File: xemthongtinpb.php
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM phongban");
echo '<table border="1" width="100%">';
echo '<caption>Du lieu bang Phong ban</caption>';
echo '<TR><TH>IDPB</TH><TH>Ten phong ban</TH><TH>Mo ta</TH><TH>Xem nhan vien</TH></TR>';
while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
    echo '<TR><TD>'.$row['IDPB'].'</TD><TD>'.$row['Tenpb'].'</TD><TD>'.$row['Mota'].'</TD>';
    echo '<TD><a href="xemthongtinNVPB.php?IDPB='.$row['IDPB'].'">xxx</a></TD></TR>';
}
echo '</table>';
mysqli_free_result($rs);
mysqli_close($link);
?>
```
```php
<?php
// File: xemthongtinNVPB.php
$myID = $_REQUEST['IDPB'];
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM nhanvien WHERE IDPB='$myID'");
echo '<table border="1" width="100%">';
echo '<caption>Danh sach nhan vien phong ban '.$myID.'</caption>';
echo '<TR><TH>IDNV</TH><TH>Ho ten</TH><TH>IDPB</TH><TH>Dia chi</TH></TR>';
while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
    echo '<TR><TD>'.$row['IDNV'].'</TD><TD>'.$row['Hoten'].'</TD><TD>'.$row['IDPB'].'</TD><TD>'.$row['Diachi'].'</TD></TR>';
}
echo '</table>';
mysqli_free_result($rs);
mysqli_close($link);
?>
```

#### C. Tìm kiếm theo Radio tiêu chí (`timkiem.php` → `xulitimkiem.php` — khớp Wireframe bảng đen)
```php
<!-- File: timkiem.php -->
<html>
<head><meta charset="UTF-8"><title>Tim kiem thong tin</title></head>
<body>
<form name="f1" action="xulitimkiem.php" method="post">
    <h3 align="center">Tim Kiem Thong Tin</h3>
    <p align="center">
        <input type="radio" name="rdoTieuChi" value="IDNV" checked> IDNV
        <input type="radio" name="rdoTieuChi" value="Hoten"> Hoten
        <input type="radio" name="rdoTieuChi" value="Diachi"> Diachi
    </p>
    <p align="center">
        <input type="text" name="txtTuKhoa" size="25">
        <input type="submit" value="Search">
    </p>
</form>
</body>
</html>
```
```php
<?php
// File: xulitimkiem.php
$tieuchi = $_REQUEST['rdoTieuChi'];
$tukhoa  = $_REQUEST['txtTuKhoa'];
// Chi cho phep dung 3 ten cot hop le de tranh loi SQL
if ($tieuchi != 'IDNV' && $tieuchi != 'Hoten' && $tieuchi != 'Diachi') {
    $tieuchi = 'Hoten';
}
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM nhanvien WHERE $tieuchi LIKE '%$tukhoa%'");
echo '<table border="1" width="100%">';
echo '<caption>Ket qua tim kiem</caption>';
echo '<TR><TH>IDNV</TH><TH>Ho ten</TH><TH>IDPB</TH><TH>Dia chi</TH></TR>';
while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
    echo '<TR><TD>'.$row['IDNV'].'</TD><TD>'.$row['Hoten'].'</TD><TD>'.$row['IDPB'].'</TD><TD>'.$row['Diachi'].'</TD></TR>';
}
echo '</table>';
mysqli_free_result($rs);
mysqli_close($link);
?>
```

#### D. Chèn Nhân viên mới với Khóa ngoại `<select>` (`chen.php` → `xulichen.php` — khớp Video 1 `00:20–00:53`)
```php
<?php
// File: chen.php — Nap danh sach phong ban tu DB vao the <select>
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT IDPB, Tenpb FROM phongban");
?>
<html>
<head><meta charset="UTF-8"><title>Chen thong tin nhan vien</title></head>
<body>
<form name="f1" action="xulichen.php" method="post">
<table width="100%" border="0">
    <caption>Chèn thông tin nhân viên</caption>
    <TR><TD>Ma nhan vien</TD><TD><INPUT TYPE="Text" name="txtIDNV" size="20"></TD></TR>
    <TR><TD>Ho ten</TD><TD><INPUT TYPE="Text" name="txtHoten" size="20"></TD></TR>
    <TR>
        <TD>Ma phong ban</TD>
        <TD>
            <SELECT name="cboIDPB">
            <?php
            while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
                echo '<OPTION VALUE="'.$row['IDPB'].'">'.$row['IDPB'].'</OPTION>';
            }
            ?>
            </SELECT>
        </TD>
    </TR>
    <TR><TD>Dia chi</TD><TD><INPUT TYPE="Text" name="txtDiachi" size="20"></TD></TR>
    <TR><TD></TD><TD><INPUT TYPE="Submit" value="OK"> <INPUT TYPE="Reset" value="Reset"></TD></TR>
</table>
</form>
</body>
</html>
<?php
mysqli_free_result($rs);
mysqli_close($link);
?>
```
```php
<?php
// File: xulichen.php
$idnv   = $_REQUEST['txtIDNV'];
$hoten  = $_REQUEST['txtHoten'];
$idpb   = $_REQUEST['cboIDPB'];
$diachi = $_REQUEST['txtDiachi'];
$bienketnoi = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($bienketnoi, 'DULIEU');
mysqli_query($bienketnoi, "INSERT INTO nhanvien(IDNV, Hoten, IDPB, Diachi) VALUES('$idnv', '$hoten', '$idpb', '$diachi')");
mysqli_close($bienketnoi);
// Chuyen ve trang xem danh sach nhan vien (dung luong demo Video 1!)
header("Location: xemthongtinnv.php");
?>
```

#### E. Xóa 1 Nhân viên (`xoa.php` → `xulixoa.php`) & Đăng nhập (`login.php` → `xulilogin.php`)
```php
<?php
// File: xoa.php
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM nhanvien");
echo '<table border="1" width="100%">';
echo '<caption>Xoa thong tin nhan vien</caption>';
echo '<TR><TH>IDNV</TH><TH>Ho ten</TH><TH>IDPB</TH><TH>Diachi</TH><TH>Xoa</TH></TR>';
while ($row = mysqli_fetch_array($rs, MYSQLI_BOTH)) {
    echo '<TR><TD>'.$row['IDNV'].'</TD><TD>'.$row['Hoten'].'</TD><TD>'.$row['IDPB'].'</TD><TD>'.$row['Diachi'].'</TD>';
    echo '<TD><a href="xulixoa.php?IDNV='.$row['IDNV'].'">xxx</a></TD></TR>';
}
echo '</table>';
mysqli_free_result($rs);
mysqli_close($link);
?>
```
```php
<?php
// File: xulixoa.php
$myID = $_REQUEST['IDNV'];
$bienketnoi = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($bienketnoi, 'DULIEU');
mysqli_query($bienketnoi, "DELETE FROM nhanvien WHERE IDNV='$myID'");
mysqli_close($bienketnoi);
header("Location: xoa.php");
?>
```
```php
<?php
// File: xulilogin.php (kiem tra bang admin(username, password) theo style thay)
$user = $_REQUEST['txtUser'];
$pass = $_REQUEST['txtPass'];
$link = mysqli_connect('localhost', 'root', '') or die('Could not connect: ' . mysqli_connect_error());
mysqli_select_db($link, 'DULIEU');
$rs = mysqli_query($link, "SELECT * FROM admin WHERE username='$user' AND password='$pass'");
if (mysqli_num_rows($rs) > 0) {
    // Neu phan quyen nhieu trang, luu them $_SESSION['username'] (xem Muc 8.4)
    header("Location: ../html/trangchu_admin.html");
} else {
    header("Location: login.php");
}
mysqli_free_result($rs);
mysqli_close($link);
?>
```

---

## 4.5. Công Nghệ AJAX *(CHỈ CÓ TRONG SLIDE PDF — KHÔNG HỌC TRÊN LỚP)*

> [!NOTE]
> **PHẠM VI MÔN HỌC — KHÔNG SỬ DỤNG TRONG DỰ ÁN & VẤN ĐÁP:**
> Nội dung **AJAX** dưới đây chỉ xuất hiện trong tệp PDF `CongNgheWeb_Session4.pdf` (tr. 102–137), **KHÔNG được giảng dạy trên lớp**. Dự án **`Website_Fastfood_Online` TUYỆT ĐỐI KHÔNG sử dụng AJAX (`XMLHttpRequest`)** — mọi chức năng Tìm kiếm & Lọc sử dụng Form `GET` thuần theo mô hình MVC (xem Phần 10). Mục này chỉ giữ lại ngắn gọn làm hồ sơ tham chiếu nguyên bản PDF.

- **Định nghĩa:** **AJAX** = *Asynchronous JavaScript and XML* (JavaScript và XML không đồng bộ) — tập hợp các công nghệ: **`Asynchronous JavaScript + CSS + DOM + XMLHttpRequest`** (+ XHTML, XSL/XSLT).
- **Cơ chế hoạt động:**
  - **Ajax Engine** làm lớp trung gian trên trình duyệt (Client).
  - Giao diện gọi Ajax Engine bằng JavaScript → Ajax Engine gửi yêu cầu bất đồng bộ qua `XMLHttpRequest` tới máy chủ → Máy chủ trả dữ liệu cần thiết (XML) → Ajax Engine phân tích bằng DOM và cập nhật cục bộ lên giao diện XHTML+CSS **mà không phải nạp lại toàn bộ trang** (không thấy trang trắng / đồng hồ cát).
- **So sánh 2 mô hình tương tác:**
  - **Đồng bộ (Web truyền thống):** Client gửi yêu cầu → phải **chờ** Server xử lý và trả cả trang HTML+CSS mới thao tác tiếp được.
  - **Bất đồng bộ (Ajax):** Giao diện vẫn tương tác liên tục với Ajax Engine trên Client trong khi Ajax Engine trao đổi nền với Server → giảm tải Server, giảm băng thông, giảm thời gian chờ.
- **Các khái niệm liên quan trong slide:**
  1. **XML** (*Extensible Markup Language*): tách biệt nội dung & biểu diễn; quy tắc well-formed: mở đầu `<?xml version="1.0" standalone="yes"?>`, **1 thẻ root duy nhất**, thẻ đóng đúng thứ tự & phân biệt hoa/thường (`<STUDENT>` ≠ `</student>`), thẻ rỗng kết thúc `/>`, thuộc tính trong ngoặc kép `standalone="yes"`.
  2. **DOM** (*Document Object Model*): API cây cấu trúc dữ liệu (tải toàn bộ XML vào bộ nhớ, khác với **SAX**).
  3. **XHTML**: HTML chuẩn hóa chặt theo XML (well-formed, mọi thẻ & thuộc tính chữ thường, đóng mọi thẻ, thuộc tính trong ngoặc kép, không giản lược như `<option selected="selected">`, dùng `id` thay `name`, phải khai báo `DOCTYPE`).
  4. **CSS** (*Cascading Style Sheets*): tập định kiểu theo tầng do W3C quản lý, trình bày giao diện cùng XHTML.
  5. **DHTML** (*Dynamic HTML*): kết hợp HTML tĩnh + JavaScript + CSS + DOM.
- **Khởi tạo `XMLHttpRequest` chuẩn theo Slide 135–137 (`📌 Nguyên văn slide`):**
  ```javascript
  var httpRequest;
  if (window.XMLHttpRequest) { // Mozilla, Safari, Chrome, ...
      httpRequest = new XMLHttpRequest();
  } else if (window.ActiveXObject) { // IE cũ
      httpRequest = new ActiveXObject("Microsoft.XMLHTTP");
  }
  ```
- **Tham khảo nguyên lý `XMLHttpRequest` trong PDF** *(KHÔNG dùng trong `Website_Fastfood_Online`)*:
  ```javascript
  function taiDuLieuAjax(tuKhoa) {
      var httpRequest;
      if (window.XMLHttpRequest) {
          httpRequest = new XMLHttpRequest();
      } else if (window.ActiveXObject) {
          httpRequest = new ActiveXObject("Microsoft.XMLHTTP");
      }
      // Dang ky ham xu ly khi Server tra ket qua ve
      httpRequest.onreadystatechange = function() {
          // readyState == 4: da nhan xong; status == 200: HTTP OK
          if (httpRequest.readyState == 4 && httpRequest.status == 200) {
              document.getElementById("ketQua").innerHTML = httpRequest.responseText;
          }
      };
      // Mo ket noi bat dong bo (true) gui tham so GET sang PHP/Servlet
      httpRequest.open("GET", "xulitimkiem_ajax.php?q=" + encodeURIComponent(tuKhoa), true);
      httpRequest.send();
  }
  ```
  *(Giải thích cho vấn đáp: `readyState` đi qua 5 trạng thái `0..4`, khi bằng `4` là Server đã gửi đủ dữ liệu; `status == 200` là phản hồi HTTP thành công; `responseText` chứa đoạn HTML trả về từ Server để gắn thẳng vào vùng `<div id="ketQua"></div>` mà không reload cả trang.)*

---

# PHẦN 5: MÔ HÌNH MVC TRONG PHP THUẦN (`MVC_EXAMPLE` & `MVC_EXAMPLE1`)

*(Nguồn: `Mô Hinh MVC-PHP.pdf` [31 trang] + Ảnh lớp buổi 09/11/2026: Batch 5 — 22 ảnh bảng phấn, EditPlus & trình duyệt demo + **Video 2a `01:58` & Video 2b `00:08` Thầy Mai Văn Hà demo trực tiếp**)*

## 5.1. Lý Thuyết & Kiến Trúc MVC (Slide 1–16 + Bảng phấn Batch 5)

- **Nguồn gốc & Mục đích:** Xuất phát từ **Smalltalk**, phổ biến trong **Java** và **PHP**. Mục tiêu cốt lõi là **chia việc rõ ràng**, **tách biệt hoàn toàn dữ liệu/nghiệp vụ (Model)** với **giao diện trình bày (View)** để dễ bảo trì, gỡ rối, nâng cấp (thay đổi DB/View độc lập nhau).
- **Ẩn dụ kinh điển của giảng viên:**
  - `User` (Người xem) ──(1)──► `Controller` (Remote control) ──(2)──► `Model` (Đầu máy CD/DVD xử lý đọc đĩa) ──(3)──► `View` (Màn hình TV chỉ trình chiếu) ──(4)──► `User`.
- **Vai trò 3 tầng & Mối quan hệ phụ thuộc:**
  - **Model:** Quản lý dữ liệu, giao tiếp CSDL (xem, thêm, sửa, xóa,...). Trên bảng thầy ánh xạ:
    - **`BO - DAO`** → lớp **`M_<Entity>`** (VD: `M_Student.php` → `class Model_Student`)
    - **`BEAN`** → lớp **`E_<Entity>`** (VD: `E_Student.php` → `class Entity_Student`)
  - **View:** Giao diện biểu diễn dữ liệu (nhúng PHP trong HTML). *View lệ thuộc vào interface của Model.*
  - **Controller:** Điều phối luồng ứng dụng. Trên bảng thầy nhấn mạnh **3 nhiệm vụ cốt lõi của Controller**:
    1. **Gọi Model (nhờ xử lý)**
    2. **Nhận kết quả của Model**
    3. **Lựa chọn đối tượng View**
    *(Controller phụ thuộc vào Model; Controller lựa chọn View tùy yêu cầu người dùng và kết quả Model.)*

```mermaid
sequenceDiagram
    participant Client as /Client
    participant Controller as /Controller (C_Student.php)
    participant Model as /Model (M_Student + E_Student)
    participant View as /View (*.html)

    Client->>Controller: http Request (GET/POST)
    Controller->>Model: request Data Objects
    Model-->>Controller: return Data Objects (Entity / Array)
    Controller->>View: send Model Data Objects (include_once)
    View-->>Controller: formatted Output (HTML)
    Controller-->>Client: http Response
```

## 5.2. Cấu Trúc Thư Mục, 8 File View, CSDL `dulieu` & Quy Ước Điều Hướng PHP MVC Chuẩn Thầy

### 5.2.1. Cấu trúc đầy đủ `MVC_EXAMPLE1` (Xác minh trực tiếp từ Explorer Video 2a & Video 2b)
- **Lộ trình dự án trên `E:\xampp\htdocs\` của thầy (Video 2b):** `QuanLyNSPB` (thủ tục) → `QLNSPB_MVC` & `BaiTapMVC` → `MVC_EXAMPLE` (2 View mở đầu) → **`MVC_EXAMPLE1`** (bản đầy đủ **8 file View `.html`**).
- **Phạm vi giảng dạy buổi mở đầu (Lời giảng Video 2a, `00:00–00:07`):** *"Hiện tại sáng hôm nay mình chỉ làm hai cái thôi: `StudentList` với `StudentDetail`, hai cái View đó thôi."*

```text
E:\xampp\htdocs\MVC_EXAMPLE1\
├── index.php                       # 579 bytes — Tự động nạp khi vào localhost/MVC_EXAMPLE1/
├── Controller\
│   └── C_Student.php               # class Ctrl_Student, hàm invoke(), gọi ngay cuối file
├── Model\
│   ├── E_Student.php               # class Entity_Student (BEAN - mô phỏng bảng sinhvien)
│   └── M_Student.php               # class Model_Student (BO-DAO - mọi câu SQL đặt tại đây)
└── View\                           # TẤT CẢ 8 file đều dùng đuôi .html (nhúng <?php ... ?> bên trong!)
    ├── StudentList.html            # 391 bytes — Danh sách sinh viên (<title>Danh sách sinh viên</title>) [Buổi 1]
    ├── StudentDetail.html          # 391 bytes — Chi tiết 1 sinh viên (?stid=<id>)                      [Buổi 1]
    ├── InsertStudent.html          # Form thêm sinh viên mới (?mod1='1')
    ├── StudentListUpdate1.html     # Danh sách chọn sinh viên để cập nhật (?mod2='1')
    ├── UpdateStudent.html          # Form sửa thông tin sinh viên đã chọn (?up=<id>)
    ├── StudentListDelete2.html     # 516 bytes — Danh sách chọn sinh viên để xóa (?mod3='1')
    ├── SearchStudent.html          # Form nhập thông tin/tiêu chí tìm kiếm (?mod4='1')
    └── StudentList3.html           # Danh sách kết quả trả về sau khi tìm kiếm
```

### 5.2.2. Quy trình chạy thực tế trên XAMPP & Dữ liệu mẫu bảng `sinhvien` (Video 2a, `00:13–01:57`)
1. Mở `E:\xampp\xampp-control.exe` → bấm **Start** cho **Apache** và **MySQL**.
2. Kiểm tra CSDL tại `http://localhost/phpmyadmin` (**phpMyAdmin 3.3.9**, Host `localhost`, User `root`, Password rỗng `""`, Collation `utf8_general_ci`):
   - Chọn database dùng chung **`dulieu`** (gồm 5 bảng: `admin`, `nhanvien`, `phongban`, **`sinhvien`**, `table1`).
   - Bảng **`sinhvien(id, name, age, university)`** — 4 cột chữ thường tiếng Anh khớp 100% thuộc tính `Entity_Student`, dữ liệu mẫu 4 bản ghi không dấu ASCII:

| `id` | `name` | `age` | `university` |
|---|---|---|---|
| `1` | `Mai Ha Tue Nghi` | `22` | `DHBK` |
| `2` | `Mai Ha Hao Minh` | `19` | `DHKT` |
| `3` | `Tran Thao Nguyen` | `21` | `DHBK` |
| `4` | `Nguyen Van Binh An` | `23` | `DHSP` |

3. Truy cập `http://localhost/MVC_EXAMPLE1/` → Apache tự mở `index.php` (`<title>MVC_EXAMPLE</title>`, tiêu đề bản `MVC_EXAMPLE1` là `Ví Dụ Mô Hình MVC` với 5 mục chức năng; lưu ý nguyên văn thầy gõ **`3. Cập nhập sinh viên`**).

### 5.2.3. Bảng Ánh Xạ Đầy Đủ 5 Chức Năng Trong `index.php` ↔ `C_Student.php` ↔ 8 File View
*(Tham số query string `?mod1='1'`, `?mod2='1'`, `?mod3='1'`, `?mod4='1'` giữ nguyên dấu nháy đơn trong `href` — kiểm chứng từ lịch sử trình duyệt Edge `C_Student.php?mod3=%271%27` trong Video 2a!)*

| Mục trên `index.php` | Đường dẫn gọi `Controller/C_Student.php` | Luồng xử lý trong `C_Student.php` / `M_Student.php` | File View được `include_once` |
|---|---|---|---|
| **1. Xem sinh viên** | `Controller/C_Student.php`<br>→ click 1 SV: `?stid=<id>` | Không có tham số → `getAllStudent()`<br>Có `$_GET['stid']` → `getStudentDetail($stid)` | `View/StudentList.html`<br>`View/StudentDetail.html` |
| **2. Thêm sinh viên** | `Controller/C_Student.php?mod1='1'` | Mở form nhập; submit POST → gọi `insertStudent(...)` → quay về danh sách | `View/InsertStudent.html` |
| **3. Cập nhập sinh viên** | `Controller/C_Student.php?mod2='1'`<br>→ click 1 SV: `?up=<id>` | Hiện danh sách chọn sửa → nạp form có dữ liệu cũ (`getStudentDetail`) → submit POST gọi `updateStudent(...)` | `View/StudentListUpdate1.html`<br>`View/UpdateStudent.html` |
| **4. Xóa sinh viên** | `Controller/C_Student.php?mod3='1'` | Hiện danh sách kèm liên kết/checkbox xóa → gọi `deleteStudent(...)` → nạp lại danh sách | `View/StudentListDelete2.html` |
| **5. Tìm kiếm sinh viên** | `Controller/C_Student.php?mod4='1'` | Hiện form tìm kiếm → submit gọi hàm tìm kiếm trong `Model_Student` → trả mảng kết quả | `View/SearchStudent.html`<br>`View/StudentList3.html` |

*(Ghi chú phân biệt nguồn: `StudentList.html`, `StudentDetail.html`, `C_Student.php`, `E_Student.php`, `M_Student.php` [gồm `getAllStudent`, `getStudentDetail`, `insertStudent`, `updateStudent`] được chép nguyên văn ở Mục 5.3 từ Slide + EditPlus lớp học; tên đầy đủ 8 file View và cấu trúc ánh xạ bảng trên được xác minh trực tiếp từ Explorer & Edge trong Video 2a.)*

## 5.3. Full Code Mẫu PHP MVC Nguyên Văn Chuẩn Giảng Viên

### File 1: `index.php` (Nguyên văn 17 dòng từ EditPlus trên lớp)
```html
<html>
<head>
    <meta charset="UTF-8"/>
    <title>MVC_EXAMPLE</title>
</head>

<body>
    <h1 align="center">Quan Ly Thong Tin Sinh Vien</h1>

    <h3>Chuc nang:</h3>
    <h3>1. <a href="Controller/C_Student.php">Xem thong tin sinh vien</a></h3>
    <h3>2. <a href="Controller/C_Student.php?mod1='1'">Them sinh vien</a></h3>
    <h3>3. <a href="Controller/C_Student.php?mod2='1'">Cap nhat sinh vien</a></h3>
    <h3>4. <a href="Controller/C_Student.php?mod3='1'">Xoa sinh vien</a></h3>
    <h3>5. <a href="Controller/C_Student.php?mod4='1'">Tim kiem sinh vien</a></h3>
</body>
</html>
```

### File 2: `Controller/C_Student.php` (Nguyên văn 18 dòng từ Slide & EditPlus)
```php
<?php
include_once("../Model/M_Student.php");
class Ctrl_Student{
    public function invoke(){
        if(isset($_GET['stid'])){
            $modelStudent = new Model_Student();
            $student = $modelStudent->getStudentDetail($_GET['stid']);
            include_once("../View/StudentDetail.html");
        }
        else{
            $modelStudent = new Model_Student();
            $studentList = $modelStudent->getAllStudent();
            include_once("../View/StudentList.html");
        }
    }
}
$C_Student = new Ctrl_Student();
$C_Student->invoke();
?>
```

### File 3: `Model/E_Student.php` (Nguyên văn 17 dòng từ Slide & EditPlus)
```php
<?php
class Entity_Student
{
    public $id;
    public $name;
    public $age;
    public $university;

    public function __construct($_id, $_name, $_age, $_university)
    {
        $this->id = $_id;
        $this->name = $_name;
        $this->age = $_age;
        $this->university = $_university;
    }
}
?>
```

### File 4: `Model/M_Student.php` (Tổng hợp đầy đủ từ Slide + `MVC_EXAMPLE1` trên lớp, bao gồm `insertStudent` & `updateStudent`)
```php
<?php
include_once("E_Student.php");
class Model_Student {
    public function __construct(){}

    public function getAllStudent()
    {
        $link = mysqli_connect("localhost","root","") or die ("Khong the ket noi den CSDL MySQL");
        mysqli_select_db($link,"DULIEU");
        $sql = "select * from sinhvien";
        $rs = mysqli_query($link, $sql);
        $i = 0;
        while($row = mysqli_fetch_array($rs))
        {
            $id = $row['id'];
            $name = $row['name'];
            $age = $row['age'];
            $university = $row['university'];
            while($i != $id) $i++;
            $students[$i++] = new Entity_Student($id, $name, $age, $university);
        }
        return $students;
    }

    public function getStudentDetail($stid)
    {
        $allStudent = $this->getAllStudent();
        return $allStudent[$stid];
    }

    public function insertStudent($id, $name, $age, $university)
    {
        $link = mysqli_connect("localhost","root","") or die ("Khong the ket noi den CSDL MySQL");
        mysqli_select_db($link,"DULIEU");
        $sql = "insert into sinhvien values($id, '$name', $age, '$university')";
        $rs = mysqli_query($link, $sql);
        mysqli_close($link);
    }

    public function updateStudent($id, $name, $age, $university)
    {
        $link = mysqli_connect("localhost","root","") or die ("Khong the ket noi den CSDL MySQL");
        mysqli_select_db($link,"DULIEU");
        // Cau lenh UPDATE dat tai day (tuong tu insertStudent)
        $sql = "update sinhvien set name='$name', age=$age, university='$university' where id=$id";
        $rs = mysqli_query($link, $sql);
        mysqli_close($link);
    }
}
?>
```

### File 5: `View/StudentList.html` (Nguyên văn 17 dòng)
```php
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Danh sach sinh vien</title>
</head>
<body>
    <h2>Danh sach sinh vien:</h2>
    <?php
        for($i = 1; $i <= sizeof($studentList); $i++)
        {
            echo "<p>" .$i .". <a href='?stid=" .$studentList[$i]->id ."'>" .$studentList[$i]->name ."</a></p>";
        }
    ?>
    <br>
    <p><a href="../index.php">Home page</a></p>
</body>
</html>
```

### File 6: `View/StudentDetail.html` (Nguyên văn 16 dòng — bản chạy trên lớp)
```php
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Thong tin chi tiet sinh vien</title>
</head>

<body>
    <h2>Chi tiet sinh vien:</h2>
    <?php
        echo "<p>Name: <b>" .$student->name ."</b></p>";
        echo "<p> Age: " .$student->age ."</p>";
        echo "<p> University: " .$student->university ."</p><br>";
    ?>
    <p><a href="javascript:history.back()">Back</a></p>
</body>
</html>
```

## 5.4. 5 Điểm Rủi Ro Kỹ Thuật Trong Mẫu PHP MVC Cần Biết Khi Làm Dự Án Thật
1. **Rủi ro vòng `while($i != $id) $i++;`:** Nếu `id` không tăng liên tiếp `1, 2, 3...` (ví dụ xóa mất `id = 2`, hoặc `id` là chuỗi `MA01`, hoặc sắp xếp giảm dần) thì `while($i != $id)` sẽ **lặp vô hạn (treo PHP)** và vòng `for($i = 1; $i <= sizeof($studentList); $i++)` trong View sẽ lỗi `Undefined array key`!
   - *Cách xử lý an toàn vẫn giữ chuẩn phong cách thầy (đã học trong Slide Session 4!):* Khởi tạo `$students = array();`, thêm tuần tự `$students[] = new Entity_...(...)`, và duyệt ở View bằng **`foreach($studentList as $st)`** (vòng lặp `foreach` có sẵn ở Slide Session 4 tr. 46–48!), còn `getDetail($id)` truy vấn thẳng `WHERE id = ...`!
2. **Đuôi file View `.html` vs `.php`:** View của thầy chạy mã `<?php ?>` bên trong file `.html` được là nhờ nạp qua `include_once` từ `C_*.php`. Tuy nhiên nếu mở trực tiếp file `.html` trên trình duyệt sẽ lộ mã PHP; dùng `.php` hoặc chỉ gọi qua Controller là an toàn hơn.
3. **Chưa khởi tạo `$students = array();`:** Nếu bảng CSDL rỗng sẽ báo lỗi `Undefined variable $students`.
4. **Đóng kết nối & Tiếng Việt UTF-8:** Luôn gọi `mysqli_close($link);` (như thầy đã làm trong `insertStudent` của `MVC_EXAMPLE1`).
5. **Ghi chú mở rộng trên Slide 28 (`Mô Hinh MVC-PHP.pdf`):** Slide có nhắc khái niệm *Template Engine* (tách PHP khỏi HTML) và ứng dụng thuần *AJAX + JSON* cho View — chỉ giới thiệu lý thuyết, không yêu cầu dùng thư viện ngoài.

## 5.5. Bộ Code Hoàn Chỉnh PHP MVC Đủ 5 Chức Năng & Trọn 8 File View *(🧩 Hoàn thiện 100% theo `MVC_EXAMPLE1`, Ảnh Demo Photo 18/22 & Video 2a — An Toàn PHP 8)*

> **Ghi chú minh bạch nguồn:** Các file ở Mục 5.3 là mã nguồn **nguyên văn** từ slide và buổi đầu. Bộ code dưới đây hoàn thiện đầy đủ toàn bộ 5 chức năng (Xem, Chi tiết, Thêm, Cập nhật, Xóa, Tìm kiếm) khớp đúng tên **8 file View `.html`** phát hiện trong Video 2a, đúng giao diện thật `InsertStudent.html` (Ảnh 18 Batch 5) & `StudentListUpdate1.html` (Ảnh 22 Batch 5), đồng thời xử lý an toàn trên PHP 8 (`$students = array()`, `foreach`, truy vấn `WHERE id=...` trực tiếp khi mở form sửa tuân thủ quy tắc Video 1).

### A. `Model/M_Student.php` (Bản đủ CRUD + Search an toàn PHP 8)
```php
<?php
include_once("E_Student.php");
class Model_Student {
    public function __construct(){}

    private function connectDB() {
        $link = mysqli_connect("localhost", "root", "") or die("Khong the ket noi den CSDL MySQL");
        mysqli_select_db($link, "DULIEU");
        return $link;
    }

    public function getAllStudent() {
        $link = $this->connectDB();
        $sql = "SELECT * FROM sinhvien";
        $rs = mysqli_query($link, $sql);
        $students = array();
        while ($row = mysqli_fetch_array($rs)) {
            $students[] = new Entity_Student($row['id'], $row['name'], $row['age'], $row['university']);
        }
        mysqli_free_result($rs);
        mysqli_close($link);
        return $students;
    }

    // Truy van truc tiep DB theo khoa chinh (tuan thu quy tac Video 1!)
    public function getStudentDetail($stid) {
        $link = $this->connectDB();
        $sql = "SELECT * FROM sinhvien WHERE id = $stid";
        $rs = mysqli_query($link, $sql);
        $student = null;
        if ($row = mysqli_fetch_array($rs)) {
            $student = new Entity_Student($row['id'], $row['name'], $row['age'], $row['university']);
        }
        mysqli_free_result($rs);
        mysqli_close($link);
        return $student;
    }

    public function insertStudent($id, $name, $age, $university) {
        $link = $this->connectDB();
        $sql = "INSERT INTO sinhvien(id, name, age, university) VALUES($id, '$name', $age, '$university')";
        mysqli_query($link, $sql);
        mysqli_close($link);
    }

    public function updateStudent($id, $name, $age, $university) {
        $link = $this->connectDB();
        $sql = "UPDATE sinhvien SET name='$name', age=$age, university='$university' WHERE id=$id";
        mysqli_query($link, $sql);
        mysqli_close($link);
    }

    public function deleteStudent($id) {
        $link = $this->connectDB();
        $sql = "DELETE FROM sinhvien WHERE id=$id";
        mysqli_query($link, $sql);
        mysqli_close($link);
    }

    public function searchStudent($tieuchi, $tukhoa) {
        if ($tieuchi != 'id' && $tieuchi != 'name' && $tieuchi != 'university') {
            $tieuchi = 'name';
        }
        $link = $this->connectDB();
        $sql = "SELECT * FROM sinhvien WHERE $tieuchi LIKE '%$tukhoa%'";
        $rs = mysqli_query($link, $sql);
        $students = array();
        while ($row = mysqli_fetch_array($rs)) {
            $students[] = new Entity_Student($row['id'], $row['name'], $row['age'], $row['university']);
        }
        mysqli_free_result($rs);
        mysqli_close($link);
        return $students;
    }
}
?>
```

### B. `Controller/C_Student.php` (Bản Sạch — Thin Dispatcher Điều Phối Trọn Bộ 5 Chức Năng & 8 File View)
*(Tái cấu trúc sạch từ mẫu `MVC_EXAMPLE1`: giữ nguyên `class Ctrl_Student` và điểm vào `invoke()` của thầy, nhưng tách rạch ròi `POST` vs `GET`, chia mỗi chức năng thành 1 phương thức `private` đơn nhiệm ngắn gọn và luôn gọi `exit;` sau `header("Location: ...")` — tuyệt đối tránh God Method `if / else if` dài ngoằng!)*

```php
<?php
include_once("../Model/M_Student.php");

class Ctrl_Student {
    private $modelStudent;

    public function __construct() {
        $this->modelStudent = new Model_Student();
    }

    // Thin Dispatcher: chi dinh tuyen theo HTTP Method, uy quyen xuong ham private
    public function invoke() {
        if ($_SERVER['REQUEST_METHOD'] === 'POST') {
            $this->handlePost();
            return;
        }
        $this->handleGet();
    }

    private function handlePost() {
        if (isset($_POST['btnInsert'])) {
            $this->handleInsert();
        } else if (isset($_POST['btnUpdate'])) {
            $this->handleUpdate();
        } else if (isset($_POST['btnSearch'])) {
            $this->handleSearch();
        } else {
            $this->redirect("C_Student.php");
        }
    }

    private function handleGet() {
        if (isset($_GET['stid'])) {
            $this->showDetail($_GET['stid']);
        } else if (isset($_GET['mod1'])) {
            $this->showInsertForm();
        } else if (isset($_GET['up'])) {
            $this->showUpdateForm($_GET['up']);
        } else if (isset($_GET['mod2'])) {
            $this->showUpdateList();
        } else if (isset($_GET['del'])) {
            $this->handleDelete($_GET['del']);
        } else if (isset($_GET['mod3'])) {
            $this->showDeleteList();
        } else if (isset($_GET['mod4'])) {
            $this->showSearchForm();
        } else {
            $this->showList();
        }
    }

    // --- Nhom ham GET: Hien thi View ---
    private function showList() {
        $studentList = $this->modelStudent->getAllStudent();
        include_once("../View/StudentList.html");
    }

    private function showDetail($id) {
        $student = $this->modelStudent->getStudentDetail($id);
        include_once("../View/StudentDetail.html");
    }

    private function showInsertForm() {
        include_once("../View/InsertStudent.html");
    }

    private function showUpdateList() {
        $studentList = $this->modelStudent->getAllStudent();
        include_once("../View/StudentListUpdate1.html");
    }

    private function showUpdateForm($id) {
        // Luon SELECT truc tiep tu DB theo ID (Quy tac Video 1)
        $student = $this->modelStudent->getStudentDetail($id);
        include_once("../View/UpdateStudent.html");
    }

    private function showDeleteList() {
        $studentList = $this->modelStudent->getAllStudent();
        include_once("../View/StudentListDelete2.html");
    }

    private function showSearchForm() {
        include_once("../View/SearchStudent.html");
    }

    // --- Nhom ham POST / Ghi du lieu ---
    private function handleInsert() {
        $this->modelStudent->insertStudent(
            $_POST['txtID'], $_POST['txtName'], $_POST['txtAge'], $_POST['txtUniversity']
        );
        $this->redirect("C_Student.php");
    }

    private function handleUpdate() {
        $this->modelStudent->updateStudent(
            $_POST['txtID'], $_POST['txtName'], $_POST['txtAge'], $_POST['txtUniversity']
        );
        $this->redirect("C_Student.php?mod2='1'");
    }

    private function handleDelete($id) {
        $this->modelStudent->deleteStudent($id);
        $this->redirect("C_Student.php?mod3='1'");
    }

    private function handleSearch() {
        $studentList = $this->modelStudent->searchStudent($_POST['rdoTieuChi'], $_POST['txtTuKhoa']);
        include_once("../View/StudentList3.html");
    }

    // Helper chuyen huong an toan (luon co exit; ngay sau header)
    private function redirect($url) {
        header("Location: " . $url);
        exit;
    }
}

$C_Student = new Ctrl_Student();
$C_Student->invoke();
?>
```

### C. 6 File View Còn Lại Trong `MVC_EXAMPLE1\View\` (Khớp Ảnh Demo Photo 18 & Photo 22 + Video 2a)
*(Lưu ý: `StudentList.html` và `StudentDetail.html` ở Mục 5.3; khi chạy bản an toàn PHP 8 ở trên, đổi vòng `for` trong `StudentList.html` thành `foreach ($studentList as $i => $st)`.)*

```php
<!-- 1. View/InsertStudent.html (khop giao dien Photo 18 Batch 5: "Form CHÈN THÔNG TIN MỚI") -->
<html>
<head><meta charset="UTF-8"/><title>Form CHÈN THÔNG TIN MỚI</title></head>
<body>
<form action="C_Student.php" method="post">
<table align="center">
    <caption><b>Chèn thông tin mới</b></caption>
    <tr><td>ID</td><td><input type="text" name="txtID" placeholder="nhập ID sinh viên"></td></tr>
    <tr><td>Name</td><td><input type="text" name="txtName" placeholder="nhập tên sinh viên"></td></tr>
    <tr><td>Age</td><td><input type="text" name="txtAge" placeholder="nhập tuổi"></td></tr>
    <tr><td>University</td><td><input type="text" name="txtUniversity" placeholder="nhập tên trường"></td></tr>
    <tr>
        <td></td>
        <td><input type="submit" name="btnInsert" value="OK"> <input type="reset" value="Reset"></td>
    </tr>
</table>
</form>
<p align="center"><a href="../index.php">Trang chủ</a></p>
</body>
</html>
```

```php
<!-- 2. View/StudentListUpdate1.html (khop giao dien Photo 22 Batch 5: link ?up=<id> + Age + School) -->
<html>
<head><meta charset="UTF-8"/><title>Danh sách sinh viên</title></head>
<body>
    <h2>Chọn sinh viên cần cập nhật:</h2>
    <?php
        $stt = 1;
        foreach ($studentList as $st) {
            // Ap dung chuan echo dep: boc bien/thuoc tinh trong { ... }
            echo "<p>{$stt}. <a href='?up={$st->id}'>{$st->name}</a><br>";
            echo "Age: {$st->age}<br>";
            echo "School: {$st->university}</p>";
            $stt++;
        }
    ?>
    <p><a href="../index.php">Trang chủ</a></p>
</body>
</html>
```

```php
<!-- 3. View/UpdateStudent.html (Khoa chinh ID bat buoc readonly theo Video 1!) -->
<html>
<head><meta charset="UTF-8"/><title>Cập nhật thông tin sinh viên</title></head>
<body>
<form action="C_Student.php" method="post">
<table align="center">
    <caption><b>Cập nhật sinh viên</b></caption>
    <tr><td>ID</td><td><input type="text" name="txtID" readonly value="<?php echo $student->id; ?>"></td></tr>
    <tr><td>Name</td><td><input type="text" name="txtName" value="<?php echo $student->name; ?>"></td></tr>
    <tr><td>Age</td><td><input type="text" name="txtAge" value="<?php echo $student->age; ?>"></td></tr>
    <tr><td>University</td><td><input type="text" name="txtUniversity" value="<?php echo $student->university; ?>"></td></tr>
    <tr>
        <td></td>
        <td><input type="submit" name="btnUpdate" value="OK"> <input type="reset" value="Reset"></td>
    </tr>
</table>
</form>
<p align="center"><a href="javascript:history.back()">Quay lại</a></p>
</body>
</html>
```

```php
<!-- 4. View/StudentListDelete2.html (Danh sach chon xoa) -->
<html>
<head><meta charset="UTF-8"/><title>Xóa sinh viên</title></head>
<body>
    <h2>Chọn sinh viên cần xóa:</h2>
    <?php
        $stt = 1;
        foreach ($studentList as $st) {
            // Linh dong giua { ... } va noi chuoi bang dau cham .
            echo "<p>{$stt}. {$st->name} ({$st->university}) - "
               . "<a href='?del={$st->id}' onClick=\"return confirm('Ban co chac muon xoa?')\">Xóa</a></p>";
            $stt++;
        }
    ?>
    <p><a href="../index.php">Trang chủ</a></p>
</body>
</html>
```

```php
<!-- 5. View/SearchStudent.html (Form tim kiem) -->
<html>
<head><meta charset="UTF-8"/><title>Tìm kiếm sinh viên</title></head>
<body>
<form action="C_Student.php" method="post">
    <h3>Tìm kiếm sinh viên</h3>
    <p>
        <input type="radio" name="rdoTieuChi" value="id"> ID
        <input type="radio" name="rdoTieuChi" value="name" checked> Name
        <input type="radio" name="rdoTieuChi" value="university"> University
    </p>
    <p>
        <input type="text" name="txtTuKhoa">
        <input type="submit" name="btnSearch" value="Search">
    </p>
</form>
<p><a href="../index.php">Trang chủ</a></p>
</body>
</html>
```

```php
<!-- 6. View/StudentList3.html (Danh sach ket qua tim kiem) -->
<html>
<head><meta charset="UTF-8"/><title>Kết quả tìm kiếm</title></head>
<body>
    <h2>Kết quả tìm kiếm sinh viên:</h2>
    <?php
        if (count($studentList) == 0) {
            echo "<p>Khong tim thay sinh vien nao!</p>";
        } else {
            $stt = 1;
            foreach ($studentList as $st) {
                echo "<p>{$stt}. <a href='?stid={$st->id}'>{$st->name}</a> - Age: {$st->age} - {$st->university}</p>";
                $stt++;
            }
        }
    ?>
    <p><a href="javascript:history.back()">Quay lại</a> | <a href="../index.php">Trang chủ</a></p>
</body>
</html>
```

---

# PHẦN 6: CHƯƠNG 4B — JAVA WEB: JSP, SERVLET, JDBC & MÔ HÌNH MVC JAVA

*(Nguồn: `CongNgheWeb_Session5.pdf` [tr. 1–35] + `Minh Hoạ JSP Có Kết Nối Cơ Sở Dữ Liệu MySQL.pdf` + `Minh hoạ ví dụ MVC.pdf` + Ảnh lớp ngày 16/11/2026: Batch 6 & Batch 7 — 31 ảnh + **Video 3 `02:57` Thầy Mai Văn Hà thực hành trực tiếp trên Eclipse Indigo + Tomcat v7.0**)*

## 6.1. Ngôn Ngữ Lập Trình JSP (Java Server Pages)

### 6.1.1. Giới thiệu & Cơ chế hoạt động (Session 5, tr. 1–5)
- **JSP** (*Java Server Pages*) là công nghệ phía máy chủ của Sun (cạnh tranh với ASP của Microsoft). Khác với Servlet phải viết Java và biên dịch thủ công, JSP viết như trang HTML có nhúng mã Java (`.jsp`) và được trình chủ tự biên dịch thành Servlet.
- **Cơ chế hoạt động (3 bước — Slide 4–5):**
  1. Web Browser gửi yêu cầu trang `.jsp` qua HTTP tới **Java Web Server** (`Tomcat`, `JRun`, `IPlanet`, `Java Web Server`).
  2. Trình chủ đọc trang `.jsp` từ đĩa cứng; **Trình diễn dịch JSP** diễn dịch mã Java trong `.jsp` thành **Servlet tạm**.
  3. Java Web Server triệu gọi Servlet tạm thực thi và trả **kết xuất thuần HTML** về Web Browser.

### 6.1.2. Toàn Bộ Cú Pháp Cơ Bản Của JSP (Session 5, tr. 6–17 + Bảng đen Batch 7)

| Thành phần | Cú pháp chuẩn | Công dụng & Lưu ý |
|---|---|---|
| **Scriptlet** | `<% mã Java %>` hoặc `<jsp:scriptlet>...</jsp:scriptlet>` | Chứa khối lệnh Java thông thường; in HTML bằng `out.println(...)` |
| **Expression** | `<%= biểu_thức %>` | Xuất trực tiếp giá trị biến/biểu thức ra HTML; **KHÔNG có dấu `;` ở cuối** |
| **Comment** | `//`, `/* ... */` (trong scriptlet)<br>`<%-- chú thích JSP --%>` | `<%-- --%>` bỏ qua hoàn toàn cả mã Java & HTML khi biên dịch (không gửi về trình duyệt) |
| **Declaration** | `<%! khai báo biến / phương thức %>` | Khai báo biến hoặc phương thức phạm vi toàn trang JSP |
| **Page Directive** | `<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>`<br>`<%@ page import="java.sql.*" %>` | Cấu hình trang JSP và `import` các gói/lớp Java |
| **Nhúng tĩnh** | `<%@ include file="URL or Filepath" %>` | Giống `#include` trong C: gộp **mã nguồn tĩnh** vào trang hiện hành trước khi biên dịch |
| **Nhúng động** | `<jsp:include page="filename" flush="true" />` | Gộp **kết quả kết xuất** tại thời điểm chạy của trang JSP/Servlet/HTML khác |
| **Chuyển tiếp (Forward)** | `<jsp:forward page="Page3.jsp" />` hoặc<br>`RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");`<br>`rd.forward(request, response);` | Chuyển quyền xử lý **nội bộ phía server** trong cùng 1 request: **GIỮ NGUYÊN** URL trên trình duyệt, giữ nguyên `request.getParameter(...)` và `request.setAttribute(...)` |
| **Chuyển hướng (Redirect)** | `response.sendRedirect("login.jsp");` | Chuyển hướng sang trang mới (trình duyệt tạo request mới): **KHÔNG mang theo** tham số/thuộc tính của `request` hiện hành |

### 6.1.3. 5 Đối Tượng Mặc Định (Implicit Objects) Của JSP (Session 5, tr. 18–23)

1. **`out`** *(slide ghi `PrintWriter`, chuẩn JSP là `JspWriter`)*: xuất dữ liệu về client (`out.println("Result " + 7*3);`).
2. **`request`** (`HttpServletRequest`): lấy tham số client gửi lên bằng `request.getParameter("username")`; gắn/đọc dữ liệu truyền qua `forward` bằng `request.setAttribute("key", obj)` và `request.getAttribute("key")`.
3. **`session`** (`HttpSession`): theo dõi phiên làm việc và lưu biến dùng xuyên suốt nhiều trang JSP.
   - *Slide cũ (tr. 21)* viết `session.putValue("NGAY", NGAY)` / `session.getValue("NGAY")` *(đã lỗi thời)*.
   - **Chuẩn thực tế thầy dùng trên lớp (`JSPSample1`):** **`session.setAttribute("temp", temp);`** và **`(String)session.getAttribute("temp");`**.
4. **`response`** (`HttpServletResponse`): phản hồi về trình duyệt — `response.sendRedirect("...")`, `response.setContentType("text/html")`, `response.getWriter()`, `response.getOutputStream()`.
5. **`exception`**: chỉ tồn tại trong trang xử lý lỗi (`errorPage`, khai báo `<%@ page isErrorPage="true" %>`).

---

## 6.2. Truy Xuất CSDL Bằng JDBC Trong Java (4 Kiểu Driver & 5 Bước Kết Nối)

### 6.2.1. 4 Kiểu JDBC Driver (Session 5, tr. 24–28)
1. **Kiểu 1 — JDBC-ODBC Bridge:** Qua trung gian ODBC của Windows (`sun.jdbc.odbc.JdbcOdbcDriver`, `jdbc:odbc:...` — đã bị xóa từ JDK 8).
2. **Kiểu 2 — Native API Driver:** Kết nối trực tiếp trình điều khiển đặc thù của HQTCSDL (nhanh hơn kiểu 1).
3. **Kiểu 3 — Middleware / Network Protocol Driver:** Client dùng driver gọn nhẹ gọi qua ứng dụng trung gian (middleware) trên server.
4. **Kiểu 4 — Pure Java Driver (Thin Driver):** Thuần Java kết nối trực tiếp tới HQTCSDL ở xa (VD: `mysql-connector-java-bin.jar` thầy dùng trên lớp!).

### 6.2.2. Bảng 5 Bước Kết Nối CSDL Bằng JDBC (Trích nguyên văn từ Slide trên lớp `IMG_1794801092213`)

| Bước | Mô tả (Description) | Lớp/Giao diện (`java.sql`) | Phương thức (Methods) |
|---|---|---|---|
| **1** | **Load JDBC Driver** | `java.lang.Class` | `Class.forName(...)` |
| **2** | **Establish a DB connection** | `java.sql.Connection`<br>`java.sql.DriverManager` | `DriverManager.getConnection(...)` → `Connection` |
| **3** | **Create & execute SQL statements** | `java.sql.Statement`<br>`java.sql.PreparedStatement`<br>`java.sql.CallableStatement` | `execute(...)`<br>`executeQuery(...)` → `SELECT` (trả `ResultSet`)<br>`executeUpdate(...)` → `INSERT`/`UPDATE`/`DELETE` (trả `int`) |
| **4** | **Process the results** | `java.sql.ResultSet` | `first()`, `last()`, `next()`, `previous()`, `getXXX(...)` |
| **5** | **Close** | `ResultSet`, `Statement`, `Connection` | `close()` |

### 6.2.3. Quy Trình 8 Bước Tạo Dynamic Web Project, Tạo File JSP & Thêm JDBC Driver Chuẩn Thầy (Từ Video 3 — `00:00` ĐẾN `02:57`)
*(Kiến thức thao tác thực chiến hoàn toàn mới từ Video 3, không có trong các tệp PDF!)*

1. **Khởi chạy Eclipse & giữ Workspace (`00:00–00:12`):** Chạy bản **Eclipse Indigo (Java EE)** giải nén portable (`D:\eclipse\eclipse.exe`), chọn Workspace (`D:\eclipse\workspace`). Thầy nhắc: *"Toàn bộ project mình nằm trong workspace hết nha, các bạn nhớ lưu lại."*
2. **Mở Wizard tạo dự án (`00:49–01:04`):** Chọn **`File → New → Other... → Web → Dynamic Web Project → Next >`** *(thầy cố tình hướng dẫn đi đường `Other...` để sinh viên vẫn tìm được kể cả khi đang mở nhầm Perspective `Java` thay vì `Java EE`)*.
3. **Cấu hình tên & Runtime (`01:05–01:24`):**
   - `Project name:` đặt tùy ý không trùng (VD: `JSPSample555`).
   - `Target runtime:` **`Apache Tomcat v7.0`**.
   - `Dynamic web module version:` **`3.0`**.
   - **KHÔNG bấm `Finish` ngay** — bắt buộc bấm **`Next >`**!
4. **Màn hình bước 2 — `Java` (`01:25–01:27`):** Giữ mặc định `Source folders on build path: src`, `Default output folder: build\classes` → bấm **`Next >`**.
5. **Màn hình bước 3 — `Web Module` (`01:28–01:32` — BƯỚC DỄ QUÊN NHẤT!):**
   - `Content directory:` `WebContent`.
   - **CHỦ ĐỘNG TÍCH CHỌN `[x] Generate web.xml deployment descriptor`** *(vì Dynamic Web Module 3.0 mặc định bỏ tích ô này!)* → bấm **`Finish`**.
6. **Tạo các trang JSP (`01:41–02:14`):** Mở rộng dự án → chuột phải vào **`WebContent → New → JSP File`** → lần lượt tạo `login.jsp`, `checkLogin.jsp`, `welcome.jsp`.
7. **Đổi bảng mã từ `ISO-8859-1` sang `UTF-8`:** Template mặc định Eclipse sinh ra ghi `charset=ISO-8859-1` và `pageEncoding="ISO-8859-1"`; phải đổi cả `<%@ page ... %>` và `<meta http-equiv="Content-Type" ...>` sang **`UTF-8`** như toàn bộ các file mẫu trong `JSPSample1`.
8. **⚠️ CẢNH BÁO BẮT BUỘC VỀ THƯ VIỆN MYSQL JDBC (`02:26–02:38`):** Trỏ chuột trực tiếp vào tệp **`mysql-connector-java-bin.jar`** trong `JSPSample1`, Thầy Mai Văn Hà nhấn mạnh: *"Nhớ nè! Khi mà chạy cái nối với MySQL á, là phải có thư viện add vô nghe chưa! Java kết nối với MySQL nè!"* (đặt file `.jar` vào `WebContent/WEB-INF/lib/` và/hoặc Build Path để Tomcat nạp được `com.mysql.jdbc.Driver`).

> **Lộ trình giảng dạy Java Web xác nhận từ bảng phấn & Project Explorer (Video 3, `00:53–01:02`):**
> `JSP thuần (login/checkLogin/welcome — "Chi pheo", "193 NL Bằng")` → `JSP + MySQL JDBC (login1/checkLogin1/welcome1)` → **`Session & Cookies.`** → `Mô hình MVC (M_Student ↔ Database, E_Student, dự án MVCSample)`.

---

## 6.3. Full Code Mẫu 1 — JSP Model 1 (`JSPSample` & `JSPSample1`: Hardcode vs MySQL JDBC)

*(Nguồn: `Minh Hoạ JSP Có Kết Nối Cơ Sở Dữ Liệu MySQL.pdf` + Ảnh lớp Eclipse/EditPlus Batch 6 & 7 + **Video 3 xác minh 100% nguyên văn từng dòng**)*

### Luồng hoạt động trên bảng đen (`IMG_1794802391415`):
```text
login.jsp (set session "temp", form POST username/password)
    │
    ▼
checkLogin.jsp (nhận username/password, đặt address="192/193 Nguyen Luong Bang", kiểm tra DB DULIEU bảng admin)
    ├── Đúng ──► request.setAttribute("address", address) + rd.forward(request, response) ──► welcome.jsp (URL giữ nguyên!)
    └── Sai  ──► response.sendRedirect("login.jsp") ──► quay lại login.jsp
```

### File 1: `WebContent/login1.jsp` (Nguyên văn lớp học; đổi `checkLogin1.jsp` → `checkLogin.jsp` ở bản PDF)
```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Login Screen</title>
</head>
<body>
    <%
        String temp = "temp";
        session.setAttribute("temp", temp);
    %>
    <form name=form1 action="checkLogin1.jsp" method="post">
        Username: <input type="text" name="username" />
        Password: <input type="password" name="password" />
        <input type="submit" value="Login" />
        <input type="reset" value="Reset" />
    </form>
</body>
</html>
```

### File 2A: `WebContent/checkLogin.jsp` (Bản hardcode minh họa `forward` / `sendRedirect` trên lớp)
```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    String address = "193 Nguyen Luong Bang";

    // Truy cap vao DB de kiem thu username va password co dung hay ko?
    if ("Chi pheo".equals(username) && (!"abc".equals(password))) {
        // Thanh cong: Di ve trang welcome.jsp
        request.setAttribute("address", address);
        RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
        rd.forward(request, response);
    } else {
        // That bai: Di ve trang login.jsp
        response.sendRedirect("login.jsp");
    }
%>
```
*(Ghi chú kiểm chứng nguyên văn từ Video 3 `02:42`: Đặt hằng chuỗi bên trái `"Chi pheo".equals(username)` là thói quen hay của thầy giúp tránh `NullPointerException` khi `username == null`. Dấu phủ định `!` trong `!"abc".equals(password)` là **nguyên văn trên màn hình Eclipse của thầy** [mật khẩu khác `"abc"` mới qua — thầy sửa để thử nhánh]; khi viết đăng nhập thật dùng `"abc".equals(password)` không có `!`.)*

### File 2B: `WebContent/checkLogin1.jsp` (Bản kết nối MySQL JDBC — nguyên văn PDF & lớp học)
```jsp
<%@ page language="java" import="javax.servlet.RequestDispatcher" %>
<%@ page language="java" import="javax.servlet.ServletException" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="java.sql.Connection" %>
<%@page import="java.sql.*" %>
<%@page import="java.sql.DriverManager" %>
<%@page import="java.sql.Statement" %>
<%@page import="java.sql.ResultSet" %>
<%@page import="java.sql.ResultSetMetaData" %>

<%
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    String address = "193 Nguyen Luong Bang"; // Ban PDF ghi "192 Nguyen Luong Bang"
    // Truy cap vao DB de kiem thu username va password co dung hay ko?
    boolean ktra = false;
    try {
        Class.forName("com.mysql.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/DULIEU","root","");
        Statement sm = conn.createStatement();
        String sql = "SELECT * FROM admin";
        ResultSet rs = sm.executeQuery(sql);
        while(rs.next()){
            if((username.equals(rs.getString(1)) && password.equals(rs.getString(2)))) {
                ktra = true; break;
            }
        }
    } catch (Exception e) {System.out.print(e);}

    if (ktra==true) {
        // Thanh cong: Di ve trang welcome.jsp
        request.setAttribute("address", address);
        RequestDispatcher rd = request.getRequestDispatcher("welcome1.jsp");
        rd.forward(request, response);
    } else {
        // That bai: Di ve trang login.jsp
        response.sendRedirect("login1.jsp");
    }
%>
```

### File 3: `WebContent/welcome1.jsp` (Đọc đồng thời 3 cơ chế truyền dữ liệu)
```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Welcome Screen</title>
</head>
<body>
    <%
        String username = request.getParameter("username");
        String address = (String)request.getAttribute("address");
        String temp = (String)session.getAttribute("temp");
    %>
    Welcome= <%=username%>! <br>
    You are living at= <%=address%> <br>
    Temp = <%=temp%>
</body>
</html>
```

---

## 6.4. Kiến Trúc Java MVC (Model 2) — Lý Thuyết & 7 NGUYÊN TẮC BẮT BUỘC

*(Nguồn: 4 Slide chiếu trên lớp ngày 16/11/2026 `IMG_1794801092377`–`...2408` — KIẾN THỨC CỐT LÕI KHÔNG CÓ TRONG CÁC FILE PDF!)*

### Sơ đồ hoạt động của mô hình MVC Java:
```mermaid
flowchart LR
    Browser["BROWSER"]
    Controller["Controller\n(Servlet)"]
    View["View\n(JSP)"]
    subgraph Model["Model"]
        BO["Model.BO"]
        DAO["Model.DAO"]
        Bean["Model.Bean"]
    end
    DB[("Database")]

    Browser -- "Request (GET/POST)" --> Controller
    Controller <--> BO
    BO <--> DAO
    DAO -- "Lấy dữ liệu, truy vấn" --> DB
    DB -- "Trả về dữ liệu" --> DAO
    Controller --> View
    View -- "Response" --> Browser
    Controller -.-> Bean
    BO -.-> Bean
    DAO -.-> Bean
    View -.-> Bean
```

### Nhiệm vụ các tầng trong Java MVC:
- **Model** (tách riêng logic & dữ liệu khỏi hiển thị):
  - **`Model.Bean`**: Chứa các thực thể, dữ liệu `private`, kèm phương thức `set`/`get`.
  - **`Model.DAO`** (*Data Access Object*): Thực hiện mọi công việc liên quan đến CSDL (kết nối, lấy dữ liệu, truy vấn, chỉnh sửa, xóa trực tiếp với Database).
  - **`Model.BO`** (*Business Object*): Truyền yêu cầu từ Servlet qua DAO, lấy dữ liệu từ DAO về cho Servlet, **và xử lý toàn bộ các yêu cầu nghiệp vụ**.
- **View (`JSP`)**: Trả kết quả hiển thị cho người dùng.
- **Controller (`Servlet`)**: Nhận yêu cầu từ người dùng → gọi BO → nhận kết quả từ BO → chọn View và điều hướng trả về.

### 3 Đặc Điểm Bắt Buộc Của JavaBeans (`Model.Bean`):
1. Tất cả thuộc tính (*properties*) **bắt buộc khai báo `private`**.
2. Truy xuất thuộc tính qua phương thức `getTênThuộcTính()` và `setTênThuộcTính(...)`; nếu kiểu **`boolean`** thì đổi `get` thành **`isTênThuộcTính()`** (VD: `isAlive()`).
3. **Bắt buộc phải có một constructor không tham số** để khởi tạo object an toàn kể cả khi chưa cập nhật giá trị thuộc tính.

### 🔥 7 NGUYÊN TẮC VÀNG (CÁC CHÚ Ý BẮT BUỘC CỦA MÔ HÌNH MVC — Slide `IMG_1794801092408`):
1. **Bean** chứa các thực thể, có thể sử dụng ở bất cứ nơi nào cần thiết: `DAO`, `BO`, `JSP`, `Servlet`, `Bean`.
2. Các kết nối đến **Database chỉ thực hiện ở `DAO`**, các tầng khác không liên quan đến database.
3. **`DAO` chỉ cho phép gọi từ `BO`**, các nơi khác không được gọi `DAO`.
4. **`BO` chỉ cho phép gọi từ `Controller (Servlet)`**, các nơi khác không được gọi `BO`.
5. **`Servlet`** chỉ chứa nhiệm vụ **nhận dữ liệu, trả dữ liệu và điều hướng**; mọi **xử lý nghiệp vụ đặt ở `BO`**.
6. **`JSP` chỉ nhận dữ liệu từ `Servlet`**, tuyệt đối **không được sử dụng `BO` và `DAO`** để lấy dữ liệu.
7. **Không được trực tiếp gọi trang `JSP`**, mà phải **thông qua `Servlet`**.

---

## 6.5. Full Code Mẫu 2 — Java Servlet/JSP MVC (`MVCSample` — Nguyên Văn Từ PDF & Lớp Học)

### Cấu trúc Dynamic Web Project `MVCSample` (Eclipse Java EE + Tomcat):
```text
MVCSample/
├── src/
│   ├── controller/
│   │   └── CheckLoginServlet.java
│   ├── model/
│   │   ├── bean/
│   │   │   └── Wife.java
│   │   ├── bo/
│   │   │   └── CheckLoginBO.java
│   │   └── dao/
│   │       └── CheckLoginDAO.java
└── WebContent/
    ├── META-INF/
    ├── WEB-INF/
    ├── login.jsp
    └── welcome.jsp
```

### File 1: `WebContent/login.jsp`
```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Login page</title>
</head>
<body>
    <form action="CheckLoginServlet" method="post">
        Username: <input type="text" name="userName"/>
        Password: <input type="password" name="password"/>
        <input type="submit" value="Login" />
    </form>
</body>
</html>
```
*(Ghi chú: Bản PDF gốc để `ISO-8859-1`; khi làm dự án tiếng Việt đổi thành `UTF-8` như `JSPSample1`.)*

### File 2: `src/controller/CheckLoginServlet.java`
```java
package controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.bean.Wife;
import model.bo.CheckLoginBO;

@WebServlet("/CheckLoginServlet")
public class CheckLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {
        String destination = null;

        String userName = request.getParameter("userName");
        String password = request.getParameter("password");

        CheckLoginBO checkLoginBO = new CheckLoginBO();
        ArrayList<Wife> wifeArray = null;

        if (checkLoginBO.isValidUser(userName, password)) {
            wifeArray = checkLoginBO.getWifeList(userName);
            request.setAttribute("wifeArray", wifeArray);
            destination = "/welcome.jsp";
            RequestDispatcher rd = getServletContext().getRequestDispatcher(destination);
            rd.forward(request, response);
        } else {
            destination = "/login.jsp";
            RequestDispatcher rd = getServletContext().getRequestDispatcher(destination);
            rd.forward(request, response);
        }
    }
}
```

### File 3: `src/model/bo/CheckLoginBO.java`
```java
package model.bo;

import java.util.ArrayList;
import model.bean.Wife;
import model.dao.CheckLoginDAO;

public class CheckLoginBO {
    CheckLoginDAO checkLoginDAO = new CheckLoginDAO();

    public boolean isValidUser(String userName, String password) {
        return checkLoginDAO.isExistUser(userName, password);
    }

    public ArrayList<Wife> getWifeList(String userName) {
        return checkLoginDAO.getWifeList(userName);
    }
}
```

### File 4: `src/model/dao/CheckLoginDAO.java`
```java
package model.dao;

import java.util.ArrayList;
import model.bean.Wife;

public class CheckLoginDAO {
    public boolean isExistUser(String userName, String password) {
        // Connect vao Database lam mo so viec
        // Tat ca nhung cau SQL deu phai dat o DAO
        return true;
    }

    public ArrayList<Wife> getWifeList(String userName) {
        ArrayList<Wife> result = new ArrayList<Wife>();
        // Connect vao Database lam mo so viec
        Wife wife = new Wife();
        wife.setName("Thi No");
        wife.setAddress("Lo gach");
        wife.setAlive(false);
        result.add(wife);

        wife = new Wife();
        wife.setName("Chi Pheo");
        wife.setAddress("Ho ca");
        wife.setAlive(true);
        result.add(wife);

        return result;
    }
}
```

### File 5: `src/model/bean/Wife.java`
```java
package model.bean;

public class Wife {
    private String name;
    private String address;
    private boolean alive;

    public Wife() {
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public boolean isAlive() {
        return alive;
    }
    public void setAlive(boolean alive) {
        this.alive = alive;
    }
}
```

### File 6: `WebContent/welcome.jsp`
```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page language="java" import="java.util.ArrayList" %>
<%@ page language="java" import="model.bean.Wife" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Welcome</title>
</head>
<body>
    <table>
        <%
            ArrayList<Wife> wifeArray = (ArrayList<Wife>)request.getAttribute("wifeArray");
            for (int i = 0; i < wifeArray.size(); i++) {
        %>
            <tr>
                <td><%= wifeArray.get(i).getName()%></td>
                <td><%= wifeArray.get(i).getAddress()%></td>
                <td><%= wifeArray.get(i).isAlive()%></td>
            </tr>
        <% } %>
    </table>
</body>
</html>
```

---

## 6.6. Bộ Code Mẫu Hoàn Chỉnh Java MVC Model 2 + MySQL JDBC Thật (CRUD + Session + `web.xml`) *(🧩 Hoàn thiện 100% theo 7 Nguyên Tắc MVC, 5 Bước JDBC & Video 3)*

> **Ghi chú minh bạch nguồn:** Trong `Minh hoạ ví dụ MVC.pdf` (Mục 6.5), `CheckLoginDAO.java` mới là bản khung chưa kết nối MySQL thật. Bộ code mẫu dưới đây hoàn thiện đầy đủ kết nối **MySQL JDBC 5 bước** + **CRUD + Tìm kiếm + Kiểm tra Session** trên bảng `sinhvien(id, name, age, university)` theo đúng 100% **7 nguyên tắc vàng MVC** và phong cách `MVCSample` của giảng viên.

### File 1: `src/model/bean/Student.java` (Chuẩn 3 đặc điểm JavaBeans)
```java
package model.bean;

public class Student {
    private int id;
    private String name;
    private int age;
    private String university;

    // Bat buoc co constructor khong tham so (Dac diem #3 cua JavaBeans)
    public Student() {
    }

    public Student(int id, String name, int age, String university) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.university = university;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }
}
```

### File 2: `src/model/dao/DBConnect.java` (Đặt trong `model.dao` — Luật #2: chỉ DAO chạm CSDL)
```java
package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Buoc 1: Load JDBC Driver (Connector/J 5.x nhu Video 3 dung com.mysql.jdbc.Driver;
            //         Connector/J 8.x doi thanh com.mysql.cj.jdbc.Driver)
            Class.forName("com.mysql.jdbc.Driver");
            // Buoc 2: Establish a DB connection
            String url = "jdbc:mysql://localhost:3306/DULIEU?useUnicode=true&characterEncoding=UTF-8";
            conn = DriverManager.getConnection(url, "root", "");
        } catch (Exception e) {
            System.out.print(e);
        }
        return conn;
    }
}
```

### File 3: `src/model/dao/StudentDAO.java` (100% câu lệnh SQL đặt tại DAO — đủ 5 bước JDBC)
```java
package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.bean.Student;

public class StudentDAO {
    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<Student>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            String sql = "SELECT * FROM sinhvien";
            ps = conn.prepareStatement(sql);              // Buoc 3
            rs = ps.executeQuery();
            while (rs.next()) {                           // Buoc 4
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setAge(rs.getInt("age"));
                s.setUniversity(rs.getString("university"));
                list.add(s);
            }
        } catch (Exception e) {
            System.out.print(e);
        } finally {                                       // Buoc 5: Close
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
        return list;
    }

    // Truy van truc tiep DB theo khoa chinh khi mo form Cap nhat (Quy tac Video 1!)
    public Student getStudentById(int id) {
        Student s = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBConnect.getConnection();
            String sql = "SELECT * FROM sinhvien WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                s = new Student(rs.getInt("id"), rs.getString("name"),
                                rs.getInt("age"), rs.getString("university"));
            }
        } catch (Exception e) {
            System.out.print(e);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
        return s;
    }

    public boolean insertStudent(Student s) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnect.getConnection();
            String sql = "INSERT INTO sinhvien(id, name, age, university) VALUES(?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getUniversity());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.print(e);
            return false;
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

    public boolean updateStudent(Student s) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnect.getConnection();
            String sql = "UPDATE sinhvien SET name=?, age=?, university=? WHERE id=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getUniversity());
            ps.setInt(4, s.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.print(e);
            return false;
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

    public boolean deleteStudent(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBConnect.getConnection();
            String sql = "DELETE FROM sinhvien WHERE id=?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.print(e);
            return false;
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}
```

### File 4: `src/model/bo/StudentBO.java` (Luật #3 & #5: Chỉ BO gọi DAO & giữ xử lý nghiệp vụ)
```java
package model.bo;

import java.util.ArrayList;
import model.bean.Student;
import model.dao.StudentDAO;

public class StudentBO {
    StudentDAO studentDAO = new StudentDAO();

    public ArrayList<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public Student getStudentById(int id) {
        return studentDAO.getStudentById(id);
    }

    // Nghiep vu kiem tra hop le dat tai BO (khong dat tai Servlet hay JSP!)
    public boolean insertStudent(Student s) {
        if (s.getName() == null || s.getName().trim().equals("") || s.getAge() <= 0) {
            return false;
        }
        return studentDAO.insertStudent(s);
    }

    public boolean updateStudent(Student s) {
        if (s.getName() == null || s.getName().trim().equals("") || s.getAge() <= 0) {
            return false;
        }
        return studentDAO.updateStudent(s);
    }

    public boolean deleteStudent(int id) {
        return studentDAO.deleteStudent(id);
    }
}
```

### File 5: `src/controller/StudentServlet.java` (Luật #4, #5, #7: Chỉ gọi BO, kiểm tra Session & điều hướng)
```java
package controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bean.Student;
import model.bo.StudentBO;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) action = "list";

        StudentBO studentBO = new StudentBO();

        if ("detail".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Student student = studentBO.getStudentById(id);
            request.setAttribute("student", student);
            RequestDispatcher rd = getServletContext().getRequestDispatcher("/studentDetail.jsp");
            rd.forward(request, response);
        } else if ("editForm".equals(action)) {
            // Kiem tra dang nhap bang HttpSession truoc khi cho sua
            HttpSession session = request.getSession();
            if (session.getAttribute("userName") == null) {
                response.sendRedirect("login.jsp");
                return;
            }
            // Truy van truc tiep DB lay du lieu moi nhat (Quy tac Video 1!)
            int id = Integer.parseInt(request.getParameter("id"));
            Student student = studentBO.getStudentById(id);
            request.setAttribute("student", student);
            RequestDispatcher rd = getServletContext().getRequestDispatcher("/updateStudent.jsp");
            rd.forward(request, response);
        } else if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("txtID"));
            String name = request.getParameter("txtName");
            int age = Integer.parseInt(request.getParameter("txtAge"));
            String university = request.getParameter("txtUniversity");
            studentBO.updateStudent(new Student(id, name, age, university));
            // Sau khi ghi DB -> dung sendRedirect ve trang danh sach
            response.sendRedirect("StudentServlet?action=list");
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            studentBO.deleteStudent(id);
            response.sendRedirect("StudentServlet?action=list");
        } else {
            ArrayList<Student> studentList = studentBO.getAllStudents();
            request.setAttribute("studentList", studentList);
            RequestDispatcher rd = getServletContext().getRequestDispatcher("/studentList.jsp");
            rd.forward(request, response);
        }
    }
}
```

### File 6: `WebContent/WEB-INF/web.xml` (Sinh ra khi tích `[x] Generate web.xml` ở Bước 5 Video 3)
```xml
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="http://java.sun.com/xml/ns/javaee" version="3.0">
    <display-name>Website_Fastfood_Online</display-name>
    <welcome-file-list>
        <!-- Dieu huong mac dinh vao Servlet trang chu (tuan thu Luat #7 MVC) -->
        <welcome-file>HomeServlet</welcome-file>
    </welcome-file-list>
</web-app>
```

---

# PHẦN 7: CHƯƠNG 5 — CÀI ĐẶT & CẤU HÌNH WEB SERVER (PHẠM VI HỌC THỰC TẾ)

*(Nguồn: `CongNgheWeb_Session5.pdf` [tr. 36–65] + Ảnh & Video lớp học XAMPP 1–2 và Eclipse/Tomcat Video 3)*

## 7.1. Môi Trường Triển Khai Thực Tế Trên Lớp (Xác Minh Từ Video 1, 2a, 2b, 3)
- **Nhánh PHP (Video 1, 2a, 2b):** **XAMPP** (`E:\xampp\xampp-control.exe`, bản trên máy thầy chạy `Apache/2.2.17 (Win32)`, `PHP/5.3.4`, `phpMyAdmin 3.3.9`, MySQL `localhost`, user `root`, mật khẩu rỗng `""`, collation `utf8_unicode_ci` / `utf8_general_ci`, database dùng chung `dulieu` gồm 5 bảng `admin`, `nhanvien`, `phongban`, `sinhvien`, `table1`). Mã nguồn đặt trong `E:\xampp\htdocs\<TenDuAn>`, soạn thảo bằng **EditPlus**, chạy tại `http://localhost/<TenDuAn>/...`. *(Sinh viên cài XAMPP hiện đại PHP 7/8 cần đổi toàn bộ `mysql_*` → `mysqli_*`.)*
- **Nhánh Java (Video 3):** **Eclipse Indigo for Java EE Developers** (bản giải nén portable `D:\eclipse\eclipse.exe`, Workspace `D:\eclipse\workspace`) + **Apache Tomcat v7.0** (cổng mặc định `8080`, chạy `http://localhost:8080/<TenDuAn>/...`), dự án kiểu **Dynamic Web Project** (`Dynamic web module version: 3.0`, `src/` + `WebContent/`, **nhớ tích `Generate web.xml deployment descriptor`**), đổi encoding JSP từ `ISO-8859-1` → **`UTF-8`**, và **bắt buộc thêm thư viện `mysql-connector-java-bin.jar`** (đặt trong `WebContent/WEB-INF/lib/` hoặc Build Path).

## 7.2. Web Server Allaire JRun 3.1 *(CHỈ CÓ TRONG SLIDE PDF — KHÔNG HỌC TRÊN LỚP)*

> [!NOTE]
> **PHẠM VI MÔN HỌC — KHÔNG SỬ DỤNG TRONG DỰ ÁN & VẤN ĐÁP:**
> Nội dung **Allaire JRun 3.1** dưới đây chỉ có trong tệp PDF `CongNgheWeb_Session5.pdf` (tr. 36–55), **KHÔNG được giảng dạy trên lớp** (trên lớp triển khai thực tế bằng **XAMPP Apache** và **Apache Tomcat** ở Mục 7.1). Loại hoàn toàn khỏi dự án `Website_Fastfood_Online` và phạm vi vấn đáp.

- **Các Java Web Server liệt kê:** `Java Web Server`, `Tomcat`, `IPlanet`, `JRun`.
- **JRun 3.1** (viết bằng Java, chạy đa nền tảng Windows/Unix/Linux, yêu cầu cài **JDK** và **JRE** trước):
  - **2 cổng mặc định:** Cổng **`8100`** (dịch vụ Web thông thường), Cổng **`8000`** (quản trị **JMC** — *JRun Management Console*: `http://localhost:8000/security/login.jsp`, tài khoản `admin`).
  - **11 thư mục chuẩn của JRun:** `/bin`, `/connectors`, `/docs`, `/lib`, `/lib/ext` (`servlet.jar`, `ejb.jar`), `/logs`, `/samples`, `/servers`, `/servers/lib`, `/servlets`, `/uninst`.
  - **Cấu hình JRun Default Web Server:** `Web Server Address: *`, `Client IP filter: *`, `Web Server Port: 8100`, `Idle thread timeout: 300`, `Minimum thread count: 1`, `Maximum active/concurrent request: 100`, `JRun Web Server: on`.
  - **Chạy nhiều Web Server trên 1 máy:** Được phép miễn là **khác số hiệu cổng (Port)**; tạo mới bằng `Add a server`.
  - **Quản trị Web Application (Create / Edit / Remove):** VD tạo `DATN` (`URL: /DATN`, `Root Dir: C:\DATN`, truy cập `http://localhost:8100/DATN/Jsp/index.jsp`) — **bắt buộc khởi động lại (restart) JRun Server** sau khi thêm/sửa/xóa.
  - **Quản lý User JMC:** `Manage JMC Users` → nhập Username, Password, phân quyền (`All servers`, `JRun Admin Server`, `JRun Default Server`) → `Update JMC Users`.
  - **3 file Log trong `[Jrun_Home]\logs`:**
    1. `default-err.log`: lỗi JRun trong quá trình dịch.
    2. `default-event.log` *(slide ghi `default-even.log`)*: lỗi trong quá trình truy xuất tài nguyên của Java.
    3. `default-out.log`: lỗi liên quan đến môi trường bên ngoài (VD: gửi tới địa chỉ không tồn tại).

## 7.3. Cơ Chế Connection Pool *(CHỈ CÓ TRONG SLIDE PDF — KHÔNG HỌC TRÊN LỚP)*

> [!NOTE]
> **PHẠM VI MÔN HỌC — KHÔNG SỬ DỤNG TRONG DỰ ÁN & VẤN ĐÁP:**
> Nội dung **Connection Pool** dưới đây chỉ có trong tệp PDF `CongNgheWeb_Session5.pdf` (tr. 56–64), **KHÔNG được giảng dạy trên lớp**. Dự án `Website_Fastfood_Online` kết nối CSDL theo đúng **5 bước JDBC chuẩn bài giảng** (`DBConnect.getConnection()` → đóng đủ `rs`/`ps`/`conn` trong `finally`), **KHÔNG** triển khai Connection Pool.

- **Mục đích:** Mở kết nối CSDL tốn nhiều thời gian và tài nguyên. **Connection Pool** cho phép mở kết nối một lần và **chia sẻ / tái sử dụng** giữa các trang JSP/Servlet. Khi dùng xong không đóng hẳn kết nối mà **trả về ngăn xếp/hàng đợi (Pool)** để phiên sau dùng lại.
- **Giao tiếp Java minh họa (`IconnectionPool` — Slide 58):**
  ```java
  // Interface dinh nghia cac phuong thuc co ban cung cap va chia se ket noi
  public interface IconnectionPool {
      public Connection getConnection() throws SQLException;
      public void releaseConnection(Connection conn) throws SQLException;
  }
  ```
- **Cấu hình Data Source Pool trên Web Server (JMC — 4 bước Wizard):**
  - Bước 1: Chọn `RDBMS Server Name` (VD `JDBC to ODBC Bridge`), đặt `Data Source Name` và `Description`.
  - Bước 2: Nhập `Server User`, `Server Password`, `Database Name`.
  - Bước 3 (`Advanced Configuration`): Bật checkbox **`Pooling`**, cấu hình `Timeout (min): 5`, `Interval (sec): 60`.
  - Bước 4: Kiểm tra Driver & URL (`Verify`) → `Done` (lưu ý thêm file `.jar` driver vào classpath).

---

# PHẦN 8: "DNA PHONG CÁCH GIẢNG VIÊN", BẢNG LỖI SLIDE & KHUNG ÁP DỤNG CHO `Website_Fastfood_Online`

## 8.1. Tóm Tắt "DNA Phong Cách Code" Của Giảng Viên (Để AI Bắt Chước Đúng 100%)

| Tiêu chí | Phong cách PHP Thủ tục (`QuanLyNSPB`) | Phong cách PHP MVC (`MVC_EXAMPLE` / `MVC_EXAMPLE1`) | Phong cách Java MVC (`MVCSample`) |
|---|---|---|---|
| **CSDL & Kết nối** | `localhost`, `root`, `""`, DB `DULIEU` (5 bảng dùng chung), dùng `mysqli_*` thủ tục (`$link` / `$bienketnoi`, `$rs`, `$row`) | `localhost`, `root`, `""`, DB `DULIEU`, dùng `mysqli_*` thủ tục trong `Model/M_*.php` | `jdbc:mysql://localhost:3306/<DB>`, `root`, `""`, `Connection conn`, `Statement sm`, `ResultSet rs`, đặt **100% trong `model.dao`**, nhớ add `mysql-connector-java-bin.jar` |
| **Đặt tên thư mục & file** | `database/`, `html/`, `images/`, `require_include/`, `phpcode/` — cặp `<chucnang>.php` + `xuli<chucnang>.php` (chữ `i` ngắn!), `form_capnhat.php` | `index.php`, `Controller/C_<Ten>.php`, `Model/E_<Ten>.php`, `Model/M_<Ten>.php`, `View/<TenView>.html` (đủ 8 View riêng cho CRUD + Search; hoặc `.php`) | `src/controller/<Ten>Servlet.java`, `src/model/bo/<Ten>BO.java`, `src/model/dao/<Ten>DAO.java`, `src/model/bean/<Ten>.java`, `WebContent/*.jsp` (+ tích `web.xml`) |
| **Đặt tên lớp & hàm** | Không dùng OOP; viết hàm thủ tục thuần | `Ctrl_<Ten>` (`invoke()`), `Entity_<Ten>` (thuộc tính `public`, `__construct($_...)`), `Model_<Ten>` (`getAll...`, `get...Detail`, `insert...`, `update...`) | `<Ten>Servlet` (`doGet` gọi `doPost`), `<Ten>BO` (chứa nghiệp vụ, gọi DAO), `<Ten>DAO` (chứa SQL), `<Ten>` (JavaBean `private` + `get/set/is` + constructor rỗng) |
| **Tham số & Điều hướng** | `$_REQUEST['...']`, `header("Location: ...")`, input tên `txt...`, khóa chính `readonly`, khóa ngoại `<select>`, link thao tác `xxx`, bảng `<table border="1" width="100%">` | `$_GET['...']` (`?stid=`, `?mod1='1'`..`?mod4='1'`, `?up=`) / `$_POST['...']`, `include_once("../View/...")`, truyền dữ liệu qua biến cục bộ trong `invoke()`, quay lại `javascript:history.back()` | `request.getParameter(...)`, `request.setAttribute(...)`, `session.setAttribute(...)`, thành công dùng `RequestDispatcher.forward(...)`, thất bại/sau ghi dùng `response.sendRedirect(...)` |
| **Biến & Comment** | Comment tiếng Việt không dấu, ngắn gọn, phân cách bằng `//========`; biến `$myID`, `$link`, `$rs`, `$row` | Comment tiếng Việt không dấu; code thẳng, ít tầng trừu tượng thừa | Comment tiếng Việt không dấu (`// Truy cap vao DB...`, `// Tat ca nhung cau SQL deu phai dat o DAO`), biến cờ `boolean ktra = false;`, so sánh chống null `"Chi pheo".equals(username)` |

### 8.1.1. Nguyên Tắc Vàng Khi Giảng Viên Chấm & Hỏi Vấn Đáp Đồ Án (Tổng Hợp Trực Tiếp Từ Lời Giảng Video 1–3 & 7 Luật MVC)
> Khi phát triển **`Website_Fastfood_Online`**, mọi màn hình quản trị món ăn, danh mục, đơn hàng, tài khoản **BẮT BUỘC** thỏa mãn 7 điểm kiểm tra mà **Thầy Mai Văn Hà** trực tiếp nhấn mạnh trên lớp:
1. **Form Cập nhật (Sửa món ăn / Sửa danh mục / Sửa tài khoản) PHẢI truy vấn lại CSDL trực tiếp (Video 1):** Trang danh sách chỉ truyền **khóa chính qua GET** (VD `?id=5`), tuyệt đối không truyền tên/giá cũ qua URL để trốn kết nối DB; trang/Controller mở form sửa phải `SELECT` trực tiếp từ MySQL để chống dữ liệu cũ khi nhiều người cùng thao tác (*"không tương tác trực tiếp với CSDL xem như vứt đi"*).
2. **Khóa chính trên form Sửa luôn đặt `readonly` (Video 1):** Không bao giờ cho người dùng sửa trực tiếp khóa chính (`IDMonAn`, `IDDanhMuc`, `IDDonHang`).
3. **Khóa ngoại trên form Thêm/Sửa luôn dùng `<select>` nạp động từ bảng cha (Video 1):** Ví dụ khi thêm/sửa Món ăn, chọn Danh mục món (`Burger`, `Gà rán`, `Đồ uống`...) qua dropdown `<select>` truy vấn từ bảng Danh mục — giống hệt cách `chen.php` dùng `<select>` chọn `Ma phong ban`.
4. **Sau khi Thêm / Sửa / Xóa thành công luôn chuyển hướng về trang danh sách (Video 1):** Dùng `header("Location: ...")` (PHP) hoặc `response.sendRedirect(...)` (Java) để hiển thị ngay dữ liệu mới và tránh gửi trùng form khi bấm F5.
5. **Tách rõ View theo từng chức năng (PHP MVC — Video 2a):** Bám sát cách tổ chức `MVC_EXAMPLE1` (8 View riêng: danh sách xem, chi tiết, thêm, danh sách chọn sửa, form sửa, danh sách chọn xóa, form tìm kiếm, danh sách kết quả tìm kiếm).
6. **Tuân thủ tuyệt đối 7 nguyên tắc MVC Java (Slide lớp + Video 3):** Nếu chọn nhánh Java, nhớ tạo project có tích `Generate web.xml`, đổi JSP sang `UTF-8`, add thư viện `mysql-connector-java-*.jar` vào `WEB-INF/lib`, giữ 100% SQL trong `DAO`, chỉ `BO` gọi `DAO`, chỉ `Servlet` gọi `BO`, `JSP` không bao giờ gọi `BO`/`DAO` hay chạy trực tiếp bỏ qua `Servlet`.
7. **Trả lời rành mạch cơ chế truyền dữ liệu & điều hướng (Video 3):** Phân biệt rõ 3 nguồn đọc dữ liệu (`request.getParameter`, `request.getAttribute`, `session.getAttribute`) và sự khác nhau giữa `RequestDispatcher.forward(...)` (nội bộ server, giữ nguyên URL & request) với `response.sendRedirect(...)` (client tạo request mới, đổi URL, mất `request` attribute).

## 8.2. Bảng Tra Cứu Tổng Hợp Các Lỗi / API Cũ Trong Slide, Ảnh, Video & Bản Khắc Phục Khi Chạy Thật

> AI phải **hiểu rõ sự khác biệt này** để KHÔNG chép mù quáng lỗi cú pháp từ slide/demo cũ làm chương trình bị crash, đồng thời khi sửa sang cú pháp chạy đúng phải **giải thích rõ cho sinh viên** theo Giao thức Phần 0.1.

| Nguồn gốc | Nguyên văn trên Slide / Bảng / Video | Vấn đề khi chạy thực tế | Phiên bản chạy đúng chuẩn |
|---|---|---|---|
| Session 2 (HTML) | `Bgcolor="#RRBBGG"`, `COLOR="#RRBBGG"` | Mã màu là RGB (`#RRGGBB`); thuộc tính màu chữ HTML cũ là `TEXT`, chuẩn mới là CSS `color` | Dùng CSS `background-color: #RRGGBB; color: #RRGGBB;` |
| Session 3 (JS DOM) | `bgcolor`, `fgcolor`, `Action`, `Method`, `Name`, `Target`, `Blur()`, `Focus()`, `Select()`, `SelectedIndex`, `Checked`, `alinkColor==`, `prompt("msg", variable)` | JS phân biệt hoa/thường → viết sai hoa/thường sẽ trả `undefined` hoặc lỗi; `prompt` trả giá trị qua `return` | `bgColor`, `fgColor`, `action`, `method`, `name`, `target`, `blur()`, `focus()`, `select()`, `selectedIndex`, `checked`, `var v = prompt("msg", "");` |
| Session 4 (PHP DB) | `mysql_connect`, `mysql_select_db`, `mysql_query`, `mysql_fetch_array`, `mysql_close` | Đã bị **xóa hoàn toàn từ PHP 7.0+** (XAMPP hiện đại gây `Fatal Error: Call to undefined function`) | Dùng đồng bộ **`mysqli_*`** (`mysqli_connect`, `mysqli_select_db($link, ...)`, `mysqli_query($link, $sql)`, `mysqli_fetch_array`, `mysqli_close($link)`) |
| Session 4 (PHP Form) | `$txtUser`, `$HTTP_POST_VARS`, `$HTTP_GET_VARS` | `register_globals` và `$HTTP_*_VARS` đã bị xóa từ PHP 5.4+ | Dùng `$_POST['...']`, `$_GET['...']`, `$_REQUEST['...']` |
| Session 4 (PHP Chuỗi) | `isempty`, `strupper`, `strlower`, `ucword`, `expode`, `strpos` trả `-1` | Sai tên hàm PHP; `strpos` trả `false` khi không tìm thấy | `empty`, `strtoupper`, `strtolower`, `ucwords`, `explode`, kiểm tra `strpos(...) === false` |
| Session 4 (SQL) | `DELETE * FROM thanhvien` | Lỗi cú pháp MySQL (cú pháp MS Access) | `DELETE FROM thanhvien WHERE ...` |
| Lớp & Video 1 (`QuanLyNSPB`) | `boder='0'`, `xoatatca.php` ghi `colspan="4"` cho bảng 5 cột; `xulixoatatca1.php` dư dòng `$myID=$_REQUEST['IDPB'];`, thiếu `isset($_REQUEST[...])`, redirect nhầm `xoatatca.php` | Sai chính tả `border`; lệch cột nút submit; PHP 8 báo Warning `Undefined array key`; redirect sai sang danh sách nhân viên | `border='0'`, `colspan="5"`, xóa dòng dư đầu file, bọc `if (isset($_REQUEST[...]))`, redirect đúng trang (`xoatatca1.php`) |
| Lớp & Video 2 (`MVC_EXAMPLE`) | `while($i != $id) $i++;`, không khởi tạo `$students`, `for($i=1; $i<=sizeof(...))`; link `?mod3='1'` có nháy đơn (`%271%27`) | Lặp vô hạn nếu `id` là chuỗi/không tăng dần; lỗi nếu xóa 1 bản ghi ở giữa hoặc bảng rỗng; nháy đơn dính vào giá trị `$_GET['mod3']` | Khởi tạo `$students = array();`, thêm `$students[] = new Entity_...(...)`, duyệt bằng `foreach`, lấy chi tiết bằng `WHERE id = ...`; truyền `?mod3=1` sạch sẽ hơn (vẫn kiểm tra bằng `isset`) |
| Session 5 & Video 3 (JSP/JDBC) | `getParametter()`, `senRedirect()`, `response.getWrite()`, `setContenType()`, `session.putValue/getValue`, `JdbcOdbcDriver`, `Class.forName("drivername")`, `Connectionconn`; Eclipse tự sinh `ISO-8859-1`; `checkLogin.jsp` có `!"abc".equals(password)`; quên tích `web.xml` hoặc quên add `mysql-connector-java-bin.jar` | Lỗi biên dịch Java; `putValue/getValue` & `JdbcOdbcDriver` bị xóa ở JDK/Tomcat mới; vỡ dấu tiếng Việt; đảo ngược điều kiện mật khẩu; `ClassNotFoundException` khi thiếu JAR driver | `getParameter()`, `sendRedirect()`, `response.getWriter()`, `setContentType()`, `session.setAttribute/getAttribute`, đổi sang `UTF-8`, tích `Generate web.xml`, bỏ dấu `!` khi kiểm tra mật khẩu thật, thêm `mysql-connector-java-*.jar` (`com.mysql.jdbc.Driver` hoặc `com.mysql.cj.jdbc.Driver` cho MySQL 8+), `Connection conn` |

## 8.3. Khung Định Hướng Áp Dụng Chuẩn Giảng Viên Cho Dự Án `Website_Fastfood_Online`

Khi bắt đầu phát triển dự án **`Website_Fastfood_Online`**, sinh viên chỉ cần xác nhận với AI **chọn 1 trong 2 nhánh công nghệ** đã học trong môn:

### 8.3.1. Phương án A — Nhánh PHP MVC Thuần (XAMPP + MySQL + `mysqli_*`)
Áp dụng đúng cấu trúc `MVC_EXAMPLE` / `MVC_EXAMPLE1` của thầy:
```text
Website_Fastfood_Online/
├── index.php                     # Trang chủ / điều hướng chính
├── Database/
│   └── fastfood_online.sql       # Script tạo CSDL & dữ liệu mẫu
├── Images/                       # Ảnh món ăn (burger, gà rán, pizza, nước...)
├── CSS/                          # CSS thuần tạo giao diện
├── JS/                           # JavaScript thuần kiểm tra form & tương tác
├── Controller/
│   ├── C_Auth.php                # class Ctrl_Auth (đăng nhập / đăng ký / đăng xuất)
│   ├── C_Product.php             # class Ctrl_Product (xem món, chi tiết, tìm kiếm, CRUD món)
│   ├── C_Cart.php                # class Ctrl_Cart (giỏ hàng)
│   └── C_Order.php               # class Ctrl_Order (đặt hàng, quản lý đơn hàng)
├── Model/
│   ├── E_User.php, M_User.php
│   ├── E_Category.php, M_Category.php
│   ├── E_Product.php, M_Product.php
│   └── E_Order.php, M_Order.php
└── View/
    ├── Home.php / ProductList.php / ProductDetail.php
    ├── Login.php / Register.php / Cart.php / Checkout.php
    └── Admin/ (InsertProduct.php, UpdateProduct.php, OrderList.php...)
```

### 8.3.2. Phương án B — Nhánh Java JSP/Servlet MVC Model 2 (Eclipse + Tomcat + MySQL JDBC)
Áp dụng đúng cấu trúc `MVCSample` + **tuân thủ tuyệt đối 7 nguyên tắc MVC** của thầy:
```text
Website_Fastfood_Online/
├── src/
│   ├── controller/               # *Servlet.java (@WebServlet, doGet -> doPost, chỉ gọi BO & forward/redirect)
│   │   ├── LoginServlet.java
│   │   ├── ProductServlet.java
│   │   ├── CartServlet.java
│   │   └── OrderServlet.java
│   └── model/
│       ├── bean/                 # JavaBeans (private, get/set/is, constructor không tham số)
│       │   ├── User.java, Category.java, Product.java, CartItem.java, Order.java
│       ├── bo/                   # Business Object (nghiệp vụ, chỉ gọi DAO)
│       │   ├── UserBO.java, ProductBO.java, OrderBO.java
│       └── dao/                  # Data Access Object (100% SQL & kết nối JDBC đặt tại đây)
│           ├── DBConnect.java, UserDAO.java, ProductDAO.java, OrderDAO.java
└── WebContent/
    ├── WEB-INF/lib/mysql-connector-java-...jar
    ├── css/, js/, images/
    ├── index.jsp, login.jsp, productList.jsp, productDetail.jsp, cart.jsp, ...
    └── admin/ (manageProduct.jsp, manageOrder.jsp, ...)
```

### 8.3.3. Lược Đồ CSDL Mẫu Chuẩn Đề Xuất Cho `Website_Fastfood_Online` *(🧩 Bám sát quy ước khóa chính/khóa ngoại của `DULIEU`, Collation `utf8_unicode_ci` & Toàn vẹn `ON DELETE RESTRICT`)*
```sql
CREATE DATABASE IF NOT EXISTS fastfood_online
    CHARACTER SET utf8 COLLATE utf8_unicode_ci;
USE fastfood_online;

-- 1. Bang tai khoan (phan quyen 'user' va 'admin'; session null = 'guest')
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    fullname VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(255),
    role VARCHAR(20) NOT NULL DEFAULT 'user', -- 'user' hoac 'admin'
    status TINYINT(1) NOT NULL DEFAULT 1      -- 1: Hoat dong, 0: Bi khoa
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 2. Bang danh muc mon an (dong vai tro nhu bang phongban - lam khoa ngoai <select> cho mon an!)
CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 3. Bang mon an (dong vai tro nhu bang nhanvien - co FK category_id -> categories.id)
CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category_id INT NOT NULL,
    price DECIMAL(10,0) NOT NULL,
    image VARCHAR(255),
    description TEXT,
    status TINYINT(1) NOT NULL DEFAULT 1, -- 1: Dang ban, 0: Ngung ban / Tam het
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 4. Bang don hang
CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    address VARCHAR(255) NOT NULL,
    total_amount DECIMAL(12,0) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'Chờ xác nhận',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 5. Bang chi tiet don hang
CREATE TABLE order_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,0) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;
```

### 8.3.4. Ma Trận Phân Quyền & Ánh Xạ Chức Năng Dự Án `Website_Fastfood_Online` (Song Song 2 Nhánh)
*(Thiết kế theo đúng mô hình phân quyền 3 mức `guest` / `user` / `admin` + Clean MVC)*

| Nhóm người dùng | Chức năng | Nhánh PHP MVC (`Controller/C_*.php`) | Nhánh Java MVC (`*Servlet` → `*BO` → `*DAO`) | Quy tắc bắt buộc của thầy phải đảm bảo |
|---|---|---|---|---|
| **Chưa đăng nhập** *(Guest)* | Xem thực đơn / Lọc theo danh mục | `C_Product.php` (`?cat=<id>`) → `ProductList.php` | `GET /products?categoryId=<id>` → `productList.jsp` | Chỉ hiển thị món `status = 1`; lọc theo khóa ngoại giống `xemthongtinNVPB.php?IDPB=...` |
| **Chưa đăng nhập** *(Guest)* | Xem chi tiết 1 món ăn | `C_Product.php?id=<id>` → `ProductDetail.php` | `GET /products?action=detail&id=<id>` → `productDetail.jsp` | Truy vấn trực tiếp `WHERE id = ?`, giống `StudentDetail.html` |
| **Chưa đăng nhập** *(Guest)* | Tìm kiếm & lọc món ăn (tên / danh mục / khoảng giá) | `C_Product.php?mod=search` → `ProductList.php` | `GET /products?action=search&keyword=...&categoryId=...&minPrice=...&maxPrice=...` → `productList.jsp` | **KHÔNG dùng AJAX** — dùng Form `GET` thuần MVC, giữ lại giá trị bộ lọc sau khi tải lại trang |
| **Chưa đăng nhập** *(Guest)* | Đăng nhập / Đăng ký | `C_Auth.php` → `Login.php` / `Register.php` | `AuthServlet` (`/auth`) → `auth/login.jsp`, `auth/register.jsp` | Dùng JS DOM Level 0 kiểm tra form rỗng trước khi submit (`POST`) |
| **Khách đã đăng nhập** *(User)* | Giỏ hàng, Hồ sơ, Đặt hàng & Tự hủy đơn | `C_Cart.php` + `C_Order.php` → `Cart.php`, `Checkout.php`, `OrderHistory.php` | `CartServlet` (`/cart`), `ProfileServlet` (`/profile`), `OrderServlet` (`/orders`) | Lưu giỏ hàng trên `HttpSession`; ghi đơn xong `sendRedirect` (PRG); kiểm tra `order.userId == currentUser.id` (chống IDOR) |
| **Quản trị** *(Admin)* | Quản lý Món ăn (Xem / Thêm / Sửa / Xóa 1 & nhiều / Tìm kiếm `GET`) | `C_Product.php` → `Admin/*.php` | `AdminProductServlet` (`/admin/products`) → `ProductBO` → `ProductDAO` | **BẮT BUỘC (Video 1):** Sửa phải `SELECT` lại từ DB theo ID, khóa chính `readonly`, Danh mục `<select>`, Xóa nhiều Checkbox qua `POST` + kiểm tra `ON DELETE RESTRICT` |
| **Quản trị** *(Admin)* | Quản lý Tài khoản, Danh mục & Duyệt Đơn hàng | `C_User.php`, `C_Category.php`, `C_Order.php` | `AdminUserServlet` (`/admin/users`), `AdminCategoryServlet` (`/admin/categories`), `AdminOrderServlet` (`/admin/orders`) | 100% SQL ở `DAO`; kiểm tra quyền `admin` qua `AuthHelper` (`HttpSession`); đơn hàng đi 1 chiều |

---

## 8.4. Thư Viện Giải Thích Tường Minh Các Kiến Thức Ngoài Bài Giảng Bắt Buộc Sử Dụng

> Theo **Giao thức Phần 0.1**, dưới đây là **7 kỹ thuật ngoài slide/ảnh/video** gần như chắc chắn cần dùng khi dựng `Website_Fastfood_Online`. Mỗi mục đã được giải thích chi tiết, dễ hiểu để sinh viên đọc thuộc và trả lời trôi chảy khi giảng viên hỏi vấn đáp.

### 1. Phiên làm việc & Giỏ hàng trong PHP (`session_start()`, `$_SESSION`)
> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]**
> - **Tên kỹ thuật:** `session_start();`, mảng siêu toàn cục `$_SESSION['...']`, `session_destroy();`.
> - **Tại sao bắt buộc:** Slide PHP (Session 4) không dạy Session (chỉ dạy `HttpSession` bên JSP Session 5). Website bán đồ ăn nhanh cần ghi nhớ trạng thái đăng nhập (Admin/Khách hàng) và lưu Giỏ hàng xuyên suốt nhiều trang.
> - **Giải thích dễ hiểu (để trả lời vấn đáp):**
>   - HTTP là giao thức không lưu trạng thái (*stateless*): sang trang mới server quên mất người dùng trước đó là ai.
>   - Gọi `session_start();` **ngay dòng đầu tiên của file PHP** (trước mọi thẻ HTML) để tạo/nạp một phiên làm việc định danh bằng mã `PHPSESSID` lưu trong cookie trình duyệt.
>   - Lưu dữ liệu: `$_SESSION['username'] = $user;` hoặc lưu giỏ hàng dạng mảng `$_SESSION['cart'][$productId] = $soLuong;`.
>   - Kiểm tra ở các trang cần phân quyền: `if (!isset($_SESSION['username'])) { header("Location: login.php"); exit(); }`.
>   - Đăng xuất: `session_unset(); session_destroy();`.
> - **Đối chiếu với bài giảng:** Hoàn toàn tương đương `session.setAttribute(...)` và `session.getAttribute(...)` mà thầy đã dạy trong `JSPSample1` (Session 5 & Video 3)!

### 2. Bảng mã tiếng Việt UTF-8 trên kết nối MySQL (`utf8_unicode_ci`)
> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]**
> - **Tên kỹ thuật:** CSDL dùng `CHARACTER SET utf8 COLLATE utf8_unicode_ci`; PHP: `mysqli_set_charset($link, "utf8");` | Java JDBC URL: `jdbc:mysql://localhost:3306/fastfood_online?useUnicode=true&characterEncoding=UTF-8`.
> - **Tại sao bắt buộc:** Dữ liệu mẫu trên máy thầy viết không dấu (`Tran Dai Nghien`, `Mai Ha Tue Nghi`), nhưng tên món ăn Fastfood phải có tiếng Việt có dấu (`Gà rán giòn cay`, `Trà đào cam sả`). Nếu không khai báo charset cho kết nối và collation `utf8_unicode_ci`, dữ liệu lưu vào DB sẽ biến thành `???` hoặc lỗi font.
> - **Giải thích dễ hiểu:** Đặt ngay sau dòng `mysqli_select_db($link, ...)` (PHP) hoặc nối sau dấu `?` trên chuỗi JDBC URL (Java) để báo cả hai đầu (ứng dụng và MySQL) truyền nhận bằng bảng mã UTF-8 chuẩn, ăn khớp với collation `utf8_unicode_ci` của CSDL.

### 3. Upload hình ảnh món ăn lên Server (`multipart/form-data` + `$_FILES` / `@MultipartConfig`)
> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]**
> - **Tên kỹ thuật:** Thuộc tính form `<form ... method="post" enctype="multipart/form-data">`; PHP dùng `$_FILES['fileAnh']` + `move_uploaded_file(...)`; Java Servlet 3.0 dùng annotation `@MultipartConfig` + `request.getPart("fileAnh")`.
> - **Tại sao bắt buộc:** Slide HTML Session 2 có thẻ `<INPUT TYPE="File">` nhưng chưa có mã phía server để nhận tệp ảnh món ăn lưu vào thư mục `Images/`.
> - **Giải thích dễ hiểu:**
>   - Bình thường form POST chỉ gửi chuỗi văn bản; muốn gửi dữ liệu nhị phân (file ảnh) bắt buộc thêm `enctype="multipart/form-data"`.
>   - Phía PHP: file tạm tải lên nằm ở `$_FILES['fileAnh']['tmp_name']`, tên gốc là `$_FILES['fileAnh']['name']`. Gọi `move_uploaded_file($tmp, "../Images/" . $tenFileMoi)` để lưu ảnh vào thư mục `Images/`, rồi chỉ lưu **tên file** (`burger_bo.jpg`) vào cột `image` trong MySQL (không lưu file nặng trực tiếp trong DB).

### 4. Tham số hóa câu lệnh SQL (`mysqli_prepare` / `PreparedStatement`)
> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]** *(Riêng Java `PreparedStatement` ĐÃ có tên trên Slide 5 bước JDBC trên lớp nhưng chưa có code mẫu)*
> - **Tên kỹ thuật:** PHP `mysqli_prepare` + `mysqli_stmt_bind_param` + `mysqli_stmt_execute` (hoặc ít nhất `mysqli_real_escape_string`); Java `PreparedStatement` với dấu `?` + `ps.setString(1, ...)` / `ps.setInt(2, ...)`.
> - **Tại sao bắt buộc:** Code ghép chuỗi trực tiếp kiểu `"INSERT ... VALUES('$name')"` của thầy sẽ **vỡ câu SQL ngay lập tức** nếu tên món ăn chứa dấu nháy đơn (VD: `McDonald's Burger`) và dễ bị tấn công **SQL Injection** (nhập `' OR '1'='1` vào ô đăng nhập).
> - **Giải thích dễ hiểu:** Thay vì nối chuỗi người dùng trực tiếp vào lệnh SQL, ta đặt dấu giữ chỗ `?` cho khung câu lệnh SQL, rồi truyền riêng từng giá trị tham số vào sau — MySQL sẽ coi dữ liệu người dùng thuần túy là *giá trị*, không bao giờ hiểu nhầm thành *lệnh SQL*.

### 5. Bảo vệ hiển thị HTML bằng `htmlspecialchars()` (Chống vỡ giao diện & XSS)
> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]**
> - **Tên kỹ thuật:** `htmlspecialchars($chuoi, ENT_QUOTES, 'UTF-8')` (PHP).
> - **Tại sao bắt buộc:** Nếu người dùng nhập `<script>alert(1)</script>` hoặc dấu `"` vào ô tên/địa chỉ, lệnh `echo` trực tiếp sẽ làm vỡ thẻ HTML hoặc thực thi mã JS độc hại (XSS). Hàm này biến `<`, `>`, `"` thành ký tự an toàn (`&lt;`, `&gt;`, `&quot;`).

### 6. Tương thích phiên bản mới của Tomcat (10+) và MySQL Connector/J (8.x+)
> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG KHI CÀI BẢN MỚI]**
> - **Tên kỹ thuật:**
>   - **Apache Tomcat 7 / 8 / 9** (như máy thầy): dùng `import javax.servlet.*;`.
>   - **Apache Tomcat 10 / 11 trở lên:** Oracle chuyển sang Jakarta EE → đổi toàn bộ sang `import jakarta.servlet.*;` (chỉ khác tên gói đầu, mọi phương thức `doGet`, `doPost`, `RequestDispatcher`, `HttpSession` giữ nguyên 100%).
>   - **MySQL Connector/J 5.x** (như Video 3): `com.mysql.jdbc.Driver`. **Connector/J 8.x+:** `com.mysql.cj.jdbc.Driver`.

### 7. CSS Thuần Dàn Trang Hiện Đại (Flexbox / Grid — KHÔNG dùng Bootstrap/Tailwind)
> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG CHO GIAO DIỆN ĐẸP]**
> - **Tên kỹ thuật:** `display: flex;`, `display: grid; grid-template-columns: repeat(auto-fill, minmax(240px, 1fr)); gap: 16px;` viết trong tệp CSS thuần `CSS/style.css`.
> - **Tại sao bắt buộc:** Slide có giới thiệu CSS (Session 1 & Session 4) nhưng không đi sâu thuộc tính dàn trang; dùng `<frameset>` hoặc `<table>` dàn trang bán đồ ăn sẽ rất xấu và khó dùng trên màn hình nhỏ. CSS Flexbox/Grid thuần gọn nhẹ, không phụ thuộc thư viện ngoài, sinh viên giải thích được từng dòng.

---

# PHẦN 9: NGÂN HÀNG 20 CÂU HỎI VẤN ĐÁP & CHECKLIST BẢO VỆ ĐỒ ÁN CHUẨN GIẢNG VIÊN

> Tổng hợp trực tiếp các điểm trọng tâm mà **Thầy Mai Văn Hà** vẽ trên bảng phấn, lặp lại nhiều lần trong slide và nhấn mạnh bằng lời trong 4 video bài giảng. Sinh viên chỉ cần nắm vững 20 câu này là tự tin giải thích mọi phần mã nguồn trong đồ án `Website_Fastfood_Online`.

## 9.1. Nhóm Kiến Thức Nền Tảng Web, HTML & JavaScript (Câu 1–5)
1. **Hỏi: Trình bày luồng hoạt động của một trang web động (Hình XYZ) và 4 giai đoạn giao thức HTTP?**
   - **Đáp:** Web Client (Browser) gửi HTTP Request chứa URL (gồm 3 phần: giao thức, máy chủ:cổng, đường dẫn) lên Web Server (Apache/Tomcat) → Server chạy mã động (PHP/JSP-Servlet) truy vấn MySQL → trả về **thuần HTML (HTML + CSS + JS)** cho Browser hiển thị. HTTP gồm 4 giai đoạn: *(1) Tạo kết nối → (2) Thực hiện yêu cầu (`GET`/`POST`) → (3) Phản hồi → (4) Chấm dứt kết nối*.
2. **Hỏi: Phân biệt `METHOD="GET"` và `METHOD="POST"` khi gửi Form?**
   - **Đáp:** `GET` đính kèm tham số ngay trên thanh URL (`?IDPB=PB01`, `?stid=1`), phù hợp xem/lọc/truyền mã định danh; `POST` gửi dữ liệu ẩn trong thân gói tin HTTP, dùng cho đăng nhập (mật khẩu), thêm/sửa dữ liệu dài hoặc upload file. Trong PHP, `$_REQUEST` đọc được cả `GET` lẫn `POST`.
3. **Hỏi: Trình bày công thức tính `NetID` và điều kiện hai máy cùng mạng?**
   - **Đáp:** `NetID = Địa chỉ IP AND SUBNET` (lớp A `255.0.0.0`, B `255.255.0.0`, C `255.255.255.0`). Hai máy cùng mạng khi có **cùng NetID, cùng Subnet Mask và khác HostID**. Ngoài ra cần nhớ: Card `NIC` (*Net Interface Card* — chứa MAC 48 bit) khác Trung tâm `NIC` (*Net Information Center* — cấp IP).
4. **Hỏi: JavaScript truy xuất dữ liệu trong Form bằng DOM Level 0 như thế nào và `onSubmit="return kiemTra()"` hoạt động ra sao?**
   - **Đáp:** Truy xuất theo cây `window → document → <tên_form> → <tên_control>.value` (VD: `document.form1.txtTenMon.value`). Khi hàm `kiemTra()` trả về `false`, trình duyệt **chặn** việc gửi form lên server; trả về `true` mới cho submit.
5. **Hỏi: Vì sao trong dự án Web chuẩn doanh nghiệp, Tìm kiếm & Lọc luôn dùng `GET`, còn Thêm/Sửa/Xóa/Đặt hàng/Đăng xuất bắt buộc dùng `POST`? Và JS DOM Level 0 đóng vai trò gì?**
   - **Đáp:** `GET` dùng cho thao tác **chỉ đọc** (không làm thay đổi DB), giúp giữ lại bộ lọc ngay trên URL và bấm Back/F5 không bị trình duyệt cảnh báo gửi lại biểu mẫu; `POST` dùng cho mọi thao tác **thay đổi trạng thái dữ liệu** để tránh đường link/bot vô tình kích hoạt xóa hoặc đặt hàng. Trước khi gửi form, JS DOM Level 0 (`validate.js` gắn vào `onSubmit`) kiểm tra nhanh dữ liệu rỗng, giá/số lượng dương và hiện `confirm(...)` xác nhận xóa ở phía trình duyệt, sau đó Server vẫn kiểm tra lại lần 2 để đảm bảo an toàn.

## 9.2. Nhóm PHP, MySQL & Các Quy Tắc Sống Còn Từ Video 1–2 (Câu 6–13)
6. **Hỏi: Tại sao trang `form_capnhat` / chức năng Sửa món ăn BẮT BUỘC chỉ nhận khóa chính qua GET rồi tự kết nối CSDL `SELECT` lại, không truyền luôn tên/giá cũ trên URL? *(CÂU TỦ VIDEO 1!)***
   - **Đáp:** Trong hệ thống web nhiều người dùng đồng thời (*concurrency*), khi người A đang xem danh sách, người B có thể đã thay đổi hoặc sửa dữ liệu trong MySQL. Nếu truyền dữ liệu cũ từ URL sang form sửa mà không truy vấn trực tiếp lại DB thì đang sửa trên dữ liệu lỗi thời (thầy nhấn mạnh *"không tương tác trực tiếp với CSDL xem như vứt đi"*).
7. **Hỏi: Tại sao trường khóa chính trên form cập nhật phải đặt `readonly`?**
   - **Đáp:** Khóa chính (VD `IDPB`, `id` món ăn) dùng để định danh duy nhất bản ghi trong mệnh đề `WHERE id = ...` của câu `UPDATE`; nếu cho sửa tự do sẽ không tìm thấy bản ghi cũ hoặc gây trùng khóa/gãy khóa ngoại.
8. **Hỏi: Tại sao trên form thêm/sửa món ăn (hoặc nhân viên), cột khóa ngoại (Danh mục / Mã phòng ban) phải dùng thẻ `<select>` thay vì `<input type="text">`?**
   - **Đáp:** Đổ danh sách giá trị hợp lệ từ bảng cha (`SELECT * FROM categories` / `phongban`) vào `<select>` đảm bảo người dùng chỉ chọn đúng mã đang tồn tại, tránh lỗi vi phạm ràng buộc khóa ngoại (*Foreign Key*).
9. **Hỏi: Phân biệt `include`, `include_once`, `require`, `require_once` trong PHP?**
   - **Đáp:** `require` báo lỗi nghiêm trọng (*Fatal Error*) và dừng ngay chương trình nếu thiếu file; `include` chỉ báo cảnh báo (*Warning*) và chạy tiếp. Đuôi `_once` đảm bảo file chỉ được nạp đúng 1 lần duy nhất, tránh lỗi khai báo trùng lớp/hàm.
10. **Hỏi: Quy tắc bắt buộc khi dùng `header("Location: ...")` trong PHP là gì?**
    - **Đáp:** Tuyệt đối **không được xuất bất kỳ nội dung nào** (`echo`, HTML, khoảng trắng trước `<?php`) ra trình duyệt trước khi gọi `header(...)`, nếu không sẽ bị lỗi `Headers already sent`.
11. **Hỏi: Khác nhau cơ bản giữa `mysql_*` cũ và `mysqli_*` mới trên PHP 7/8?**
    - **Đáp:** `mysql_*` đã bị xóa từ PHP 7.0+; khi chuyển sang `mysqli_*` phải **đảo biến kết nối `$link` lên làm tham số thứ nhất** trong `mysqli_select_db($link, 'DULIEU')` và `mysqli_query($link, $sql)`.
12. **Hỏi: Trình bày 5 bước kết nối CSDL bằng PHP và cơ chế Xóa nhiều bản ghi bằng Checkbox của thầy?**
    - **Đáp:** 5 bước: *(1) Kết nối → (2) Chọn DB → (3) Thực hiện truy vấn → (4) Xử lý kết quả → (5) Giải phóng & đóng kết nối*. Cơ chế xóa nhiều: mỗi dòng in `<INPUT TYPE="CHECKBOX" NAME="<ID>" VALUE="<ID>">`; trang xử lý `SELECT` danh sách ID, kiểm tra `isset($_REQUEST[$id])` rồi chạy `DELETE FROM ... WHERE id=...` (nhớ dùng `DELETE FROM`, **không** có `*`!).
13. **Hỏi: Trong mô hình PHP MVC (`MVC_EXAMPLE1`), Controller làm 3 nhiệm vụ gì? Vì sao View đuôi `.html` vẫn chạy được mã PHP?**
    - **Đáp:** 3 nhiệm vụ Controller: *(1) Gọi Model (nhờ xử lý) → (2) Nhận kết quả từ Model → (3) Lựa chọn đối tượng View*. View `.html` chạy được `<?php ... ?>` vì được nạp vào bên trong hàm `invoke()` của `Controller/C_*.php` thông qua `include_once("../View/...")` nên PHP parser vẫn thực thi toàn bộ mã bên trong (và View truy cập trực tiếp các biến cục bộ do `invoke()` tạo ra).

## 9.3. Nhóm Java JSP/Servlet, JDBC, MVC & Web Server Từ Video 3 (Câu 14–20)
14. **Hỏi: Trình bày cơ chế hoạt động của JSP và 5 đối tượng mặc định trong JSP?**
    - **Đáp:** Browser gửi request `.jsp` → Java Web Server (Tomcat) đọc file `.jsp` → Trình diễn dịch JSP biên dịch thành **Servlet tạm** → chạy Servlet và trả **thuần HTML** về Browser. 5 đối tượng mặc định: `out`, `request`, `session`, `response`, `exception`.
15. **Hỏi: Phân biệt `RequestDispatcher.forward(...)` và `response.sendRedirect(...)`?**
    - **Đáp:** `forward` chuyển tiếp **nội bộ phía Server** trong cùng 1 request nên **giữ nguyên URL** trên trình duyệt và giữ nguyên toàn bộ `request.getParameter(...)` lẫn `request.setAttribute(...)`. `sendRedirect` báo trình duyệt tự tạo request mới nên **đổi URL** và **mất hết** dữ liệu trong `request` cũ (chỉ giữ lại `session`).
16. **Hỏi: Phân biệt 3 cách đọc dữ liệu trong `welcome.jsp`: `request.getParameter`, `request.getAttribute`, `session.getAttribute`?**
    - **Đáp:** `getParameter` lấy dữ liệu chuỗi từ Form/URL client gửi lên; `getAttribute` lấy đối tượng Java do Servlet/JSP phía server gắn vào (`setAttribute`) trong **1 request** (phải ép kiểu); `session.getAttribute` lấy đối tượng lưu xuyên suốt **nhiều trang trong cả phiên làm việc** của người dùng (phải ép kiểu).
17. **Hỏi: Trình bày 5 bước kết nối CSDL bằng JDBC và 3 chú ý sống còn khi tạo Dynamic Web Project trên Eclipse + Tomcat (Video 3)?**
    - **Đáp:** 5 bước JDBC: *(1) `Class.forName(...)` nạp Driver → (2) `DriverManager.getConnection(...)` tạo `Connection` → (3) Tạo & chạy `Statement`/`PreparedStatement` (`executeQuery` cho SELECT trả `ResultSet`, `executeUpdate` cho INSERT/UPDATE/DELETE trả `int`) → (4) Duyệt `ResultSet` (`rs.next()`, `rs.getXXX(...)`) → (5) `close()` giải phóng*. 3 chú ý trên Eclipse: *(a) bấm `Next → Next` tích chọn `[x] Generate web.xml`*; *(b) đổi JSP từ `ISO-8859-1` sang `UTF-8`*; *(c) bắt buộc thêm file **`mysql-connector-java-*.jar`** vào `WEB-INF/lib`*.
18. **Hỏi: Nêu 3 đặc điểm bắt buộc của JavaBeans (`model.bean`)?**
    - **Đáp:** *(1) Tất cả thuộc tính khai báo `private`*; *(2) Truy xuất qua `getXxx()`/`setXxx()` (kiểu `boolean` dùng `isXxx()`)*; *(3) Bắt buộc có constructor không tham số*.
19. **Hỏi: Trình bày 7 nguyên tắc bắt buộc của mô hình Java MVC (Slide lớp)?**
    - **Đáp:** *(1) Bean dùng được ở mọi nơi; (2) Chỉ DAO kết nối DB & chứa SQL; (3) Chỉ BO gọi DAO; (4) Chỉ Servlet gọi BO; (5) Servlet chỉ nhận/trả dữ liệu & điều hướng, nghiệp vụ đặt ở BO; (6) JSP chỉ nhận dữ liệu từ Servlet, cấm gọi BO/DAO; (7) Không gọi trực tiếp JSP mà phải đi qua Servlet.*
20. **Hỏi: Dự án `Website_Fastfood_Online` sử dụng mô hình phân bố Client/Server nào (trong 4 mô hình Session 1), và nguyên tắc tách `doGet`/`doPost` + PRG (`sendRedirect`) trong Servlet mang lại lợi ích gì?**
    - **Đáp:** Dự án sử dụng **Mô hình 2 — Xử lý phân tán (*Distributed Processing*)**: **HOST (Tomcat + MySQL)** đảm nhận `Data Management` và phần lớn `Application Logic` (`*Servlet`, `*BO`, `AuthHelper`, CRUD); **WORKSTATION (Browser)** đảm nhận `Presentation` (HTML/CSS từ JSP) cùng một phần `Application Logic` phía Client (`validate.js` DOM Level 0) — do đó không phải *Trình bày từ xa* (chỉ có Presentation ở Client). Trong Servlet, tách rạch ròi `doGet` (chỉ đọc/hiển thị) và `doPost` (chỉ ghi) kết hợp mẫu **PRG (*Post → Redirect → Get* bằng `response.sendRedirect(...)`)** giúp code ngắn sạch, an toàn HTTP và tránh lỗi bấm F5 bị chèn trùng / đặt trùng 2 đơn hàng.

---

## 9.4. Checklist 10 Điểm Tự Kiểm Tra Trước Khi Nộp & Bảo Vệ `Website_Fastfood_Online`

- [ ] **Đúng kiến trúc đã chọn:** Không trộn lẫn framework ngoài (Laravel, Spring, Bootstrap, jQuery...) trừ trường hợp đã giải thích tường minh.
- [ ] **Đúng quy ước đặt tên:** PHP MVC dùng `Controller/C_*.php`, `Model/E_*.php` + `M_*.php`, `View/*`, `index.php`; Java MVC dùng `controller/*Servlet`, `model.bean`, `model.bo`, `model.dao`, `WebContent/*.jsp`, `WEB-INF/web.xml` & `mysql-connector-java-*.jar`.
- [ ] **Tuân thủ 7 nguyên tắc MVC:** Không đặt câu SQL trong Servlet/Controller hay JSP/View; không gọi DAO trực tiếp từ Servlet hay JSP.
- [ ] **Form Sửa truy vấn lại DB trực tiếp (Video 1):** Click Sửa chỉ truyền `?id=...`, tự `SELECT` bản ghi mới nhất từ MySQL; ô khóa chính đặt `readonly`.
- [ ] **Khóa ngoại dùng `<select>` động (Video 1):** Form Thêm/Sửa món ăn nạp Danh mục từ bảng `categories`.
- [ ] **Sau khi ghi DB luôn Redirect:** Thêm/Sửa/Xóa/Đặt hàng xong dùng `header("Location: ...")` hoặc `response.sendRedirect(...)` để tránh gửi trùng khi F5.
- [ ] **Kiểm tra dữ liệu 2 lớp:** JS DOM Level 0 kiểm tra nhanh trên Client (`onSubmit`) + PHP/BO kiểm tra lại trên Server.
- [ ] **Đóng tài nguyên CSDL & Tiếng Việt UTF-8:** Đủ `mysqli_free_result`/`mysqli_close` (hoặc `rs/ps/conn.close()`), hiển thị tiếng Việt có dấu không lỗi `???`.
- [ ] **Xác nhận phân quyền bằng Session:** Khách chưa đăng nhập không vào được URL trang quản trị Admin.
- [ ] **Sẵn sàng giải thích mọi kiến thức ngoài bài giảng:** Mọi kỹ thuật nằm trong Mục 8.4 đã đọc hiểu rõ nguyên lý và đối chiếu được với bài giảng của thầy.

---

# PHẦN 10: QUY CHUẨN TRIỂN KHAI CHÍNH THỨC DỰ ÁN `Website_Fastfood_Online` (JSP-SERVLET MVC — TEAM 3 NGƯỜI — PHIÊN BẢN v2.1)

> **Trạng thái:** ĐÃ CHỐT CỨNG sau 2 vòng phỏng vấn `/grill-me` và phê duyệt Kế hoạch Triển khai (`/plan` v2.1). Mọi phiên làm việc tiếp theo của AI Mentor và 3 thành viên **BẮT BUỘC** bám sát 100% các quy chuẩn dưới đây.
>
> **3 mục chỉ có trong Slide PDF, KHÔNG học trên lớp (loại hoàn toàn khỏi dự án & vấn đáp):** (1) **AJAX** (Mục 4.5), (2) **Allaire JRun 3.1** (Mục 7.2), (3) **Connection Pool** (Mục 7.3) — và **KHÔNG** đóng gói file `.war` (nộp **full source-code** chuẩn Eclipse).

## 10.1. Cấu Hình Môi Trường Thống Nhất (Đã Xác Minh Trên Project Eclipse Thực Tế)

| Thành phần | Quy chuẩn đã chốt & đã xác minh | Ghi chú kỹ thuật quan trọng |
|---|---|---|
| **IDE & Project** | **Eclipse JEE 2026-09** (`Dynamic Web Module 4.0`, `WebContent/`, `WEB-INF/web.xml`) | **Đã tạo xong project.** Dọn `web.xml` chỉ giữ `<welcome-file>index.jsp</welcome-file>` (bỏ `.htm` mặc định của Eclipse). HTML luôn dùng đuôi **`.html`**, không `.htm` |
| **JDK & Tương thích** | **JDK 21 LTS** (`JavaSE-21`) trên 3 máy thành viên | Code Java **chỉ dùng cú pháp Java 8+ chuẩn cơ bản** (không dùng cú pháp riêng của Java 17/21 như `record`, `var`, switch mũi tên `->`, text block) để khi nộp **full source-code**, máy thầy dùng JDK 8/11/17/21 vẫn mở chạy mượt |
| **Web Server** | **Apache Tomcat 9.0.124** (`javax.servlet.*`) | Tên Server Runtime trong Eclipse đặt đồng nhất **`Apache Tomcat v9.0`** trên cả 3 máy để clone từ Git chạy ngay |
| **CSDL (DBMS)** | **XAMPP MySQL** (`localhost:3306`, user `root`, mật khẩu rỗng `""`, DB `fastfood_online`, **`CHARACTER SET utf8 COLLATE utf8_unicode_ci`**) | Khớp 100% môi trường phòng máy & máy giảng viên; đặt ràng buộc khóa ngoại **`ON DELETE RESTRICT`** bảo toàn lịch sử đơn hàng |
| **JDBC Driver** | **`mysql-connector-j-8.0.33.jar`** đặt duy nhất tại **`WebContent/WEB-INF/lib/`** | **Đã gỡ bản trùng ở `tomcat/lib`.** Dùng **`Class.forName("com.mysql.jdbc.Driver");`** (tương thích ngược trên 8.0.33 & khớp 100% `JSPSample1`) |
| **Frontend & Tìm kiếm** | **HTML thuần (`.html`) + CSS thuần (Flexbox/Grid) + JS DOM Level 0 (`validate.js`) + JSP Scriptlet `<% %>` / `<%= %>` + `<jsp:include>`** | **KHÔNG AJAX**, KHÔNG Bootstrap, KHÔNG jQuery, KHÔNG JSTL/EL. Mọi chức năng Tìm kiếm & Lọc dùng **Form `GET` tích hợp ngay trên trang danh sách** |

---

## 10.2. Chuẩn Kiến Trúc Clean Servlet & 4 Kỹ Thuật Đặc Thù Đã Chốt

### 10.2.1. Chuẩn Clean Resource-Oriented Servlet (Triệt Tiêu "Code Bẩn" God Method)
Mọi `*Servlet.java` trong dự án (100% dùng `HttpServlet`, `doGet`, `doPost`, `RequestDispatcher.forward`, `response.sendRedirect` chuẩn bài giảng) **BẮT BUỘC** tuân theo 4 quy tắc:
1. **Chia Servlet theo Tài nguyên nghiệp vụ:** tách riêng `AuthServlet`, `AdminDashboardServlet`, `AdminUserServlet`, `HomeServlet`, `ProductServlet`, `CartServlet`, `ProfileServlet`, `ImageServlet`, `AdminCategoryServlet`, `AdminProductServlet`, `OrderServlet`, `AdminOrderServlet` → **không có 2 thành viên nào đụng chung 1 file `.java`!**
2. **Tách rạch ròi `doGet` (chỉ đọc/hiển thị) và `doPost` (chỉ ghi/thay đổi dữ liệu):** cấm dùng link `GET` để xóa/sửa/đặt hàng/đăng xuất; mọi thao tác ghi gửi qua `<form method="post">` và kết thúc bằng **`response.sendRedirect(...)`** (mẫu PRG chống F5 gửi trùng).
3. **Thin Dispatcher:** `doGet()` và `doPost()` chỉ dài ~10–15 dòng với 1 `switch (action)` gọi xuống các hàm `private` đơn nhiệm (`showList`, `showDetail`, `showAddForm`, `showEditForm`, `handleInsert`, `handleUpdate`, `handleDelete`, `handleDeleteMany` — mỗi hàm ~15–30 dòng).
4. **Guard Clause 1 dòng ở đầu hàm:** gọi `if (!AuthHelper.requireAdmin(req, resp)) return;` (hoặc `requireLogin`) trước khi định tuyến.

```java
@WebServlet("/admin/products")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
public class AdminProductServlet extends HttpServlet {
    private ProductBO productBO = new ProductBO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthHelper.requireAdmin(req, resp)) return;
        String action = getAction(req, "list");
        switch (action) {
            case "addForm":  showAddForm(req, resp); break;
            case "editForm": showEditForm(req, resp); break;
            default:         showList(req, resp); break;
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if (!AuthHelper.requireAdmin(req, resp)) return;
        String action = getAction(req, "");
        switch (action) {
            case "insert":     handleInsert(req, resp); break;
            case "update":     handleUpdate(req, resp); break;
            case "delete":     handleDelete(req, resp); break;
            case "deleteMany": handleDeleteMany(req, resp); break;
            default:           resp.sendRedirect(req.getContextPath() + "/admin/products");
        }
    }

    private String getAction(HttpServletRequest req, String defaultAction) {
        String action = req.getParameter("action");
        return (action == null || action.trim().isEmpty()) ? defaultAction : action.trim();
    }
}
```

### 10.2.2. Đặt Toàn Bộ JSP Trong `WebContent/WEB-INF/views/` (Thực Thi Cứng Luật #7 MVC)

> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]**
> - **Tên kỹ thuật:** Lưu mọi trang giao diện `.jsp` bên trong thư mục được bảo vệ **`WebContent/WEB-INF/views/`**; chỉ để duy nhất 1 tệp `WebContent/index.jsp` ở gốc (chuyển hướng sang `/home`).
> - **Tại sao bắt buộc:** Luật #7 MVC của Thầy Mai Văn Hà quy định *"Không được trực tiếp gọi trang JSP, mà phải thông qua Servlet"*. Mọi tệp trong `WEB-INF/` bị Tomcat tự động trả **HTTP 404** nếu gõ thẳng URL từ trình duyệt, nhưng `RequestDispatcher.forward(...)` phía Server vẫn nạp bình thường.
> - **Đối chiếu với code của giảng viên:** Giữ nguyên 100% `getServletContext().getRequestDispatcher(destination).forward(request, response)` của `MVCSample` — chỉ thêm tiền tố `/WEB-INF/views`.

### 10.2.3. Phân Quyền 3 Vai Trò (`guest`, `user`, `admin`) Bằng `HttpSession` + `controller/AuthHelper.java`

*(100% kiến thức trong bài giảng — sử dụng `HttpSession` và `response.sendRedirect(...)`, KHÔNG dùng `Filter` ngoài chương trình!)*

```java
package controller;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.bean.User;

public class AuthHelper {
    public static User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (User) session.getAttribute("currentUser");
    }

    public static boolean requireLogin(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        if (getCurrentUser(request) == null) {
            response.sendRedirect(request.getContextPath() + "/auth?action=loginForm");
            return false;
        }
        return true;
    }

    public static boolean requireAdmin(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        User u = getCurrentUser(request);
        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/auth?action=loginForm");
            return false;
        }
        if (!"admin".equals(u.getRole())) {
            response.sendRedirect(request.getContextPath() + "/home?error=forbidden");
            return false;
        }
        return true;
    }
}
```

### 10.2.4. Upload Ảnh Thật (`@MultipartConfig` + `Part`) & Phục Vụ Ảnh An Toàn (`ImageServlet`)

> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — BẮT BUỘC SỬ DỤNG]**
> - **Tên kỹ thuật:** `@MultipartConfig` trên `AdminProductServlet`, `javax.servlet.http.Part` (`request.getPart("imageFile")`), thư mục cố định **`System.getProperty("user.home") + File.separator + "fastfood_uploads"`**, và **`ImageServlet`** (`/image`) dùng `response.getOutputStream()` (có trong Slide Session 5 tr. 22) với fallback về `WebContent/images/`.
> - **Tại sao bắt buộc:** Lưu ảnh trong `getRealPath("/images")` sẽ bị xóa sạch mỗi lần Clean Tomcat trên Eclipse; lưu tại `user.home/fastfood_uploads` chạy được trên mọi máy Windows/Linux mà không hardcode ổ đĩa.

```java
Part imagePart = request.getPart("imageFile");
String fileName = oldImageName;
if (imagePart != null && imagePart.getSize() > 0) {
    String submitted = Paths.get(imagePart.getSubmittedFileName()).getFileName().toString();
    fileName = System.currentTimeMillis() + "_" + submitted;
    File uploadDir = new File(System.getProperty("user.home"), "fastfood_uploads");
    if (!uploadDir.exists()) uploadDir.mkdirs();
    imagePart.write(new File(uploadDir, fileName).getAbsolutePath());
}
```

### 10.2.5. Xóa Nhiều Bản Ghi Bằng Checkbox (`getParameterValues`) & Toàn Vẹn Khóa Ngoại (`ON DELETE RESTRICT`)

> ⚠️ **[KIẾN THỨC NGOÀI BÀI GIẢNG — MỞ RỘNG TỪ `xoatatca` VIDEO 1]**
> - **Tên kỹ thuật:** **`request.getParameterValues("selectedIds")`** trả về `String[]` (kiểm tra `ids != null` tránh `NullPointerException`, tương đương `isset()` bên PHP).
> - **Quy tắc nghiệp vụ an toàn (`ON DELETE RESTRICT` + kiểm tra BO/DAO):**
>   - Danh mục `0` món, Món ăn hoặc Tài khoản chưa từng phát sinh đơn hàng → cho **Xóa hẳn (`DELETE FROM`)**.
>   - Danh mục đang có món, Món/Tài khoản đã phát sinh đơn hàng (hoặc Admin tự chọn xóa chính tài khoản đang đăng nhập) → **chặn xóa an toàn không crash**, báo rõ lý do và gợi ý đổi `status = 0` (*Ngừng bán / Khóa tài khoản*). Khi xóa nhiều Checkbox hỗn hợp, xóa các mục hợp lệ, bỏ qua mục đang có ràng buộc và báo thống kê cụ thể (*"Đã xóa X mục; Y mục không thể xóa do đã có đơn hàng"*).

---

## 10.3. Hợp Đồng Kỹ Thuật, Nghiệp Vụ & Quy Trình GitHub Flow (Team 3 Người)

### 10.3.1. Hợp Đồng CSDL, Khóa Session & Quy Tắc Nghiệp Vụ Cốt Lõi
- **Database:** `fastfood_online` (`CHARACTER SET utf8 COLLATE utf8_unicode_ci`, 5 bảng: `users`, `categories`, `products`, `orders`, `order_details` với `ON DELETE RESTRICT` trên `products.category_id`, `orders.user_id`, `order_details.product_id`).
- **6 JavaBeans trong `src/model/bean/`:** `User`, `Category`, `Product`, `CartItem`, `Order`, `OrderDetail`.
- **2 Khóa `HttpSession` thống nhất:** `"currentUser"` (`model.bean.User`: `null` = `guest`, `role="user"` / `"admin"`) và `"cart"` (`LinkedHashMap<Integer, CartItem>`).
- **Quy tắc Menu & Đơn hàng:**
  - Menu khách hàng (`/home`, `/products`) chỉ hiển thị `products.status = 1`; lọc vào danh mục `0` món hiện *"Danh mục này hiện chưa có món ăn nào."*
  - Thêm giỏ & Checkout kiểm tra lại `product.getStatus() == 1` ở phía Server.
  - Luồng `orders.status` đi **1 chiều**: `Chờ xác nhận` → `Đang giao` → `Hoàn thành` (hoặc `Đã hủy` khi chưa `Hoàn thành`; khóa `Hoàn thành` & `Đã hủy`).
  - User được tự **Hủy đơn (`POST`)** khi đơn ở `Chờ xác nhận`; `OrderServlet` luôn kiểm tra **`order.getUserId() == currentUser.getId()`** ở cả Xem chi tiết và Hủy đơn (chống IDOR).

### 10.3.2. Hợp Đồng Bảng URL Servlet ↔ Chủ Sở Hữu File (Zero Merge Conflict)

| Thành viên | Servlet URL (`@WebServlet`) | Các file JSP sở hữu (`WebContent/WEB-INF/views/...`) | Các file Model & Tài nguyên sở hữu |
|---|---|---|---|
| **TV1 — Tech Lead & Auth** | `/auth` (`AuthServlet`), `/admin/dashboard` (`AdminDashboardServlet`), `/admin/users` (`AdminUserServlet`) | `auth/login.jsp`, `auth/register.jsp`, `admin/dashboard.jsp`, `admin/userList.jsp`, `admin/userForm.jsp` | `.gitignore`, `README.md`, `web.xml`, `index.jsp`, `DBConnect`, 6 `model.bean/*`, `AuthHelper`, `UserDAO`, `UserBO` |
| **TV2 — Storefront, Search & Cart** | `/home` (`HomeServlet`), `/products` (`ProductServlet`), `/cart` (`CartServlet`), `/profile` (`ProfileServlet`) | `common/header.jsp`, `common/footer.jsp`, `user/home.jsp`, `user/productList.jsp`, `user/productDetail.jsp`, `user/cart.jsp`, `user/profile.jsp` | `Database/fastfood_online.sql`, `css/style.css`, `js/validate.js`, ảnh mẫu `WebContent/images/` (gọi `CategoryBO`, `ProductBO`, `UserBO`) |
| **TV3 — Admin Catalog & Order** | `/image` (`ImageServlet`), `/admin/categories` (`AdminCategoryServlet`), `/admin/products` (`AdminProductServlet`), `/orders` (`OrderServlet`), `/admin/orders` (`AdminOrderServlet`) | `order/checkout.jsp`, `order/orderHistory.jsp`, `order/orderDetail.jsp`, `admin/categoryList.jsp`, `admin/categoryForm.jsp`, `admin/productList.jsp`, `admin/productForm.jsp`, `admin/orderList.jsp`, `admin/orderDetailAdmin.jsp` | `CategoryDAO`/`BO`, `ProductDAO`/`BO`, `OrderDAO`/`BO` |

### 10.3.3. Quy Trình GitHub Flow 6 Bước (Đồng Bộ 100% Theo `Git Work-Ready Workshop.pptx.pdf`)
- **Mô hình nhánh:** **GitHub Flow thuần** — 1 nhánh gốc duy nhất **`main`** (bật **Branch Protection**, cấm `git push` thẳng) + nhánh ngắn hạn theo từng **GitHub Issue (1 task = 1 nhánh)** đặt tên theo công thức **`[tiền_tố]/ISSUE-[mã]-[mô_tả_ngắn]`** (`feat/`, `fix/`, `hotfix/`, VD: `feat/ISSUE-01-setup-core`, `feat/ISSUE-05-storefront-search`, `fix/ISSUE-11-qa-polish`).
- **6 bước bắt buộc cho mọi task:** (1) `git switch main` → `git pull` → `git switch -c feat/ISSUE-XX-...`; (2) Code & commit nhỏ rõ ràng (`feat(module): ...`, `fix(module): ...`); (3) Cập nhật `main` mới nhất (`git fetch origin` → `git merge origin/main`), test xanh trên Tomcat 9 local rồi `git push -u origin ...` & tạo **Pull Request**; (4) Tech Lead Review PR theo DoD; (5) Merge PR vào `main`; (6) **Xóa nhánh ngay sau khi merge** (cả trên GitHub lẫn local `git branch -d`).
- **Hoàn tác an toàn:** Commit **chưa push** ở máy local dùng `git restore` / `git stash` / `git reset`; commit **đã push** lên GitHub chỉ được dùng **`git revert`**.
- **`.gitignore` chuẩn Eclipse nộp full source-code:** **Commit** `.project`, `.classpath`, `.settings/` và `WebContent/WEB-INF/lib/mysql-connector-j-8.0.33.jar`; **bỏ qua** `build/`, `*.class`, `.metadata/`, `Thumbs.db`, `.DS_Store`.
- **Checklist duyệt PR (DoD):** (1) Biên dịch sạch (cú pháp Java 8+); (2) Đạt 7 nguyên tắc MVC & Clean Resource Servlet (`doGet` đọc / `doPost` ghi + `sendRedirect`, không God Method); (3) Form Sửa `SELECT` lại DB theo ID + khóa chính `readonly` + khóa ngoại `<select>`; (4) Đóng đủ `rs`/`ps`/`conn`; (5) `AuthHelper` + kiểm tra `ON DELETE RESTRICT` & IDOR; (6) Không AJAX, không `.htm`, test xanh trên Tomcat 9.

---

## 10.4. Quy Tắc Chế Độ AI Mentor Mode (Áp Dụng Xuyên Suốt Dự Án)

1. **AI KHÔNG trực tiếp tạo hay sửa file mã nguồn dự án (`.java`, `.jsp`, `.sql`, `.css`, `.js`, `web.xml`, `.gitignore`, `README.md`) trong thư mục workspace.**
2. Khi sinh viên yêu cầu làm một tính năng/file thuộc Sprint hiện tại:
   - AI **gen mã nguồn chuẩn sạch từng file ra tin nhắn** (bám 100% tài liệu này; nếu có kỹ thuật ngoài bài giảng thì gắn khối `⚠️ [KIẾN THỨC NGOÀI BÀI GIẢNG]` giải thích tường minh từng dòng).
   - Sinh viên tự đọc hiểu và **tự code vào Eclipse** trên nhánh `feat/ISSUE-XX-...` của mình.
   - Sinh viên dán code hoặc báo đã code xong → AI thực hiện **Code Review** (soi lỗi biên dịch, kiểm tra 7 nguyên tắc MVC, Clean Servlet, quy tắc Video 1) và cấp **Kịch bản Test cụ thể** để sinh viên chạy kiểm chứng trên Tomcat 9 + phpMyAdmin!
