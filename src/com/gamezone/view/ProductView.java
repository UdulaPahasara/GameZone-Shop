package com.gamezone.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import com.gamezone.util.StyleUtils;
import com.gamezone.controller.ProductController;
import com.gamezone.model.Product;

public class ProductView extends JFrame {
    JTextField txtName, txtCategory, txtPrice, txtStock, txtSearch;
    JButton btnAdd, btnSearch, btnViewAll, btnUpdate, btnDelete;
    JTable tableProducts;
    DefaultTableModel tableModel;
    int selectedId = -1;
    ProductController controller;

    public ProductView() {
        setTitle("Product Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        StyleUtils.styleFrame(this);
        setLayout(new BorderLayout(10, 10));

        // --- Left Panel: Inputs ---
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(StyleUtils.BG_COLOR_PANEL);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel lblTitle = new JLabel("Product Details");
        StyleUtils.styleTitle(lblTitle);
        gbc.gridwidth = 2;
        inputPanel.add(lblTitle, gbc);
        gbc.gridwidth = 1;

        gbc.gridy++;
        inputPanel.add(createLabel("Name:"), gbc);
        txtName = new JTextField(15);
        StyleUtils.styleTextField(txtName);
        gbc.gridx = 1;
        inputPanel.add(txtName, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        inputPanel.add(createLabel("Category:"), gbc);
        txtCategory = new JTextField(15);
        StyleUtils.styleTextField(txtCategory);
        gbc.gridx = 1;
        inputPanel.add(txtCategory, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        inputPanel.add(createLabel("Price:"), gbc);
        txtPrice = new JTextField(15);
        StyleUtils.styleTextField(txtPrice);
        gbc.gridx = 1;
        inputPanel.add(txtPrice, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        inputPanel.add(createLabel("Stock:"), gbc);
        txtStock = new JTextField(15);
        StyleUtils.styleTextField(txtStock);
        gbc.gridx = 1;
        inputPanel.add(txtStock, gbc);

        // Buttons
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 5, 0));
        btnPanel.setBackground(StyleUtils.BG_COLOR_PANEL);

        btnAdd = StyleUtils.createStyledButton("Add");
        btnUpdate = StyleUtils.createStyledButton("Update");
        btnDelete = StyleUtils.createStyledButton("Delete");
        btnDelete.setBackground(StyleUtils.ERROR_COLOR);

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        inputPanel.add(btnPanel, gbc);

        add(inputPanel, BorderLayout.WEST);

        // --- Center Panel: Table ---
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(StyleUtils.BG_COLOR_MAIN);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 20));

        // Search Bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(StyleUtils.BG_COLOR_MAIN);
        txtSearch = new JTextField(20);
        StyleUtils.styleTextField(txtSearch);
        btnSearch = StyleUtils.createStyledButton("Search");
        btnViewAll = StyleUtils.createStyledButton("Refresh");

        searchPanel.add(createLabel("Search Name:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnViewAll);
        centerPanel.add(searchPanel, BorderLayout.NORTH);

        // Table
        String[] columns = { "ID", "Name", "Category", "Price", "Stock", "Status" };
        tableModel = new DefaultTableModel(columns, 0);
        tableProducts = new JTable(tableModel);
        StyleUtils.styleTable(tableProducts);

        JScrollPane scrollPane = new JScrollPane(tableProducts);
        scrollPane.getViewport().setBackground(StyleUtils.BG_COLOR_PANEL);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // --- Event Listeners ---
        btnAdd.addActionListener(e -> addProduct());
        btnSearch.addActionListener(e -> searchProduct());
        btnViewAll.addActionListener(e -> viewAllProducts());
        btnUpdate.addActionListener(e -> updateProduct());
        btnDelete.addActionListener(e -> deleteProduct());

        tableProducts.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int row = tableProducts.getSelectedRow();
                if (row != -1) {
                    selectedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                    txtName.setText(tableModel.getValueAt(row, 1).toString());
                    txtCategory.setText(tableModel.getValueAt(row, 2).toString());
                    txtPrice.setText(tableModel.getValueAt(row, 3).toString());
                    txtStock.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });

        controller = new ProductController();
        viewAllProducts();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        StyleUtils.styleLabel(lbl);
        return lbl;
    }

    private void addProduct() {
        try {
            Product p = new Product(0,
                    txtName.getText(),
                    txtCategory.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtStock.getText()));
            controller.addProduct(p);
            JOptionPane.showMessageDialog(this, "Product Added!");
            viewAllProducts();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void searchProduct() {
        try {
            List<Product> list = controller.searchProducts(txtSearch.getText());
            tableModel.setRowCount(0);
            for (Product p : list) {
                addRowToTable(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void viewAllProducts() {
        try {
            List<Product> list = controller.getAllProducts();
            tableModel.setRowCount(0);
            for (Product p : list) {
                addRowToTable(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addRowToTable(Product p) {
        int stock = p.getStock();
        String status = (stock < 5) ? "LOW STOCK" : "OK";
        tableModel.addRow(new Object[] {
                p.getId(),
                p.getName(),
                p.getCategory(),
                p.getPrice(),
                stock,
                status
        });
    }

    private void updateProduct() {
        if (selectedId == -1)
            return;
        try {
            Product p = new Product(selectedId,
                    txtName.getText(),
                    txtCategory.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtStock.getText()));
            controller.updateProduct(p);
            JOptionPane.showMessageDialog(this, "Product Updated!");
            viewAllProducts();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteProduct() {
        if (selectedId == -1)
            return;
        try {
            controller.deleteProduct(selectedId);
            JOptionPane.showMessageDialog(this, "Product Deleted!");
            viewAllProducts();
            clearFields();
            selectedId = -1;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtCategory.setText("");
        txtPrice.setText("");
        txtStock.setText("");
        selectedId = -1;
    }
}
