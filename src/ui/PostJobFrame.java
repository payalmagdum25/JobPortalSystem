package ui;

import dao.JobDAO;
import model.Job;

import javax.swing.*;

public class PostJobFrame extends JFrame {

    JTextField txtCompanyId;
    JTextField txtTitle;
    JTextField txtLocation;
    JTextField txtSalary;

    JTextArea txtDescription;

    JButton btnPost;

    public PostJobFrame() {

        setTitle("Post Job");

        setSize(600, 600);

        setLayout(null);

        JLabel title =
                new JLabel(
                        "POST NEW JOB");

        title.setBounds(
                240,
                20,
                200,
                30);

        JLabel lblCompanyId =
                new JLabel(
                        "Company ID");

        lblCompanyId.setBounds(
                50,
                80,
                100,
                30);

        txtCompanyId =
                new JTextField();

        txtCompanyId.setBounds(
                180,
                80,
                250,
                30);

        JLabel lblTitle =
                new JLabel(
                        "Job Title");

        lblTitle.setBounds(
                50,
                130,
                100,
                30);

        txtTitle =
                new JTextField();

        txtTitle.setBounds(
                180,
                130,
                250,
                30);

        JLabel lblLocation =
                new JLabel(
                        "Location");

        lblLocation.setBounds(
                50,
                180,
                100,
                30);

        txtLocation =
                new JTextField();

        txtLocation.setBounds(
                180,
                180,
                250,
                30);

        JLabel lblSalary =
                new JLabel(
                        "Salary");

        lblSalary.setBounds(
                50,
                230,
                100,
                30);

        txtSalary =
                new JTextField();

        txtSalary.setBounds(
                180,
                230,
                250,
                30);

        JLabel lblDescription =
                new JLabel(
                        "Description");

        lblDescription.setBounds(
                50,
                280,
                100,
                30);

        txtDescription =
                new JTextArea();

        JScrollPane scroll =
                new JScrollPane(
                        txtDescription);

        scroll.setBounds(
                180,
                280,
                250,
                120);

        btnPost =
                new JButton(
                        "Post Job");

        btnPost.setBounds(
                220,
                450,
                140,
                40);

        add(title);
        add(lblCompanyId);
        add(txtCompanyId);
        add(lblTitle);
        add(txtTitle);
        add(lblLocation);
        add(txtLocation);
        add(lblSalary);
        add(txtSalary);
        add(lblDescription);
        add(scroll);
        add(btnPost);

        btnPost.addActionListener(
                e -> {

                    try {

                        int companyId =
                                Integer.parseInt(
                                        txtCompanyId.getText());

                        String title1 =
                                txtTitle.getText();

                        String location =
                                txtLocation.getText();

                        double salary =
                                Double.parseDouble(
                                        txtSalary.getText());

                        String description =
                                txtDescription.getText();

                        Job job =
                                new Job(
                                        companyId,
                                        title1,
                                        location,
                                        salary,
                                        description);

                        JobDAO dao =
                                new JobDAO();

                        if (dao.postJob(job)) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Job Posted Successfully");

                        } else {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Failed To Post Job");
                        }

                    } catch (Exception ex) {

                        JOptionPane.showMessageDialog(
                                null,
                                ex.getMessage());
                    }
                });

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setVisible(true);
    }
}