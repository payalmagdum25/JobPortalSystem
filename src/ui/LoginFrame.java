package ui;

import dao.UserDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {

    JTextField txtEmail;
    JPasswordField txtPassword;

    JButton btnLogin;
    JButton btnRegister;

    public LoginFrame() {

        setTitle("Job Portal Login");

        setSize(500, 400);

        setLayout(null);

        JLabel lblTitle =
                new JLabel("JOB PORTAL LOGIN");

        lblTitle.setBounds(
                170,
                20,
                200,
                30);

        JLabel lblEmail =
                new JLabel("Email");

        lblEmail.setBounds(
                50,
                100,
                100,
                30);

        txtEmail =
                new JTextField();

        txtEmail.setBounds(
                180,
                100,
                200,
                30);

        JLabel lblPassword =
                new JLabel("Password");

        lblPassword.setBounds(
                50,
                160,
                100,
                30);

        txtPassword =
                new JPasswordField();

        txtPassword.setBounds(
                180,
                160,
                200,
                30);

        btnLogin =
                new JButton("Login");

        btnLogin.setBounds(
                120,
                250,
                100,
                40);

        btnRegister =
                new JButton("Register");

        btnRegister.setBounds(
                250,
                250,
                100,
                40);

        add(lblTitle);
        add(lblEmail);
        add(txtEmail);
        add(lblPassword);
        add(txtPassword);
        add(btnLogin);
        add(btnRegister);

        btnLogin.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e) {

                        String email =
                                txtEmail.getText();

                        String password =
                                new String(
                                        txtPassword.getPassword());

                        UserDAO dao =
                                new UserDAO();

                        if(dao.loginUser(
                                email,
                                password))
                        {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Login Successful");

                            dispose();

                            new DashboardFrame();

                        }
                        else
                        {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid Credentials");
                        }
                    }
                });

        btnRegister.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e) {

                        new RegisterFrame();
                    }
                });

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    public static void main(String[] args) {

        new LoginFrame();
    }
}