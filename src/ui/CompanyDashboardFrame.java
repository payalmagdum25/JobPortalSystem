package ui;

import javax.swing.*;

public class CompanyDashboardFrame extends JFrame {

    public CompanyDashboardFrame() {

        setTitle("Company Dashboard");

        setSize(800, 550);

        setLayout(null);

        JLabel title =
                new JLabel(
                        "COMPANY DASHBOARD");

        title.setBounds(
                280,
                30,
                250,
                30);

        JButton btnPostJob =
                new JButton(
                        "Post Job");

        btnPostJob.setBounds(
                80,
                120,
                180,
                60);

        JButton btnViewJobs =
                new JButton(
                        "View Jobs");

        btnViewJobs.setBounds(
                300,
                120,
                180,
                60);

        JButton btnDeleteJob =
                new JButton(
                        "Delete Job");

        btnDeleteJob.setBounds(
                520,
                120,
                180,
                60);

        JButton btnStatistics =
                new JButton(
                        "Statistics");

        btnStatistics.setBounds(
                190,
                250,
                180,
                60);

        JButton btnLogout =
                new JButton(
                        "Logout");

        btnLogout.setBounds(
                430,
                250,
                180,
                60);

        add(title);
        add(btnPostJob);
        add(btnViewJobs);
        add(btnDeleteJob);
        add(btnStatistics);
        add(btnLogout);

        btnPostJob.addActionListener(
                e -> new PostJobFrame());

        btnViewJobs.addActionListener(
                e -> new ViewJobsFrame());

        btnDeleteJob.addActionListener(
                e -> JOptionPane.showMessageDialog(
                        null,
                        "Delete Job Module"));

        btnStatistics.addActionListener(
                e -> JOptionPane.showMessageDialog(
                        null,
                        "Statistics Module"));

        btnLogout.addActionListener(
                e -> {

                    dispose();

                    new LoginFrame();
                });

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setVisible(true);
    }
}