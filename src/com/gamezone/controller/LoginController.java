package com.gamezone.controller;

import com.gamezone.model.User;
import com.gamezone.util.DBConnection;
import java.sql.*;

public class LoginController {

    public User login(String username, String password) throws Exception {
        Connection conn = DBConnection.getConnection();
        if (conn == null)
            throw new Exception("Database connection failed");

        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, username);
        pst.setString(2, password);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("role"));
        }
        return null;
    }
}
