package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.FoundItem;
import util.DBConnection;

public class FoundItemDAO {

    public boolean postFoundItem(FoundItem item) {
        boolean flag = false;
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO found_items (item_name, category, location, description, image_path, found_date, user_id) VALUES (?,?,?,?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, item.getItemName());
            pst.setString(2, item.getCategory());
            pst.setString(3, item.getLocation());
            pst.setString(4, item.getDescription());
            pst.setString(5, item.getImagePath());
            pst.setDate(6, item.getFoundDate());
            pst.setInt(7, item.getUserId());
            int i = pst.executeUpdate();
            if (i > 0) flag = true;
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    public List<FoundItem> getAllFoundItems() {
        List<FoundItem> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM found_items";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                FoundItem item = new FoundItem();
                item.setItemId(rs.getInt("item_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setLocation(rs.getString("location"));
                item.setDescription(rs.getString("description"));
                item.setImagePath(rs.getString("image_path"));
                item.setFoundDate(rs.getDate("found_date"));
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