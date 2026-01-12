package services;
import db.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class RecommendationService {

    public static void recommend(int userId) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter category: ");
        String category = sc.next();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT i.title, AVG(r.score) avg_rating " +
                "FROM items i " +
                "LEFT JOIN ratings r ON i.id = r.item_id " +
                "WHERE i.category = ? " +
                "GROUP BY i.id " +
                "ORDER BY avg_rating DESC"
            );

            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Smart Recommendations ---");

            boolean found = false;
            while(rs.next()) {
                found = true;
                System.out.println(
                    rs.getString("title") +
                    " ⭐ " +
                    String.format("%.2f", rs.getDouble("avg_rating"))
                );
            }

            if(!found)
                System.out.println("No items found for this category!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
