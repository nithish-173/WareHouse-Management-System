package app;

import model.Product;
import model.Supplier;
import model.Inventory;
import util.InputUtil;
import java.util.ArrayList;
import java.util.List;

/**
 * Test version without database - for UI demonstration
 */
public class TestMainApp {
    private static final List<Product> products = new ArrayList<>();
    private static final List<Supplier> suppliers = new ArrayList<>();
    private static final List<Inventory> inventories = new ArrayList<>();

    public static void main(String[] args) {
        initializeSampleData();
        showMainMenu();
    }

    /**
     * Initialize sample data for testing
     */
    private static void initializeSampleData() {
        // Add sample suppliers
        suppliers.add(new Supplier(1, "Tech Supplies Inc.", "contact@techsupplies.com", "+1-800-123-4567", "123 Tech Street", "San Francisco", "USA"));
        suppliers.add(new Supplier(2, "Global Logistics Ltd.", "info@globallogistics.com", "+44-20-7946-0958", "456 Logistics Ave", "London", "UK"));

        // Add sample products
        products.add(new Product(1, "Laptop Computer", "High-performance laptop with 16GB RAM", 899.99, 1, "Electronics"));
        products.add(new Product(2, "Wireless Mouse", "Ergonomic wireless mouse with long battery life", 29.99, 1, "Accessories"));
        products.add(new Product(3, "USB-C Cable", "6ft USB-C charging cable", 12.99, 2, "Cables"));

        // Add sample inventory
        inventories.add(new Inventory(1, 1, 45, 10, 100, null, "Shelf A1"));
        inventories.add(new Inventory(2, 2, 150, 50, 300, null, "Shelf B2"));
        inventories.add(new Inventory(3, 3, 200, 100, 500, null, "Drawer C1"));

        System.out.println("✓ Sample data loaded (No database required)");
    }

    /**
     * Display main menu
     */
    private static void showMainMenu() {
        while (true) {
            InputUtil.clearConsole();
            InputUtil.displaySeparator();
            InputUtil.displayMessage("     WAREHOUSE MANAGEMENT SYSTEM (TEST MODE)");
            InputUtil.displayMessage("     [No Database Connected]");
            InputUtil.displaySeparator();
            InputUtil.displayMessage("1. Product Management");
            InputUtil.displayMessage("2. Supplier Management");
            InputUtil.displayMessage("3. Inventory Management");
            InputUtil.displayMessage("4. View Sample Data");
            InputUtil.displayMessage("5. Exit");
            InputUtil.displaySeparator();

            int choice = InputUtil.getMenuChoice("Select an option: ", 1, 5);

            switch (choice) {
                case 1 -> productMenu();
                case 2 -> supplierMenu();
                case 3 -> inventoryMenu();
                case 4 -> viewAllData();
                case 5 -> {
                    InputUtil.displayMessage("Thank you for using Warehouse Management System!");
                    InputUtil.closeScanner();
                    return;
                }
                default -> InputUtil.displayMessage("Invalid choice!");
            }
        }
    }

