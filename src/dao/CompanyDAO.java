package dao;

import model.Company;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CompanyDAO {

    // Register Company
    public boolean registerCompany(Company company) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO companies(company_name,email,password) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    company.getCompanyName());

            ps.setString(2,
                    company.getEmail());

            ps.setString(3,
                    company.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    // Company Login
    public boolean loginCompany(
            String email,
            String password) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM companies WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    // View Companies
    public void viewCompanies() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM companies";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== COMPANIES =====");

            while (rs.next()) {

                System.out.println(
                        "Company ID : "
                                + rs.getInt("company_id"));

                System.out.println(
                        "Company Name : "
                                + rs.getString("company_name"));

                System.out.println(
                        "Email : "
                                + rs.getString("email"));

                System.out.println(
                        "-------------------------");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }

    // Delete Company
    public boolean deleteCompany(int companyId) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM companies WHERE company_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, companyId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }
}