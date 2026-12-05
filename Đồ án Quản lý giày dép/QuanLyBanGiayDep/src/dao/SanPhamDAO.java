package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.SanPham;
import util.DBConnection;

public class SanPhamDAO {

    private SanPham map(ResultSet rs) throws SQLException {
        return new SanPham(rs.getString("MaSP"), rs.getString("TenSP"),
            rs.getString("MaLoai"), rs.getString("MaNCC"), rs.getInt("Size"),
            rs.getString("MauSac"), rs.getLong("GiaNhap"), rs.getLong("GiaBan"),
            rs.getInt("SoLuongTon"));
    }

    /** Lấy tất cả hoặc tìm theo mã / tên (keyword rỗng = lấy tất cả). */
    public List<SanPham> timKiem(String keyword) throws SQLException {
        String sql = "SELECT * FROM SanPham WHERE MaSP LIKE ? OR TenSP LIKE ? ORDER BY MaSP";
        List<SanPham> ds = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String k = "%" + keyword.trim() + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(map(rs));
            }
        }
        return ds;
    }

    public void them(SanPham s) throws SQLException {
        String sql = "INSERT INTO SanPham (MaSP,TenSP,MaLoai,MaNCC,Size,MauSac,GiaNhap,GiaBan,SoLuongTon) "
                   + "VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getMaSP());
            ps.setString(2, s.getTenSP());
            ps.setString(3, s.getMaLoai());
            ps.setString(4, s.getMaNCC());
            ps.setInt(5, s.getSize());
            ps.setString(6, s.getMauSac());
            ps.setLong(7, s.getGiaNhap());
            ps.setLong(8, s.getGiaBan());
            ps.setInt(9, s.getSoLuongTon());
            ps.executeUpdate();
        }
    }

    public int sua(SanPham s) throws SQLException {
        String sql = "UPDATE SanPham SET TenSP=?,MaLoai=?,MaNCC=?,Size=?,MauSac=?,"
                   + "GiaNhap=?,GiaBan=?,SoLuongTon=? WHERE MaSP=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getTenSP());
            ps.setString(2, s.getMaLoai());
            ps.setString(3, s.getMaNCC());
            ps.setInt(4, s.getSize());
            ps.setString(5, s.getMauSac());
            ps.setLong(6, s.getGiaNhap());
            ps.setLong(7, s.getGiaBan());
            ps.setInt(8, s.getSoLuongTon());
            ps.setString(9, s.getMaSP());
            return ps.executeUpdate();
        }
    }

    public int xoa(String maSP) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM SanPham WHERE MaSP=?")) {
            ps.setString(1, maSP);
            return ps.executeUpdate();
        }
    }

    /** Lấy danh sách {mã, tên} từ bảng danh mục để đổ vào ComboBox. */
    public List<String[]> layDanhMuc(String bang, String cotMa, String cotTen) throws SQLException {
        List<String[]> ds = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT " + cotMa + ", " + cotTen + " FROM " + bang)) {
            while (rs.next()) ds.add(new String[]{rs.getString(1), rs.getString(2)});
        }
        return ds;
    }
}
