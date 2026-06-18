package ui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterFrame extends JFrame {

    JTextField txtName;
    JTextField txtEmail;
    JPasswordField txtPassword;

    JButton btnRegister;

    public RegisterFrame() {

        setTitle("User Registration");

        setSize(500, 400);

        setLayout(null);

        JLabel lblTitle =
                new JLabel("USER REGISTRATION");

        lblTitle.setBounds(
                170,
                20,
                200,
                30);

        JLabel lblName =
                new JLabel("Name");

        lblName.setBounds(
                50,
                80,
                100,
                30);

        txtName =
                new JTextField();

        txtName.setBounds(
                180,
                80,
                200,
                30);

        JLabel lblEmail =
                new JLabel("Email");

        lblEmail.setBounds(
                50,
                130,
                100,
                30);

        txtEmail =
                new JTextField();

        txtEmail.setBounds(
                180,
                130,
                200,
                30);

        JLabel lblPassword =
                new JLabel("Password");

        lblPassword.setBounds(
                50,
                180,
                100,
                30);

        txtPassword =
                new JPasswordField();

        txtPassword.setBounds(
                180,
                180,
                200,
                30);

        btnRegister =
                new JButton("Register");

        btnRegister.setBounds(
                180,
                250,
                120,
                40);

        add(lblTitle);
        add(lblName);
        add(txtName);
        add(lblEmail);
        add(txtEmail);
        add(lblPassword);
        add(txtPassword);
        add(btnRegister);

        btnRegister.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e) {

                        String name =
                                txtName.getText();

                        String email =
                                txtEmail.getText();

                        String password =
                                new String(
                                        txtPassword.getPassword());

                        User user =
                                new User(
                                        name,
                                        email,
                                        password);

                        UserDAO dao =
                                new UserDAO();

                        if (dao.registerUser(user)) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Registration Successful");

                        } else {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Registration Failed");
                        }
                    }
                });

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    public static void main(String[] args) {

        new RegisterFrame();
    }
}