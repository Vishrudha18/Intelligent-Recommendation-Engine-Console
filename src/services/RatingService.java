package services;
import db.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class RatingService {

    public static void rateItem(int userId) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Item ID: ");
        int itemId = sc.nextInt();

        try {
            Connection con = DBConnection.getConnection();

            // 🔎 Check if already rated
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM ratings WHERE user_id=? AND item_id=?"
            );
            check.setInt(1, userId);
            check.setInt(2, itemId);

            ResultSet rs = check.executeQuery();

            if(rs.next()) {
                System.out.println("❌ You already rated this item!");
                return;
            }

            // ⭐ New rating
            System.out.print("Give rating (1.0 - 5.0): ");
            double score = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO ratings(user_id,item_id,score) VALUES(?,?,?)"
            );

            ps.setInt(1,userId);
            ps.setInt(2,itemId);
            ps.setDouble(3,score);

            ps.executeUpdate();

            System.out.println("✅ Rating submitted!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
