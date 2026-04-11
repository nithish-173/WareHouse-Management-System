package service;

import dao.InventoryDAO;
import dao.ProductDAO;
import dao.SupplierDAO;
import java.util.List;
import model.Inventory;
import model.Product;
import model.Supplier;

/**
 * Business logic service for warehouse management operations
 */
public class WarehouseService {
    private final ProductDAO productDAO;
    private final SupplierDAO supplierDAO;
    private final InventoryDAO inventoryDAO;

    public WarehouseService() {
        this.productDAO = new ProductDAO();
        this.supplierDAO = new SupplierDAO();
        this.inventoryDAO = new InventoryDAO();
    }

    // PRODUCT OPERATIONS
    /**
     * Add a new product
     */
    public boolean addProduct(Product product) {
        return productDAO.addProduct(product);
    }

    /**
     * Get product by ID
     */
    public Product getProductById(int productId) {
        return productDAO.getProductById(productId);
    }

    /**
     * Get all products
     */
    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    /**
     * Update product information
     */
    public boolean updateProduct(Product product) {
        return productDAO.updateProduct(product);
    }

    /**
     * Delete product
     */
    public boolean deleteProduct(int productId) {
        return productDAO.deleteProduct(productId);
    }

    // SUPPLIER OPERATIONS
    /**
     * Add a new supplier
     */
    public boolean addSupplier(Supplier supplier) {
        return supplierDAO.addSupplier(supplier);
    }

    /**
     * Get supplier by ID
     */
    public Supplier getSupplierById(int supplierId) {
        return supplierDAO.getSupplierById(supplierId);
    }

    /**
     * Get all suppliers
     */
    public List<Supplier> getAllSuppliers() {
        return supplierDAO.getAllSuppliers();
    }

    /**
     * Update supplier information
     */
    public boolean updateSupplier(Supplier supplier) {
        return supplierDAO.updateSupplier(supplier);
    }

    /**
     * Delete supplier
     */
    public boolean deleteSupplier(int supplierId) {
        return supplierDAO.deleteSupplier(supplierId);
    }

    // INVENTORY OPERATIONS
    /**
     * Add new inventory record
     */
    public boolean addInventory(Inventory inventory) {
        return inventoryDAO.addInventory(inventory);
    }

    /**
     * Get inventory by ID
     */
    public Inventory getInventoryById(int inventoryId) {
        return inventoryDAO.getInventoryById(inventoryId);
    }

    /**
     * Get inventory by product ID
     */
    public Inventory getInventoryByProductId(int productId) {
        return inventoryDAO.getInventoryByProductId(productId);
    }

    /**
     * Get all inventory records
     */
    public List<Inventory> getAllInventory() {
        return inventoryDAO.getAllInventory();
    }

    /**
     * Update inventory
     */
    public boolean updateInventory(Inventory inventory) {
        return inventoryDAO.updateInventory(inventory);
    }

    /**
     * Delete inventory record
     */
    public boolean deleteInventory(int inventoryId) {
        return inventoryDAO.deleteInventory(inventoryId);
    }

    /**
     * Check low stock items - items below reorder level
     */
    public List<Inventory> checkLowStockItems() {
        return inventoryDAO.getLowStockItems();
    }

    /**
     * Update inventory quantity after sale
     */
    public boolean updateStock(int inventoryId, int quantitySold) {
        Inventory inventory = inventoryDAO.getInventoryById(inventoryId);
        if (inventory != null) {
            int newQuantity = inventory.getQuantity() - quantitySold;
            if (newQuantity >= 0) {
                inventory.setQuantity(newQuantity);
                return inventoryDAO.updateInventory(inventory);
            }
        }
        return false;
    }

    /**
     * Restock inventory
     */
    public boolean restockInventory(int inventoryId, int quantityToAdd) {
        Inventory inventory = inventoryDAO.getInventoryById(inventoryId);
        if (inventory != null) {
            int newQuantity = inventory.getQuantity() + quantityToAdd;
            if (newQuantity <= inventory.getMaximumStock()) {
                inventory.setQuantity(newQuantity);
                return inventoryDAO.updateInventory(inventory);
            }
        }
        return false;
    }

    /**
     * Generate inventory report
     */
    public void generateInventoryReport() {
        System.out.println("\n========== INVENTORY REPORT ==========");
        List<Inventory> inventories = getAllInventory();
        for (Inventory inv : inventories) {
            Product product = getProductById(inv.getProductId());
            System.out.println("Product: " + (product != null ? product.getProductName() : "Unknown"));
            System.out.println("Quantity: " + inv.getQuantity());
            System.out.println("Reorder Level: " + inv.getReorderLevel());
            System.out.println("Location: " + inv.getWarehouseLocation());
            System.out.println("-----------------------------------");
        }
    }
}
