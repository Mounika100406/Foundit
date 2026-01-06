package service;

import java.util.List;

import dao.LostItemDAO;
import dao.FoundItemDAO;
import model.LostItem;
import model.FoundItem;

public class ItemService {

    private LostItemDAO lostItemDAO;
    private FoundItemDAO foundItemDAO;

    public ItemService() {
        lostItemDAO = new LostItemDAO();
        foundItemDAO = new FoundItemDAO();
    }

    // Lost Item Services
    public boolean postLostItem(LostItem item) {
        return lostItemDAO.postLostItem(item);
    }

    public List<LostItem> getAllLostItems() {
        return lostItemDAO.getAllLostItems();
    }

    // Found Item Services
    public boolean postFoundItem(FoundItem item) {
        return foundItemDAO.postFoundItem(item);
    }

    public List<FoundItem> getAllFoundItems() {
        return foundItemDAO.getAllFoundItems();
    }
}