package model;

/**
 * Product model class representing a warehouse product
 */
public class Product {
    private int productId;
    private String productSku;
    private String productName;
    private String description;
    private double price;
    private int supplierId;
    private String category;

    // Constructors
    public Product() {
    }

    public Product(String productSku, String productName, String description, double price, int supplierId, String category) {
        this.productSku = productSku;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.supplierId = supplierId;
        this.category = category;
    }

    public Product(int productId, String productSku, String productName, String description, double price, int supplierId, String category) {
        this.productId = productId;
        this.productSku = productSku;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.supplierId = supplierId;
        this.category = category;
    }

    // Getters and Setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductSku() {
        return productSku;
    }

    public void setProductSku(String productSku) {
        this.productSku = productSku;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productSku='" + productSku + '\'' +
                ", productName='" + productName + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", supplierId=" + supplierId +
                ", category='" + category + '\'' +
                '}';
    }
}
