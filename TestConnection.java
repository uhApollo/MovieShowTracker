package com.media;

import javax.xml.crypto.Data;
import java.awt.image.DataBuffer;
import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args){
        try {
            Connection conn = DatabaseManager.getConnection();
            System.out.println("Connected to MySQL successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
