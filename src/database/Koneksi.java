package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/db_fitzone?useSSL=false&serverTimezone=Asia/Jakarta";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "MySQL Connector/J belum terbaca. Letakkan file mysql-connector-j-*.jar di folder lib proyek, "
                            + "pastikan .vscode/settings.json memuat lib/**/*.jar, lalu reload VS Code.",
                    e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
