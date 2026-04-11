package model;

import java.time.LocalDateTime;

/**
 * Inventory model class representing warehouse inventory records
 */
public class Inventory {
    private int inventoryId;
    private int productId;
    private int quantity;
    private int reorderLevel;
    private int maximumStock;
    private LocalDateTime lastRestockDate;
    private String warehouseLocation;

    // Constructors
    public Inventory() {
    }

    public Inventory(int productId, int quantity, int reorderLevel, int maximumStock, String warehouseLocation) {
        this.productId = productId;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.maximumStock = maximumStock;
        this.warehouseLocation = warehouseLocation;
        this.lastRestockDate = LocalDateTime.now();
    }

    public Inventory(int inventoryId, int productId, int quantity, int reorderLevel, int maximumStock, 
                    LocalDateTime lastRestockDate, String warehouseLocation) {
        this.inventoryId = inventoryId;
        this.productId = productId;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.maximumStock = maximumStock;
        this.lastRestockDate = lastRestockDate;
        this.warehouseLocation = warehouseLocation;
    }

    // Getters and Setters
    public int getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(int inventoryId) {
        this.inventoryId = inventoryId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    public int getMaximumStock() {
        return maximumStock;
    }

    public void setMaximumStock(int maximumStock) {
        this.maximumStock = maximumStock;
    }

    public LocalDateTime getLastRestockDate() {
        return lastRestockDate;
    }

    public void setLastRestockDate(LocalDateTime lastRestockDate) {
        this.lastRestockDate = lastRestockDate;
    }

    public String getWarehouseLocation() {
        return warehouseLocation;
    }

    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "inventoryId=" + inventoryId +
                ", productId=" + productId +
                ", quantity=" + quantity +
                ", reorderLevel=" + reorderLevel +
                ", maximumStock=" + maximumStock +
                ", lastRestockDate=" + lastRestockDate +
                ", warehouseLocation='" + warehouseLocation + '\'' +
                '}';
    }
}
