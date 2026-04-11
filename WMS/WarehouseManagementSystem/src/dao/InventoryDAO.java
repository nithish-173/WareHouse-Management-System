package dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import model.Inventory;

/**
 * In-memory Data Access Object for Inventory operations
 */
public class InventoryDAO {
    private static final Logger logger = Logger.getLogger(InventoryDAO.class.getName());
    private static final Map<Integer, Inventory> inventories = new HashMap<>();
    private static final AtomicInteger nextInventoryId = new AtomicInteger(1);

    static {
        addSampleInventory(new Inventory(1, 45, 10, 100, "Shelf A1"));
        addSampleInventory(new Inventory(2, 150, 50, 300, "Shelf B2"));
        addSampleInventory(new Inventory(3, 200, 100, 500, "Drawer C1"));
        addSampleInventory(new Inventory(4, 30, 15, 80, "Shelf D3"));
        addSampleInventory(new Inventory(5, 60, 20, 150, "Shelf E2"));
    }

    private static void addSampleInventory(Inventory inventory) {
        int id = nextInventoryId.getAndIncrement();
        inventory.setInventoryId(id);
        inventory.setLastRestockDate(LocalDateTime.now());
        inventories.put(id, inventory);
    }

    public InventoryDAO() {
    }

    public boolean addInventory(Inventory inventory) {
        int id = nextInventoryId.getAndIncrement();
        inventory.setInventoryId(id);
        if (inventory.getLastRestockDate() == null) {
            inventory.setLastRestockDate(LocalDateTime.now());
        }
        inventories.put(id, inventory);
        return true;
    }

    public Inventory getInventoryById(int inventoryId) {
        return inventories.get(inventoryId);
    }

    public Inventory getInventoryByProductId(int productId) {
        return inventories.values().stream()
                .filter(inv -> inv.getProductId() == productId)
                .findFirst()
                .orElse(null);
    }

    public List<Inventory> getAllInventory() {
        return new ArrayList<>(inventories.values());
    }

    public boolean updateInventory(Inventory inventory) {
        if (!inventories.containsKey(inventory.getInventoryId())) {
            return false;
        }
        if (inventory.getLastRestockDate() == null) {
            inventory.setLastRestockDate(LocalDateTime.now());
        }
        inventories.put(inventory.getInventoryId(), inventory);
        return true;
    }

    public boolean deleteInventory(int inventoryId) {
        return inventories.remove(inventoryId) != null;
    }

    public List<Inventory> getLowStockItems() {
        List<Inventory> lowStock = new ArrayList<>();
        for (Inventory inv : inventories.values()) {
            if (inv.getQuantity() < inv.getReorderLevel()) {
                lowStock.add(inv);
            }
        }
        return lowStock;
    }
}
