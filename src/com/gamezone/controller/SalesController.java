package com.gamezone.controller;

import com.gamezone.model.Sale;
import com.gamezone.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalesController {

    public void processSale(int productId, int quantity) throws Exception {
        Connection conn = DBConnection.getConnection();

        // 1. Check Stock & Price
        String sqlStock = "SELECT stock, price FROM products WHERE id=?";
        PreparedStatement pstStock = conn.prepareStatement(sqlStock);
        pstStock.setInt(1, productId);
        ResultSet rs = pstStock.executeQuery();

        if (rs.next()) {
            int stock = rs.getInt("stock");
            double price = rs.getDouble("price");

            if (quantity > stock) {
                throw new Exception("Not enough stock! Available: " + stock);
            }

            double total = price * quantity;

            // 2. Record Sale
            String sqlSale = "INSERT INTO sales(product_id, quantity, total) VALUES(?,?,?)";
            PreparedStatement pstSale = conn.prepareStatement(sqlSale);
            pstSale.setInt(1, productId);
            pstSale.setInt(2, quantity);
            pstSale.setDouble(3, total);
            pstSale.executeUpdate();

            // 3. Update Stock
            String sqlUpdateStock = "UPDATE products SET stock=? WHERE id=?";
            PreparedStatement pstUpdate = conn.prepareStatement(sqlUpdateStock);
            pstUpdate.setInt(1, stock - quantity);
            pstUpdate.setInt(2, productId);
            pstUpdate.executeUpdate();
        } else {
            throw new Exception("Product ID not found!");
        }
    }

    public List<Sale> getAllSales() throws Exception {
        List<Sale> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM sales ORDER BY sale_date DESC");
        while (rs.next()) {
            list.add(new Sale(
                    rs.getInt("id"),
                    rs.getInt("product_id"),
                    rs.getInt("quantity"),
                    rs.getDouble("total"),
                    rs.getTimestamp("sale_date")));
        }
        return list;
    }
}
