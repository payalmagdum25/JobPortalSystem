package dao;

import model.Application;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ApplicationDAO {

    // Apply Job
    public boolean applyJob(Application application) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO applications(user_id,job_id,resume,status) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    application.getUserId());

            ps.setInt(2,
                    application.getJobId());

            ps.setString(3,
                    application.getResume());

            ps.setString(4,
                    application.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }

    // View Applications
    public void viewApplications() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM applications";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== APPLICATIONS =====");

            while (rs.next()) {

                System.out.println(
                        "Application ID : "
                                + rs.getInt("application_id"));

                System.out.println(
                        "User ID : "
                                + rs.getInt("user_id"));

                System.out.println(
                        "Job ID : "
                                + rs.getInt("job_id"));

                System.out.println(
                        "Resume : "
                                + rs.getString("resume"));

                System.out.println(
                        "Status : "
                                + rs.getString("status"));

                System.out.println(
                        "------------------------");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }

    // Update Application Status
    public boolean updateStatus(
            int applicationId,
            String status) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE applications SET status=? WHERE application_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, applicationId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }

    // Total Applications Count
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
}