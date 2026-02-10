package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnection {

    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/bank_db"; // your DB
        String user = "root";
        String pass = "a2y0u0s5h";

        // Loading Driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Driver loaded successfully");

        Connection con = DriverManager.getConnection(url, user, pass);
        System.out.println("Connection successful");

        return con;
    }
}

