package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/userdb?useSSL=false&serverTimezone=UTC";

    private static final String USER = "javauser";
    private static final String PASSWORD = "java123";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("DB CONNECTED SUCCESSFULLY"); // DEBUG LINE
            return con;

        } catch (Exception e) {
            System.out.println("DB CONNECTION FAILED");
            e.printStackTrace();
            return null;
        }
    }
}
