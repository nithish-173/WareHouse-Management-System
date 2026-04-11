package dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import model.Product;

/**
 * In-memory Data Access Object for Product operations
 */
public class ProductDAO {
    private static final Logger logger = Logger.getLogger(ProductDAO.class.getName());
    private static final Map<Integer, Product> products = new HashMap<>();
    private static final AtomicInteger nextProductId = new AtomicInteger(1);

    static {
        addSampleProduct(new Product(0, "LAP-001", "Laptop Computer", "High-performance laptop with 16GB RAM", 899.99, 1, "Electronics"));
        addSampleProduct(new Product(0, "MOU-002", "Wireless Mouse", "Ergonomic wireless mouse with long battery life", 29.99, 1, "Accessories"));
        addSampleProduct(new Product(0, "USB-003", "USB-C Cable", "6ft USB-C charging cable", 12.99, 2, "Cables"));
        addSampleProduct(new Product(0, "MON-004", "Monitor Stand", "Adjustable monitor stand with storage", 49.99, 2, "Furniture"));
        addSampleProduct(new Product(0, "KEY-005", "Keyboard", "Mechanical gaming keyboard with RGB lighting", 79.99, 3, "Accessories"));
    }

    private static void addSampleProduct(Product product) {
        int id = nextProductId.getAndIncrement();
        product.setProductId(id);
        products.put(id, product);
    }

    public ProductDAO() {
    }

    public boolean addProduct(Product product) {
        int id = nextProductId.getAndIncrement();
        product.setProductId(id);
        products.put(id, product);
        return true;
    }

    public Product getProductById(int productId) {
        return products.get(productId);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public boolean updateProduct(Product product) {
        if (!products.containsKey(product.getProductId())) {
            return false;
        }
        products.put(product.getProductId(), product);
        return true;
    }

    public boolean deleteProduct(int productId) {
        return products.remove(productId) != null;
    }
}
