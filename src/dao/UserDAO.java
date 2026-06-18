package dao;

import model.User;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // Register User
    public boolean registerUser(User user) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    // Login User
    public boolean loginUser(
            String email,
            String password) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }

    // View Users
    public void viewUsers() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== USERS =====");

            while (rs.next()) {

                System.out.println(
                        "ID : "
                                + rs.getInt("user_id"));

                System.out.println(
                        "Name : "
                                + rs.getString("name"));

                System.out.println(
                        "Email : "
                                + rs.getString("email"));

                System.out.println(
                        "----------------");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }

    // Delete User
    public boolean deleteUser(int userId) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM users WHERE user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }
}