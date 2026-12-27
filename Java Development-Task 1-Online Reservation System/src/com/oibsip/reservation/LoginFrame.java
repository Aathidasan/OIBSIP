
package com.oibsip.reservation;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Online Reservation System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Railway Reservation Login", JLabel.CENTER);
        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        panel.add(title);
        panel.add(usernameField);
        panel.add(passwordField);
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(e -> login());

    }


private void login() {

    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());

    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, username);
        ps.setString(2, password);

        try (java.sql.ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                new ReservationFrame().setVisible(true);
                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");
            }
        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this,
                "Database Error: " + e.getMessage());
    }
}

}