    /**
     * Product management menu
     */
    private static void productMenu() {
        while (true) {
            InputUtil.clearConsole();
            InputUtil.displaySeparator();
            InputUtil.displayMessage("     PRODUCT MANAGEMENT");
            InputUtil.displaySeparator();
            InputUtil.displayMessage("1. Add New Product");
            InputUtil.displayMessage("2. View All Products");
            InputUtil.displayMessage("3. Back to Main Menu");
            InputUtil.displaySeparator();

            int choice = InputUtil.getMenuChoice("Select an option: ", 1, 3);

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> viewAllProducts();
                case 3 -> { return; }
                default -> InputUtil.displayMessage("Invalid choice!");
            }
        }
    }

    /**
     * Add new product
     */
    private static void addProduct() {
        InputUtil.clearConsole();
        InputUtil.displaySeparator();
        InputUtil.displayMessage("     ADD NEW PRODUCT");
        InputUtil.displaySeparator();

        String productName = InputUtil.getString("Product Name: ");
        String description = InputUtil.getString("Description: ");
        double price = InputUtil.getDouble("Price: ");
        int supplierId = InputUtil.getInteger("Supplier ID: ");
        String category = InputUtil.getString("Category: ");

        Product product = new Product(products.size() + 1, productName, description, price, supplierId, category);
        products.add(product);
        InputUtil.displayMessage("✓ Product added successfully!");
        InputUtil.getString("Press Enter to continue...");
    }

    /**
     * View all products
     */
    private static void viewAllProducts() {
        InputUtil.clearConsole();
        InputUtil.displaySeparator();
        InputUtil.displayMessage("     ALL PRODUCTS");
        InputUtil.displaySeparator();

        if (products.isEmpty()) {
            InputUtil.displayMessage("No products found!");
        } else {
            for (Product product : products) {
                System.out.println(product);
            }
        }
        InputUtil.getString("Press Enter to continue...");
    }

    /**
     * Supplier management menu
     */
    private static void supplierMenu() {
        while (true) {
            InputUtil.clearConsole();
            InputUtil.displaySeparator();
            InputUtil.displayMessage("     SUPPLIER MANAGEMENT");
            InputUtil.displaySeparator();
            InputUtil.displayMessage("1. Add New Supplier");
            InputUtil.displayMessage("2. View All Suppliers");
            InputUtil.displayMessage("3. Back to Main Menu");
            InputUtil.displaySeparator();

            int choice = InputUtil.getMenuChoice("Select an option: ", 1, 3);

            switch (choice) {
                case 1 -> addSupplier();
                case 2 -> viewAllSuppliers();
                case 3 -> { return; }
                default -> InputUtil.displayMessage("Invalid choice!");
            }
        }
    }

    /**
     * Add new supplier
     */
    private static void addSupplier() {
        InputUtil.clearConsole();
        InputUtil.displaySeparator();
        InputUtil.displayMessage("     ADD NEW SUPPLIER");
        InputUtil.displaySeparator();

        String supplierName = InputUtil.getString("Supplier Name: ");
        String contactEmail = InputUtil.getString("Contact Email: ");
        String phoneNumber = InputUtil.getString("Phone Number: ");
        String address = InputUtil.getString("Address: ");
        String city = InputUtil.getString("City: ");
        String country = InputUtil.getString("Country: ");

        Supplier supplier = new Supplier(suppliers.size() + 1, supplierName, contactEmail, phoneNumber, address, city, country);
        suppliers.add(supplier);
        InputUtil.displayMessage("✓ Supplier added successfully!");
        InputUtil.getString("Press Enter to continue...");
    }

    /**
     * View all suppliers
     */
    private static void viewAllSuppliers() {
        InputUtil.clearConsole();
        InputUtil.displaySeparator();
        InputUtil.displayMessage("     ALL SUPPLIERS");
        InputUtil.displaySeparator();

        if (suppliers.isEmpty()) {
            InputUtil.displayMessage("No suppliers found!");
        } else {
            for (Supplier supplier : suppliers) {
                System.out.println(supplier);
            }
        }
        InputUtil.getString("Press Enter to continue...");
    }

    /**
     * Inventory management menu
     */
    private static void inventoryMenu() {
        while (true) {
            InputUtil.clearConsole();
            InputUtil.displaySeparator();
            InputUtil.displayMessage("     INVENTORY MANAGEMENT");
            InputUtil.displaySeparator();
            InputUtil.displayMessage("1. View All Inventory");
            InputUtil.displayMessage("2. Check Stock Status");
            InputUtil.displayMessage("3. Back to Main Menu");
            InputUtil.displaySeparator();

            int choice = InputUtil.getMenuChoice("Select an option: ", 1, 3);

            switch (choice) {
                case 1 -> viewAllInventory();
                case 2 -> checkStockStatus();
                case 3 -> { return; }
                default -> InputUtil.displayMessage("Invalid choice!");
            }
        }
    }

    /**
     * View all inventory
     */
    private static void viewAllInventory() {
        InputUtil.clearConsole();
        InputUtil.displaySeparator();
        InputUtil.displayMessage("     ALL INVENTORY");
        InputUtil.displaySeparator();

        if (inventories.isEmpty()) {
            InputUtil.displayMessage("No inventory records found!");
        } else {
            for (Inventory inv : inventories) {
                System.out.println(inv);
            }
        }
        InputUtil.getString("Press Enter to continue...");
    }

    /**
     * Check stock status
     */
    private static void checkStockStatus() {
        InputUtil.clearConsole();
        InputUtil.displaySeparator();
        InputUtil.displayMessage("     STOCK STATUS REPORT");
        InputUtil.displaySeparator();

        for (Inventory inv : inventories) {
            Product product = getProductById(inv.getProductId());
            String status = inv.getQuantity() < inv.getReorderLevel() ? "⚠ LOW STOCK" : "✓ OK";
            System.out.println("[" + status + "] " + (product != null ? product.getProductName() : "Unknown") +
                             " - Qty: " + inv.getQuantity() + "/" + inv.getMaximumStock());
        }
        InputUtil.getString("Press Enter to continue...");
    }

    /**
     * View all data
     */
    private static void viewAllData() {
        InputUtil.clearConsole();
        InputUtil.displaySeparator();
        InputUtil.displayMessage("     SAMPLE DATA SUMMARY");
        InputUtil.displaySeparator();
        InputUtil.displayMessage("Products: " + products.size());
        InputUtil.displayMessage("Suppliers: " + suppliers.size());
        InputUtil.displayMessage("Inventory: " + inventories.size());
        InputUtil.displaySeparator();
        InputUtil.getString("Press Enter to continue...");
    }

    /**
     * Get product by ID
     */
    private static Product getProductById(int productId) {
        for (Product p : products) {
            if (p.getProductId() == productId) {
                return p;
            }
        }
        return null;
    }
}
