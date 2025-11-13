package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    private static final String URL =
        "jdbc:mysql://127.0.0.1:3306/small_bookstore?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASS = "031006";  // your MySQL password

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
