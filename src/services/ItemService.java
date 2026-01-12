package services;
import db.DBConnection;
import java.sql.*;

public class ItemService {

    public static void showItems() {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT i.id, i.title, i.category, " +
                "IFNULL(AVG(r.score), i.rating) AS avg_rating " +
                "FROM items i " +
                "LEFT JOIN ratings r ON i.id = r.item_id " +
                "GROUP BY i.id"
            );

            ResultSet rs = ps.executeQuery();

            System.out.println("\nAvailable Items:");
            while(rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("title") + " " +
                    rs.getString("category") +
                    " ⭐" +
                    String.format("%.2f", rs.getDouble("avg_rating"))
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
