package com.gamezone.controller;

import com.gamezone.model.User;
import com.gamezone.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserController {

    public void addUser(User user) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO users(username, password, role) VALUES (?,?,?)";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, user.getUsername());
        pst.setString(2, user.getPassword());
        pst.setString(3, user.getRole());
        pst.executeUpdate();
    }

    public List<User> getAllUsers() throws Exception {
        List<User> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM users");
        while (rs.next()) {
            list.add(new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("role")));
        }
        return list;
    }
}
