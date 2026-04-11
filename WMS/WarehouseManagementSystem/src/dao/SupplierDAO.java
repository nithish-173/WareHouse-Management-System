package dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import model.Supplier;

/**
 * In-memory Data Access Object for Supplier operations
 */
public class SupplierDAO {
    private static final Logger logger = Logger.getLogger(SupplierDAO.class.getName());
    private static final Map<Integer, Supplier> suppliers = new HashMap<>();
    private static final AtomicInteger nextSupplierId = new AtomicInteger(1);

    static {
        addSampleSupplier(new Supplier(0, "Tech Supplies Inc.", "contact@techsupplies.com", "+1-800-123-4567", "123 Tech Street", "San Francisco", "USA"));
        addSampleSupplier(new Supplier(0, "Global Logistics Ltd.", "info@globallogistics.com", "+44-20-7946-0958", "456 Logistics Ave", "London", "UK"));
        addSampleSupplier(new Supplier(0, "Asia Trading Co.", "sales@asiatrading.com", "+86-10-1234-5678", "789 Trade Road", "Beijing", "China"));
    }

    private static void addSampleSupplier(Supplier supplier) {
        int id = nextSupplierId.getAndIncrement();
        supplier.setSupplierId(id);
        suppliers.put(id, supplier);
    }

    public SupplierDAO() {
    }

    public boolean addSupplier(Supplier supplier) {
        int id = nextSupplierId.getAndIncrement();
        supplier.setSupplierId(id);
        suppliers.put(id, supplier);
        return true;
    }

    public Supplier getSupplierById(int supplierId) {
        return suppliers.get(supplierId);
    }

    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(suppliers.values());
    }

    public boolean updateSupplier(Supplier supplier) {
        if (!suppliers.containsKey(supplier.getSupplierId())) {
            return false;
        }
        suppliers.put(supplier.getSupplierId(), supplier);
        return true;
    }

    public boolean deleteSupplier(int supplierId) {
        return suppliers.remove(supplierId) != null;
    }
}
