package db;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/recommendation_db",
                "root",
                "v1i8s1h1@2005"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
