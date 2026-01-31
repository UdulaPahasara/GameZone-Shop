package com.gamezone.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import com.gamezone.util.StyleUtils;
import com.gamezone.controller.SalesController;
import com.gamezone.model.Sale;

public class SalesView extends JFrame {
    JTextField txtProductId, txtQuantity;
    JButton btnSell;
    JTable tableSales;
    DefaultTableModel tableModel;
    SalesController controller;

    public SalesView() {
        setTitle("Sales Module");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        StyleUtils.styleFrame(this);
        setLayout(new BorderLayout(10, 10));

        // --- Top Panel: New Sale ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        topPanel.setBackground(StyleUtils.BG_COLOR_PANEL);

        txtProductId = new JTextField(5);
        txtQuantity = new JTextField(5);
        StyleUtils.styleTextField(txtProductId);
        StyleUtils.styleTextField(txtQuantity);

        btnSell = StyleUtils.createStyledButton("Record Sale");

        JLabel lblPid = new JLabel("Product ID:");
        StyleUtils.styleLabel(lblPid);
        topPanel.add(lblPid);
        topPanel.add(txtProductId);

        JLabel lblQty = new JLabel("Quantity:");
        StyleUtils.styleLabel(lblQty);
        topPanel.add(lblQty);
        topPanel.add(txtQuantity);

        topPanel.add(btnSell);

        add(topPanel, BorderLayout.NORTH);

        // --- Center Panel: Sales History ---
        String[] columns = { "Sale ID", "Product ID", "Quantity", "Total ($)", "Date" };
        tableModel = new DefaultTableModel(columns, 0);
        tableSales = new JTable(tableModel);
        StyleUtils.styleTable(tableSales);

        JScrollPane scrollPane = new JScrollPane(tableSales);
        scrollPane.getViewport().setBackground(StyleUtils.BG_COLOR_PANEL);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(StyleUtils.BG_COLOR_MAIN);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblHistory = new JLabel("Sales History");
        StyleUtils.styleTitle(lblHistory);
        lblHistory.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        centerPanel.add(lblHistory, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        btnSell.addActionListener(e -> sellProduct());

        controller = new SalesController();
        viewAllSales();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void sellProduct() {
        try {
            int pid = Integer.parseInt(txtProductId.getText());
            int qty = Integer.parseInt(txtQuantity.getText());

            controller.processSale(pid, qty);

            JOptionPane.showMessageDialog(this, "Sale recorded successfully.");
            viewAllSales();
            txtProductId.setText("");
            txtQuantity.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void viewAllSales() {
        try {
            List<Sale> list = controller.getAllSales();
            tableModel.setRowCount(0);
            for (Sale s : list) {
                tableModel.addRow(new Object[] {
                        s.getId(),
                        s.getProductId(),
                        s.getQuantity(),
                        String.format("%.2f", s.getTotal()),
                        s.getSaleDate()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
