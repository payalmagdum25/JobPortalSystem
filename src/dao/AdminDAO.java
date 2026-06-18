package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAO {

    // Total Users
    public int getUserCount() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM users";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return 0;
    }

    // Total Companies
    public int getCompanyCount() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM companies";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return 0;
    }

    // Total Jobs
    public int getJobCount() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM jobs";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return 0;
    }

    // Total Applications
    public int getApplicationCount() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM applications";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return 0;
    }

    // Display Dashboard
    public void showDashboard() {

        System.out.println(
                "\n===== ADMIN DASHBOARD =====");

        System.out.println(
                "Total Users : "
                        + getUserCount());

        System.out.println(
                "Total Companies : "
                        + getCompanyCount());

        System.out.println(
                "Total Jobs : "
                        + getJobCount());

        System.out.println(
                "Total Applications : "
                        + getApplicationCount());

        System.out.println(
                "============================");
    }
}