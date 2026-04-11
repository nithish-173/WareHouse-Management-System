package db;

import java.util.logging.Logger;

/**
 * Database connection stub class for warehouse management system
 * 
 * DEPRECATED: The application now uses in-memory data storage (HashMaps) in DAOs.
 * MySQL database connectivity is no longer required.
 * 
 * Java Runtime: C:\Users\Lenovo\OneDrive\Desktop\oracleJdk-25\bin\java.exe
 * Java Home: C:\Users\Lenovo\OneDrive\Desktop\oracleJdk-25
 * 
 * Data is stored in-memory via:
 * - ProductDAO (in-memory HashMap)
 * - SupplierDAO (in-memory HashMap)
 * - InventoryDAO (in-memory HashMap)
 * 
 * No external database required for local development and testing.
 */
public class DBConnection {
    private static final Logger logger = Logger.getLogger(DBConnection.class.getName());
    
    /**
     * Deprecated: In-memory data storage is used instead of database connections
     */
    private DBConnection() {
        logger.info("DBConnection is deprecated. Using in-memory data storage.");
    }
}
