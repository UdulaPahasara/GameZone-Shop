package com.gamezone.view;

import javax.swing.*;
import java.awt.*;
import com.gamezone.util.StyleUtils;

public class DashboardView extends JFrame {
    JButton btnProduct, btnUser, btnSales, btnLogout;
    String role;
    JLabel lblWelcome;

    public DashboardView(String role) {
        this.role = role;
        setTitle("Game Zone 69 - Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        StyleUtils.styleFrame(this);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        lblWelcome = new JLabel("Welcome, " + role, SwingConstants.CENTER);
        StyleUtils.styleTitle(lblWelcome);

        btnProduct = StyleUtils.createStyledButton("Product Management");
        btnUser = StyleUtils.createStyledButton("User Management");
        btnSales = StyleUtils.createStyledButton("Sales Module");
        btnLogout = StyleUtils.createStyledButton("Logout");
        btnLogout.setBackground(StyleUtils.ERROR_COLOR); // Red logout button

        // Header
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0.2;
        add(lblWelcome, gbc);

        // Buttons
        gbc.gridwidth = 1;
        gbc.weighty = 1.0;
        gbc.gridy = 1;

        gbc.gridx = 0;
        add(btnSales, gbc);

        gbc.gridx = 1;
        add(btnProduct, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        if (role.equals("Manager")) {
            add(btnUser, gbc);
        } else {
            // Placeholder if not manager to keep grid consistent, or just move logout here
            add(new JLabel(""), gbc);
        }

        gbc.gridx = 1;
        add(btnLogout, gbc);

        // Actions
        btnProduct.addActionListener(e -> new ProductView());
        btnUser.addActionListener(e -> new UserView());
        btnSales.addActionListener(e -> new SalesView());
        btnLogout.addActionListener(e -> {
            new LoginView();
            this.dispose();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
