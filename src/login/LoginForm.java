package login;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;
import dashboard.MainDashboard;

public class LoginForm extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin, btnExit;

    public LoginForm() {

        setTitle("Skating Attendance System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // FULL SCREEN
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(new GridBagLayout());

        // -------- Main Panel --------
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // -------- Title --------
        JLabel lblTitle = new JLabel("Skating Attendance System", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(new Color(70, 130, 180));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);

        // -------- Username --------
        gbc.gridwidth = 1;
        gbc.gridy++;

        JLabel lblUser = new JLabel("Username:");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(lblUser, gbc);

        gbc.gridx = 1;
        txtUsername = new JTextField(15);
        panel.add(txtUsername, gbc);

        // -------- Password --------
        gbc.gridx = 0;
        gbc.gridy++;

        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(lblPass, gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        panel.add(txtPassword, gbc);

        // -------- Buttons --------
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        btnLogin = new JButton("Login");
        btnExit = new JButton("Exit");

        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnExit.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnLogin.setBackground(new Color(144, 238, 144)); // light green
        btnExit.setBackground(new Color(255, 182, 193));  // light pink

        btnLogin.setFocusPainted(false);
        btnExit.setFocusPainted(false);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(btnLogin);
        btnPanel.add(btnExit);

        panel.add(btnPanel, gbc);

        add(panel);

        // -------- Button Actions --------
        btnLogin.addActionListener(e -> login());
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // -------- LOGIN LOGIC --------
    void login() {

        String username = txtUsername.getText();
        String password = String.valueOf(txtPassword.getPassword());

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM coach WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Welcome Coach, \nLogin Successful!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                new MainDashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error");
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}

