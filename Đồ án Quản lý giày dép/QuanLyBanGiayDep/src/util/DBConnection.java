package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Kết nối SQL Server qua JDBC. Sửa USER/PASS cho đúng máy của bạn. */
public class DBConnection {
    private static final String URL =
        "jdbc:sqlserver://localhost:1433;databaseName=QuanLyBanGiayDep;"
      + "encrypt=true;trustServerCertificate=true";
    private static final String USER = "sa";
    private static final String PASS = "your_password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
