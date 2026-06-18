package ui;

import javax.swing.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Job Portal Dashboard");

        setSize(800, 550);

        setLayout(null);

        JLabel title =
                new JLabel(
                        "WELCOME TO JOB PORTAL");

        title.setBounds(
                280,
                30,
                250,
                30);

        JButton btnViewJobs =
                new JButton(
                        "View Jobs");

        btnViewJobs.setBounds(
                80,
                120,
                180,
                60);

        JButton btnApplyJob =
                new JButton(
                        "Apply Job");

        btnApplyJob.setBounds(
                300,
                120,
                180,
                60);

        JButton btnApplications =
                new JButton(
                        "Applications");

        btnApplications.setBounds(
                520,
                120,
                180,
                60);

        JButton btnAdmin =
                new JButton(
                        "Admin Dashboard");

        btnAdmin.setBounds(
                190,
                240,
                180,
                60);

        JButton btnLogout =
                new JButton(
                        "Logout");

        btnLogout.setBounds(
                430,
                240,
                180,
                60);

        add(title);

        add(btnViewJobs);
        add(btnApplyJob);
        add(btnApplications);
        add(btnAdmin);
        add(btnLogout);

        // View Jobs
        btnViewJobs.addActionListener(
                e -> new ViewJobsFrame());

        // Apply Job
        btnApplyJob.addActionListener(
                e -> new ApplyJobFrame());

        // Admin Dashboard
        btnAdmin.addActionListener(
                e -> new AdminDashboardFrame());

        // Applications Button
        btnApplications.addActionListener(
                e -> JOptionPane.showMessageDialog(
                        null,
                        "Applications Module Coming Soon"));

        // Logout
        btnLogout.addActionListener(
                e -> {

                    dispose();

                    new LoginFrame();
                });

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }
}