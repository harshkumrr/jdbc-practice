package com.harsh;

import java.sql.*;

public class JdbcDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/practice_db";
        String username = "root";
        String password = "YOUR_PASSWORD";
        try {
            Connection conn = DriverManager.getConnection(url,username,password);
            System.out.println("Database connected");
            String sql = "INSERT INTO students (name,marks,subject,email) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,"Keshav");
            ps.setInt(2,96);
            ps.setString(3,"Node.js");
            ps.setString(4,"keshav@gmail.com");
            ps.executeUpdate();
            System.out.println("Student inserted");
            conn.close();
            System.out.println("databse closed");
        } catch (SQLException e) {
            System.out.println("Error: "+e.getMessage());
        }
    }
}
