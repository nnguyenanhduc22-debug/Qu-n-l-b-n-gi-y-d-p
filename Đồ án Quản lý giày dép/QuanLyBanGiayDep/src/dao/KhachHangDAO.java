package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.KhachHang;
import util.DBConnection;

public class KhachHangDAO {

    /** Lấy tất cả hoặc tìm theo mã / tên / số điện thoại. */
    public List<KhachHang> timKiem(String keyword) throws SQLException {
        String sql = "SELECT * FROM KhachHang WHERE MaKH LIKE ? OR HoTen LIKE ? OR SoDienThoai LIKE ? ORDER BY MaKH";
        List<KhachHang> ds = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String k = "%" + keyword.trim() + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            ps.setString(3, k);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ds.add(new KhachHang(rs.getString("MaKH"), rs.getString("HoTen"),
                        rs.getString("SoDienThoai"), rs.getString("DiaChi"), rs.getString("Email")));
                }
            }
        }
        return ds;
    }

    public void them(KhachHang k) throws SQLException {
        String sql = "INSERT INTO KhachHang (MaKH,HoTen,SoDienThoai,DiaChi,Email) VALUES (?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, k.getMaKH());
            ps.setString(2, k.getHoTen());
            ps.setString(3, k.getSoDienThoai());
            ps.setString(4, k.getDiaChi());
            ps.setString(5, k.getEmail());
            ps.executeUpdate();
        }
    }

    public int sua(KhachHang k) throws SQLException {
        String sql = "UPDATE KhachHang SET HoTen=?,SoDienThoai=?,DiaChi=?,Email=? WHERE MaKH=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, k.getHoTen());
            ps.setString(2, k.getSoDienThoai());
            ps.setString(3, k.getDiaChi());
            ps.setString(4, k.getEmail());
            ps.setString(5, k.getMaKH());
            return ps.executeUpdate();
        }
    }

    public int xoa(String maKH) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM KhachHang WHERE MaKH=?")) {
            ps.setString(1, maKH);
            return ps.executeUpdate();
        }
    }
}
