package dao;

import model.Job;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JobDAO {

    // Post Job
    public boolean postJob(Job job) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO jobs(company_id,title,location,salary,description) VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, job.getCompanyId());
            ps.setString(2, job.getTitle());
            ps.setString(3, job.getLocation());
            ps.setDouble(4, job.getSalary());
            ps.setString(5, job.getDescription());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return false;
        }
    }

    // View All Jobs
    public void viewJobs() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM jobs";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println("\n===== JOB LIST =====");

            while (rs.next()) {

                System.out.println(
                        "Job ID : " +
                                rs.getInt("job_id"));

                System.out.println(
                        "Company ID : " +
                                rs.getInt("company_id"));

                System.out.println(
                        "Title : " +
                                rs.getString("title"));

                System.out.println(
                        "Location : " +
                                rs.getString("location"));

                System.out.println(
                        "Salary : " +
                                rs.getDouble("salary"));

                System.out.println(
                        "Description : " +
                                rs.getString("description"));

                System.out.println(
                        "-------------------------");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // Search Job
    public void searchJob(String title) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM jobs WHERE title LIKE ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    "%" + title + "%");

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== SEARCH RESULT =====");

            while (rs.next()) {

                System.out.println(
                        "Job ID : " +
                                rs.getInt("job_id"));

                System.out.println(
                        "Company ID : " +
                                rs.getInt("company_id"));

                System.out.println(
                        "Title : " +
                                rs.getString("title"));

                System.out.println(
                        "Location : " +
                                rs.getString("location"));

                System.out.println(
                        "Salary : " +
                                rs.getDouble("salary"));

                System.out.println(
                        "Description : " +
                                rs.getString("description"));

                System.out.println(
                        "-------------------------");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }

    // Delete Job
    public boolean deleteJob(int jobId) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM jobs WHERE job_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, jobId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }
}