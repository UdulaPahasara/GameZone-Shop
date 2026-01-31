package com.gamezone.controller;

import com.gamezone.model.Product;
import com.gamezone.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductController {

    public void addProduct(Product product) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO products(name, category, price, stock) VALUES(?,?,?,?)";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, product.getName());
        pst.setString(2, product.getCategory());
        pst.setDouble(3, product.getPrice());
        pst.setInt(4, product.getStock());
        pst.executeUpdate();
    }

    public List<Product> getAllProducts() throws Exception {
        return getProducts("SELECT * FROM products");
    }

    public List<Product> searchProducts(String name) throws Exception {
        return getProducts("SELECT * FROM products WHERE name LIKE '%" + name + "%'");
    }

    private List<Product> getProducts(String sql) throws Exception {
        List<Product> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            list.add(new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("stock")));
        }
        return list;
    }

    public void updateProduct(Product product) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "UPDATE products SET name=?, category=?, price=?, stock=? WHERE id=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, product.getName());
        pst.setString(2, product.getCategory());
        pst.setDouble(3, product.getPrice());
        pst.setInt(4, product.getStock());
        pst.setInt(5, product.getId());
        pst.executeUpdate();
    }

    public void deleteProduct(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM products WHERE id=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, id);
        pst.executeUpdate();
    }
}
