package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.LostItem;
import util.DBConnection;

public class LostItemDAO {

    public boolean postLostItem(LostItem item) {
        boolean flag = false;
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO lost_items (item_name, category, location, description, image_path, lost_date, user_id) VALUES (?,?,?,?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, item.getItemName());
            pst.setString(2, item.getCategory());
            pst.setString(3, item.getLocation());
            pst.setString(4, item.getDescription());
            pst.setString(5, item.getImagePath());
            pst.setDate(6, item.getLostDate());
            pst.setInt(7, item.getUserId());
            int i = pst.executeUpdate();
            if (i > 0) flag = true;
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    public List<LostItem> getAllLostItems() {
        List<LostItem> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM lost_items";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                LostItem item = new LostItem();
                item.setItemId(rs.getInt("item_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setLocation(rs.getString("location"));
                item.setDescription(rs.getString("description"));
                item.setImagePath(rs.getString("image_path"));
                item.setLostDate(rs.getDate("lost_date"));
                item.setUserId(rs.getInt("user_id"));
                list.add(item);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}