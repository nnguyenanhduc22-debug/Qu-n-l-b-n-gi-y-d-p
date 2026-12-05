package dao;

import java.sql.*;
import util.DBConnection;

public class TaiKhoanDAO {
    /** Trả về vai trò (Admin/NhanVien) nếu đăng nhập đúng, ngược lại trả về null. */
    public String dangNhap(String user, String pass) throws SQLException {
        String sql = "SELECT VaiTro FROM TaiKhoan WHERE TenDangNhap = ? AND MatKhau = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("VaiTro") : null;
            }
        }
    }
}
