package com.gamezone.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import com.gamezone.util.StyleUtils;
import com.gamezone.controller.LoginController;
import com.gamezone.model.User;

public class LoginView extends JFrame {
    JLabel lblTitle, lblUsername, lblPassword, lblStatus;
    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin;
    LoginController controller;

    public LoginView() {
        setTitle("Game Zone 69 - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        StyleUtils.styleFrame(this);
        setLayout(new GridBagLayout()); // Better layout for centering

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblTitle = new JLabel("Game Zone 69 Login", SwingConstants.CENTER);
        StyleUtils.styleTitle(lblTitle);

        lblUsername = new JLabel("Username:");
        StyleUtils.styleLabel(lblUsername);

        lblPassword = new JLabel("Password:");
        StyleUtils.styleLabel(lblPassword);

        lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setForeground(StyleUtils.ERROR_COLOR);
        lblStatus.setFont(StyleUtils.FONT_NORMAL);

        txtUsername = new JTextField();
        StyleUtils.styleTextField(txtUsername);

        txtPassword = new JPasswordField();
        StyleUtils.styleTextField(txtPassword);

        btnLogin = StyleUtils.createStyledButton("Login");

        // UI Assembling
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(lblUsername, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        add(txtUsername, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        add(txtPassword, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        add(btnLogin, gbc);

        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(lblStatus, gbc);

        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());
            login(username, password);
        });

        // Add Enter key support
        getRootPane().setDefaultButton(btnLogin);

        controller = new LoginController();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void login(String username, String password) {
        try {
            User user = controller.login(username, password);
            if (user != null) {
                new DashboardView(user.getRole());
                this.dispose();
            } else {
                lblStatus.setText("Invalid username or password");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            lblStatus.setText("Error: " + ex.getMessage());
        }
    }
}
