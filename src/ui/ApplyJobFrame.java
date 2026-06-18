package ui;

import dao.ApplicationDAO;
import model.Application;

import javax.swing.*;

public class ApplyJobFrame extends JFrame {

    JTextField txtUserId;
    JTextField txtJobId;
    JTextField txtResume;

    JButton btnApply;

    public ApplyJobFrame() {

        setTitle("Apply Job");

        setSize(500,400);

        setLayout(null);

        JLabel title =
                new JLabel(
                        "APPLY FOR JOB");

        title.setBounds(
                180,
                20,
                200,
                30);

        JLabel lblUserId =
                new JLabel(
                        "User ID");

        lblUserId.setBounds(
                50,
                80,
                100,
                30);

        txtUserId =
                new JTextField();

        txtUserId.setBounds(
                180,
                80,
                200,
                30);

        JLabel lblJobId =
                new JLabel(
                        "Job ID");

        lblJobId.setBounds(
                50,
                130,
                100,
                30);

        txtJobId =
                new JTextField();

        txtJobId.setBounds(
                180,
                130,
                200,
                30);

        JLabel lblResume =
                new JLabel(
                        "Resume");

        lblResume.setBounds(
                50,
                180,
                100,
                30);

        txtResume =
                new JTextField();

        txtResume.setBounds(
                180,
                180,
                200,
                30);

        btnApply =
                new JButton(
                        "Apply");

        btnApply.setBounds(
                180,
                260,
                120,
                40);

        add(title);
        add(lblUserId);
        add(txtUserId);
        add(lblJobId);
        add(txtJobId);
        add(lblResume);
        add(txtResume);
        add(btnApply);

        btnApply.addActionListener(
                e -> {

                    try {

                        int userId =
                                Integer.parseInt(
                                        txtUserId.getText());

                        int jobId =
                                Integer.parseInt(
                                        txtJobId.getText());

                        String resume =
                                txtResume.getText();

                        Application application =
                                new Application(
                                        userId,
                                        jobId,
                                        resume,
                                        "Pending");

                        ApplicationDAO dao =
                                new ApplicationDAO();

                        if(dao.applyJob(
                                application))
                        {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Application Submitted");

                            txtUserId.setText("");
                            txtJobId.setText("");
                            txtResume.setText("");
                        }
                        else
                        {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Application Failed");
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