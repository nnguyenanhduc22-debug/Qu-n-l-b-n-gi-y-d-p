-- Tạo CSDL và bảng
CREATE DATABASE QuanLyBanGiayDep;
GO
USE QuanLyBanGiayDep;
GO

CREATE TABLE NhanVien (
    MaNV        VARCHAR(10)   NOT NULL PRIMARY KEY,
    HoTen       NVARCHAR(100) NOT NULL,
    GioiTinh    NVARCHAR(5)   CHECK (GioiTinh IN (N'Nam', N'Nữ')),
    NgaySinh    DATE,
    SoDienThoai VARCHAR(15)   UNIQUE,
    DiaChi      NVARCHAR(200),
    ChucVu      NVARCHAR(50)  NOT NULL
);

CREATE TABLE TaiKhoan (
    TenDangNhap VARCHAR(50)  NOT NULL PRIMARY KEY,
    MatKhau     VARCHAR(255) NOT NULL,
    VaiTro      NVARCHAR(20) NOT NULL CHECK (VaiTro IN (N'Admin', N'NhanVien')),
    MaNV        VARCHAR(10)  NOT NULL UNIQUE,
    CONSTRAINT FK_TaiKhoan_NhanVien FOREIGN KEY (MaNV)
        REFERENCES NhanVien(MaNV) ON DELETE CASCADE
);

CREATE TABLE KhachHang (
    MaKH        VARCHAR(10)   NOT NULL PRIMARY KEY,
    HoTen       NVARCHAR(100) NOT NULL,
    SoDienThoai VARCHAR(15)   UNIQUE,
    DiaChi      NVARCHAR(200),
    Email       VARCHAR(100)
);

CREATE TABLE LoaiSanPham (
    MaLoai  VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenLoai NVARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE NhaCungCap (
    MaNCC       VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenNCC      NVARCHAR(150) NOT NULL,
    SoDienThoai VARCHAR(15),
    DiaChi      NVARCHAR(200)
);

CREATE TABLE SanPham (
    MaSP       VARCHAR(10)   NOT NULL PRIMARY KEY,
    TenSP      NVARCHAR(150) NOT NULL,
    MaLoai     VARCHAR(10)   NOT NULL,
    MaNCC      VARCHAR(10)   NOT NULL,
    Size       INT           CHECK (Size BETWEEN 30 AND 48),
    MauSac     NVARCHAR(30),
    GiaNhap    DECIMAL(18,0) NOT NULL CHECK (GiaNhap >= 0),
    GiaBan     DECIMAL(18,0) NOT NULL CHECK (GiaBan >= 0),
    SoLuongTon INT           NOT NULL DEFAULT 0 CHECK (SoLuongTon >= 0),
    CONSTRAINT FK_SanPham_Loai FOREIGN KEY (MaLoai) REFERENCES LoaiSanPham(MaLoai),
    CONSTRAINT FK_SanPham_NCC  FOREIGN KEY (MaNCC)  REFERENCES NhaCungCap(MaNCC)
);

CREATE TABLE HoaDon (
    MaHD     VARCHAR(10)   NOT NULL PRIMARY KEY,
    NgayLap  DATETIME      NOT NULL DEFAULT GETDATE(),
    MaNV     VARCHAR(10)   NOT NULL,
    MaKH     VARCHAR(10)   NULL,
    TongTien DECIMAL(18,0) NOT NULL DEFAULT 0,
    CONSTRAINT FK_HoaDon_NhanVien  FOREIGN KEY (MaNV) REFERENCES NhanVien(MaNV),
    CONSTRAINT FK_HoaDon_KhachHang FOREIGN KEY (MaKH) REFERENCES KhachHang(MaKH)
);

CREATE TABLE ChiTietHoaDon (
    MaHD    VARCHAR(10)   NOT NULL,
    MaSP    VARCHAR(10)   NOT NULL,
    SoLuong INT           NOT NULL CHECK (SoLuong > 0),
    DonGia  DECIMAL(18,0) NOT NULL CHECK (DonGia >= 0),
    CONSTRAINT PK_CTHD PRIMARY KEY (MaHD, MaSP),
    CONSTRAINT FK_CTHD_HoaDon  FOREIGN KEY (MaHD) REFERENCES HoaDon(MaHD) ON DELETE CASCADE,
    CONSTRAINT FK_CTHD_SanPham FOREIGN KEY (MaSP) REFERENCES SanPham(MaSP)
);
GO

-- Dữ liệu mẫu
USE QuanLyBanGiayDep;
GO
INSERT INTO NhanVien VALUES
('NV001',N'Nguyễn Văn An',N'Nam','1995-03-12','0901000001',N'Hà Nội',N'Quản lý'),
('NV002',N'Trần Thị Bình',N'Nữ','1998-07-25','0901000002',N'Hà Nội',N'Thu ngân'),
('NV003',N'Lê Minh Cường',N'Nam','2000-11-02','0901000003',N'Hải Phòng',N'Bán hàng');

INSERT INTO TaiKhoan VALUES
('admin','123456',N'Admin','NV001'),
('binh','123456',N'NhanVien','NV002'),
('cuong','123456',N'NhanVien','NV003');

INSERT INTO KhachHang VALUES
('KH001',N'Phạm Thu Hà','0912000001',N'Hà Nội','ha@gmail.com'),
('KH002',N'Đỗ Quang Huy','0912000002',N'Bắc Ninh','huy@gmail.com');

INSERT INTO LoaiSanPham VALUES
('L01',N'Giày thể thao'),('L02',N'Giày da'),('L03',N'Dép'),('L04',N'Sandal');

INSERT INTO NhaCungCap VALUES
('NCC01',N'Công ty Giày Thượng Đình','0243111111',N'Hà Nội'),
('NCC02',N'Công ty Biti''s','0283222222',N'TP. Hồ Chí Minh');

INSERT INTO SanPham VALUES
('SP001',N'Giày chạy bộ Hunter','L01','NCC02',40,N'Trắng',350000,520000,30),
('SP002',N'Giày da công sở','L02','NCC01',41,N'Đen',400000,650000,20),
('SP003',N'Dép quai ngang','L03','NCC02',39,N'Xanh',80000,150000,50),
('SP004',N'Sandal nữ quai mảnh','L04','NCC01',37,N'Nâu',120000,230000,25);

INSERT INTO HoaDon VALUES
('HD001','2026-11-20','NV002','KH001',1190000),
('HD002','2026-11-21','NV003',NULL,150000);

INSERT INTO ChiTietHoaDon VALUES
('HD001','SP001',1,520000),
('HD001','SP002',1,650000),
('HD001','SP003',1,150000),
('HD002','SP003',1,150000);
GO
