package ui;

import util.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewJobsFrame extends JFrame {

    JTable table;

    public ViewJobsFrame() {

        setTitle("Available Jobs");

        setSize(800,500);

        setLayout(null);

        JLabel title =
                new JLabel(
                        "AVAILABLE JOBS");

        title.setBounds(
                330,
                20,
                200,
                30);

        String columns[] =
                {
                        "Job ID",
                        "Company ID",
                        "Title",
                        "Location",
                        "Salary"
                };

        DefaultTableModel model =
                new DefaultTableModel(
                        columns,
                        0);

        table =
                new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                30,
                70,
                720,
                320);

        add(title);
        add(scrollPane);

        loadJobs(model);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setVisible(true);
    }

    private void loadJobs(
            DefaultTableModel model) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM jobs";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next())
            {
                model.addRow(
                        new Object[]
                                {
                                        rs.getInt("job_id"),
                                        rs.getInt("company_id"),
                                        rs.getString("title"),
                                        rs.getString("location"),
                                        rs.getDouble("salary")
                                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage());
        }
    }
}