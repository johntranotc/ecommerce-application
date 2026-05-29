package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Class tiện ích kết nối database
public class DBUtils {

    // Thông tin database thật của bạn
    private static final String DB_NAME = "Project";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "12345";

    // URL kết nối SQL Server
    private static final String DB_URL
            = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=" + DB_NAME + ";"
            + "encrypt=false;"
            + "trustServerCertificate=true;"
            + "sendStringParametersAsUnicode=true;";

    // Hàm lấy connection
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}
