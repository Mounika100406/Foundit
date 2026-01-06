package model;

import java.sql.Date;

public class LostItem {
    private int itemId;
    private String itemName;
    private String category;
    private String location;
    private String description;
    private String imagePath;
    private Date lostDate;
    private int userId;

    public LostItem() {}

    public LostItem(String itemName, String category, String location, String description, String imagePath, Date lostDate, int userId) {
        this.itemName = itemName;
        this.category = category;
        this.location = location;
        this.description = description;
        this.imagePath = imagePath;
        this.lostDate = lostDate;
        this.userId = userId;
    }

    // Getters and Setters
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    public Date getLostDate() { return lostDate; }
    public void setLostDate(Date lostDate) { this.lostDate = lostDate; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
}