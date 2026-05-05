package com.media;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    public static final String URL = "jdbc:mysql://localhost:3306/media_tracker";
    public static final String USER = "root";
    public static final String PASSWORD = "Mia4114!";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
