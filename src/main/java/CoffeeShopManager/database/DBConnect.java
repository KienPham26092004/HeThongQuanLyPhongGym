package CoffeeShopManager.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    private static final String URL = "jdbc:mysql://localhost:3307/coffee_store";
    private static final String USER = "root";
    private static final String PASS = "123456";

    public static Connection getConnection(){
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Mở kết nối
            conn = DriverManager.getConnection(URL,USER,PASS);
            System.out.println("Kết nối CSDL thành công !");

        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Lỗi: Không thể kết nối đến Database! Sai URL, User hoặc pass.");
            e.printStackTrace();
        }
        return conn;
    }
}
