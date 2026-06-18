package ui;

import dao.AdminDAO;

import javax.swing.*;

public class AdminDashboardFrame extends JFrame {

    JLabel lblUsers;
    JLabel lblCompanies;
    JLabel lblJobs;
    JLabel lblApplications;

    JButton btnRefresh;

    public AdminDashboardFrame() {

        setTitle("Admin Dashboard");

        setSize(600,450);

        setLayout(null);

        JLabel title =
                new JLabel(
                        "ADMIN DASHBOARD");

        title.setBounds(
                220,
                20,
                200,
                30);

        lblUsers =
                new JLabel();

        lblUsers.setBounds(
                100,
                100,
                300,
                30);

        lblCompanies =
                new JLabel();

        lblCompanies.setBounds(
                100,
                150,
                300,
                30);

        lblJobs =
                new JLabel();

        lblJobs.setBounds(
                100,
                200,
                300,
                30);

        lblApplications =
                new JLabel();

        lblApplications.setBounds(
                100,
                250,
                300,
                30);

        btnRefresh =
                new JButton(
                        "Refresh");

        btnRefresh.setBounds(
                220,
                330,
                120,
                40);

        add(title);
        add(lblUsers);
        add(lblCompanies);
        add(lblJobs);
        add(lblApplications);
        add(btnRefresh);

        loadDashboard();

        btnRefresh.addActionListener(
                e -> loadDashboard());

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setVisible(true);
    }

    private void loadDashboard() {

        AdminDAO dao =
                new AdminDAO();

        lblUsers.setText(
                "Total Users : "
                        + dao.getUserCount());

        lblCompanies.setText(
                "Total Companies : "
                        + dao.getCompanyCount());

        lblJobs.setText(
                "Total Jobs : "
                        + dao.getJobCount());

        lblApplications.setText(
                "Total Applications : "
                        + dao.getApplicationCount());
    }
}