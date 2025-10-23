package com.codegnan.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbConnection {
    public static final String url = "jdbc:mysql://localhost:3306/jfs30_32";
    public static final String username = "root";
    public static final String password = "root";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);

    }
}