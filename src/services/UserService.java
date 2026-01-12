package services;
import db.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class UserService {

    public static int register() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Email: ");
        String email = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(name,email,password) VALUES(?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1,name);
            ps.setString(2,email);
            ps.setString(3,pass);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()) return rs.getInt(1);

        } catch(Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static int login() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Email: ");
        String email = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT id FROM users WHERE email=? AND password=?"
            );

            ps.setString(1,email);
            ps.setString(2,pass);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) return rs.getInt("id");

        } catch(Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
