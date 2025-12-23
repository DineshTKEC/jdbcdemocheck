package com.klef.jdbcdemoapp;
import java.sql.*;

public class JdbcDemoApp {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/students_db"; 
        String username = "root"; 
        String password = "root"; 

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection using try-with-resources
            try (Connection con = DriverManager.getConnection(url, username, password)) {
                System.out.println("Connection established successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found. Please add JDBC driver to classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
