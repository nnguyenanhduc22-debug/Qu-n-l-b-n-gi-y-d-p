# Phần mềm quản lý bán giày dép (Java Swing + SQL Server)

Đồ án Java: phần mềm quản lý bán giày dép, kết nối SQL Server qua JDBC.

## Chức năng
- Đăng nhập (kiểm tra tài khoản trong bảng `TaiKhoan`)
- Quản lý sản phẩm: thêm, sửa, xóa, tìm kiếm
- Quản lý khách hàng: thêm, sửa, xóa, tìm kiếm
- Gồm 4 form: `LoginForm`, `MainForm`, `SanPhamForm`, `KhachHangForm`

## Cấu trúc
```
src/util/DBConnection.java   kết nối CSDL
src/model/                   lớp đối tượng (SanPham, KhachHang)
src/dao/                     truy vấn SQL (SanPhamDAO, KhachHangDAO, TaiKhoanDAO)
src/gui/                     giao diện Swing
database/QuanLyBanGiayDep.sql  script tạo CSDL + dữ liệu mẫu
```

## Cách chạy (Eclipse)
0. File -> Import -> General -> Existing Projects into Workspace -> chọn thư mục project -> Finish.
1. Mở SSMS, chạy `database/QuanLyBanGiayDep.sql`.
2. Bật TCP/IP (cổng 1433) và chế độ đăng nhập SQL Server Authentication.
3. Sửa `USER`, `PASS` trong `src/util/DBConnection.java`.
4. Tải `mssql-jdbc-xx.x.x.jreXX.jar`, chép vào thư mục `lib`, chuột phải file jar -> Build Path -> Add to Build Path.
5. Chạy `gui.LoginForm`. Tài khoản mẫu: `admin` / `123456`.
