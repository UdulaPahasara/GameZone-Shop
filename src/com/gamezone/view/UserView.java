package com.gamezone.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import com.gamezone.util.StyleUtils;
import com.gamezone.controller.UserController;
import com.gamezone.model.User;

public class UserView extends JFrame {
    JTextField txtUsername, txtPassword, txtRole;
    JButton btnAdd;
    JTable tableUsers;
    DefaultTableModel tableModel;
    UserController controller;

    public UserView() {
        setTitle("User Management");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        StyleUtils.styleFrame(this);
        setLayout(new BorderLayout(10, 10));

        // --- Top Panel: Add User ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        topPanel.setBackground(StyleUtils.BG_COLOR_PANEL);
        topPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(60, 60, 60)));

        txtUsername = new JTextField(10);
        txtPassword = new JTextField(10);
        txtRole = new JTextField(10);
        StyleUtils.styleTextField(txtUsername);
        StyleUtils.styleTextField(txtPassword);
        StyleUtils.styleTextField(txtRole);

        btnAdd = StyleUtils.createStyledButton("Add User");

        JLabel lblUser = new JLabel("Username:");
        StyleUtils.styleLabel(lblUser);
        topPanel.add(lblUser);
        topPanel.add(txtUsername);

        JLabel lblPass = new JLabel("Password:");
        StyleUtils.styleLabel(lblPass);
        topPanel.add(lblPass);
        topPanel.add(txtPassword);

        JLabel lblRole = new JLabel("Role:");
        StyleUtils.styleLabel(lblRole);
        topPanel.add(lblRole);
        topPanel.add(txtRole);

        topPanel.add(btnAdd);

        add(topPanel, BorderLayout.NORTH);

        // --- Center Panel: User List ---
        String[] columns = { "ID", "Username", "Role" };
        tableModel = new DefaultTableModel(columns, 0);
        tableUsers = new JTable(tableModel);
        StyleUtils.styleTable(tableUsers);

        JScrollPane scrollPane = new JScrollPane(tableUsers);
        scrollPane.getViewport().setBackground(StyleUtils.BG_COLOR_PANEL);

        // Add padding around table
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(StyleUtils.BG_COLOR_MAIN);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.add(scrollPane);

        add(centerPanel, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> addUser());

        controller = new UserController();
        loadUsers();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addUser() {
        try {
            User user = new User(0, txtUsername.getText(), txtPassword.getText(), txtRole.getText());
            controller.addUser(user);
            JOptionPane.showMessageDialog(this, "User added!");
            loadUsers();
            txtUsername.setText("");
            txtPassword.setText("");
            txtRole.setText("");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void loadUsers() {
        try {
            List<User> list = controller.getAllUsers();
            tableModel.setRowCount(0);
            for (User u : list) {
                tableModel.addRow(new Object[] {
                        u.getId(),
                        u.getUsername(),
                        u.getRole()
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
