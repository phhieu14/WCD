package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hr_manage",
                    "root",
                    ""
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
