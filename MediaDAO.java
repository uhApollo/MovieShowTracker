package com.media;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MediaDAO {

    public static List<MediaItem> getAllMedia(){
        List<MediaItem> list = new ArrayList<>();

        try{
            Connection conn  = DatabaseManager.getConnection();
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM media_items");

            while (rs.next()){
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String type = rs.getString("type");

                list.add(new MediaItem(id, title, type));
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        return list;
    }

    public static void addMedia(String title, String type){
        String sql = "INSERT INTO media_items (title, type) VALUES (?,?)";

        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, type);

            ps.executeUpdate();

        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void deleteMedia(int id){
        String sql = "DELETE FROM media_items WHERE id = ?";

        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,id);
            ps.executeUpdate();

        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void updateMedia(int id, String title, String type) {
        String sql = "UPDATE media_items SET title = ?, type = ? WHERE id = ?";

        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, type);
            ps.setInt(3, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
