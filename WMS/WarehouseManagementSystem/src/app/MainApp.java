package app;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import model.Inventory;
import model.Product;
import model.Supplier;
import service.WarehouseService;

/**
 * Main application class for Warehouse Management System
 */
public class MainApp {
    private static final Logger logger = Logger.getLogger(MainApp.class.getName());
    private static WarehouseService warehouseService;

    public static void main(String[] args) {
        try {
            warehouseService = new WarehouseService();
            startWebServer();
        } catch (IOException e) {
            logger.severe(() -> "Failed to start backend: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void startWebServer() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/api/products", new ProductsHandler());
        server.createContext("/api/suppliers", new SuppliersHandler());
        server.createContext("/api/inventory", new InventoryHandler());
        server.setExecutor(null);
        server.start();
        logger.info("Warehouse Management System API server started on port 8080");
    }

    private static void addCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization");
    }

    private static boolean handleOptions(HttpExchange exchange) throws IOException {
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            addCorsHeaders(exchange);
            exchange.sendResponseHeaders(204, -1);
            return true;
        }
        return false;
    }

    private static class ProductsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (handleOptions(exchange)) return;
            addCorsHeaders(exchange);
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            String[] segments = path.split("/");
            if (segments.length == 3 || path.equals("/api/products")) {
                switch (method) {
                    case "GET" -> sendJson(exchange, 200, warehouseService.getAllProducts());
                    case "POST" -> {
                        Product product = parseProduct(readRequestBody(exchange));
                        if (warehouseService.addProduct(product)) sendJson(exchange, 201, product);
                        else sendError(exchange, 400, "Failed to add product");
                    }
                    default -> sendError(exchange, 405, "Method not allowed");
                }
            } else if (segments.length == 4) {
                int id = parseId(exchange, segments[3]);
                if (id < 0) return;
                switch (method) {
                    case "GET" -> {
                        Product product = warehouseService.getProductById(id);
                        if (product != null) sendJson(exchange, 200, product);
                        else sendError(exchange, 404, "Product not found");
                    }
                    case "PUT" -> {
                        Product product = parseProduct(readRequestBody(exchange));
                        product.setProductId(id);
                        if (warehouseService.updateProduct(product)) sendMessage(exchange, 200, "Product updated");
                        else sendError(exchange, 400, "Failed to update product");
                    }
                    case "DELETE" -> {
                        if (warehouseService.deleteProduct(id)) sendMessage(exchange, 200, "Product deleted");
                        else sendError(exchange, 400, "Failed to delete product");
                    }
                    default -> sendError(exchange, 405, "Method not allowed");
                }
            } else {
                sendError(exchange, 404, "Not found");
            }
        }
    }

    private static class SuppliersHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (handleOptions(exchange)) return;
            addCorsHeaders(exchange);
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            String[] segments = path.split("/");
            if (segments.length == 3 || path.equals("/api/suppliers")) {
                switch (method) {
                    case "GET" -> sendJson(exchange, 200, warehouseService.getAllSuppliers());
                    case "POST" -> {
                        Supplier supplier = parseSupplier(readRequestBody(exchange));
                        if (warehouseService.addSupplier(supplier)) sendMessage(exchange, 201, "Supplier added");
                        else sendError(exchange, 400, "Failed to add supplier");
                    }
                    default -> sendError(exchange, 405, "Method not allowed");
                }
            } else if (segments.length == 4) {
                int id = parseId(exchange, segments[3]);
                if (id < 0) return;
                switch (method) {
                    case "GET" -> {
                        Supplier supplier = warehouseService.getSupplierById(id);
                        if (supplier != null) sendJson(exchange, 200, supplier);
                        else sendError(exchange, 404, "Supplier not found");
                    }
                    case "PUT" -> {
                        Supplier supplier = parseSupplier(readRequestBody(exchange));
                        supplier.setSupplierId(id);
                        if (warehouseService.updateSupplier(supplier)) sendMessage(exchange, 200, "Supplier updated");
                        else sendError(exchange, 400, "Failed to update supplier");
                    }
                    case "DELETE" -> {
                        if (warehouseService.deleteSupplier(id)) sendMessage(exchange, 200, "Supplier deleted");
                        else sendError(exchange, 400, "Failed to delete supplier");
                    }
                    default -> sendError(exchange, 405, "Method not allowed");
                }
            } else {
                sendError(exchange, 404, "Not found");
            }
        }
    }

    private static class InventoryHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (handleOptions(exchange)) return;
            addCorsHeaders(exchange);
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            String[] segments = path.split("/");
            if (segments.length == 3 || path.equals("/api/inventory")) {
                switch (method) {
                    case "GET" -> sendJson(exchange, 200, inventoryListToMap(warehouseService.getAllInventory()));
                    case "POST" -> {
                        Inventory inventory = parseInventory(readRequestBody(exchange));
                        if (warehouseService.addInventory(inventory)) sendJson(exchange, 201, inventoryToMap(inventory));
                        else sendError(exchange, 400, "Failed to add inventory");
                    }
                    default -> sendError(exchange, 405, "Method not allowed");
                }
            } else if (segments.length == 4) {
                int id = parseId(exchange, segments[3]);
                if (id < 0) return;
                switch (method) {
                    case "GET" -> {
                        Inventory inventory = warehouseService.getInventoryById(id);
                        if (inventory != null) sendJson(exchange, 200, inventoryToMap(inventory));
                        else sendError(exchange, 404, "Inventory not found");
                    }
                    case "PUT" -> {
                        Inventory inventory = parseInventory(readRequestBody(exchange));
                        inventory.setInventoryId(id);
                        if (warehouseService.updateInventory(inventory)) sendMessage(exchange, 200, "Inventory updated");
                        else sendError(exchange, 400, "Failed to update inventory");
                    }
                    case "DELETE" -> {
                        if (warehouseService.deleteInventory(id)) sendMessage(exchange, 200, "Inventory deleted");
                        else sendError(exchange, 400, "Failed to delete inventory");
                    }
                    default -> sendError(exchange, 405, "Method not allowed");
                }
            } else {
                sendError(exchange, 404, "Not found");
            }
        }
    }

    private static Product parseProduct(String json) {
        Map<String, String> m = parseJsonObject(json);
        Product p = new Product();
        if (m.containsKey("productSku")) p.setProductSku(m.get("productSku"));
        if (m.containsKey("productName")) p.setProductName(m.get("productName"));
        if (m.containsKey("description")) p.setDescription(m.get("description"));
        if (m.containsKey("price")) p.setPrice(Double.parseDouble(m.get("price")));
        if (m.containsKey("supplierId")) p.setSupplierId(Integer.parseInt(m.get("supplierId")));
        if (m.containsKey("category")) p.setCategory(m.get("category"));
        return p;
    }

    private static Supplier parseSupplier(String json) {
        Map<String, String> m = parseJsonObject(json);
        Supplier s = new Supplier();
        if (m.containsKey("supplierName")) s.setSupplierName(m.get("supplierName"));
        if (m.containsKey("contactEmail")) s.setContactEmail(m.get("contactEmail"));
        if (m.containsKey("phoneNumber")) s.setPhoneNumber(m.get("phoneNumber"));
        if (m.containsKey("address")) s.setAddress(m.get("address"));
        if (m.containsKey("city")) s.setCity(m.get("city"));
        if (m.containsKey("country")) s.setCountry(m.get("country"));
        return s;
    }

    private static Inventory parseInventory(String json) {
        Map<String, String> m = parseJsonObject(json);
        Inventory i = new Inventory();
        if (m.containsKey("productId")) i.setProductId(Integer.parseInt(m.get("productId")));
        if (m.containsKey("quantity")) i.setQuantity(Integer.parseInt(m.get("quantity")));
        if (m.containsKey("reorderLevel")) i.setReorderLevel(Integer.parseInt(m.get("reorderLevel")));
        if (m.containsKey("maximumStock")) i.setMaximumStock(Integer.parseInt(m.get("maximumStock")));
        if (m.containsKey("warehouseLocation")) i.setWarehouseLocation(m.get("warehouseLocation"));
        return i;
    }

    private static Map<String, String> parseJsonObject(String json) {
        Map<String, String> map = new LinkedHashMap<>();
        String trimmed = json.trim().replaceAll("^\\{", "").replaceAll("\\}$", "");
        for (String pair : trimmed.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)")) {
            String[] kv = pair.split(":\\s*", 2);
            if (kv.length == 2) {
                String key = kv[0].trim().replaceAll("\"", "");
                String value = kv[1].trim().replaceAll("^\"|\"$", "");
                map.put(key, value);
            }
        }
        return map;
    }

    private static String toJson(Object obj) {
        return switch (obj) {
            case List<?> list -> {
                StringBuilder sb = new StringBuilder("[");
                for (int i = 0; i < list.size(); i++) {
                    if (i > 0) sb.append(",");
                    sb.append(toJson(list.get(i)));
                }
                yield sb.append("]").toString();
            }
            case Map<?, ?> map -> {
                StringBuilder sb = new StringBuilder("{");
                boolean first = true;
                for (Map.Entry<?, ?> e : map.entrySet()) {
                    if (!first) sb.append(",");
                    sb.append("\"").append(e.getKey()).append("\":");
                    Object v = e.getValue();
                    if (v == null) sb.append("null");
                    else if (v instanceof Number || v instanceof Boolean) sb.append(v);
                    else sb.append("\"").append(v.toString().replace("\\", "\\\\").replace("\"", "\\\"")).append("\"");
                    first = false;
                }
                yield sb.append("}").toString();
            }
            case Product p -> toJson(productToMap(p));
            case Supplier s -> toJson(supplierToMap(s));
            case null, default -> "\"" + obj + "\"";
        };
    }

    private static Map<String, Object> productToMap(Product p) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("productId", p.getProductId());
        m.put("productSku", p.getProductSku());
        m.put("productName", p.getProductName());
        m.put("description", p.getDescription());
        m.put("price", p.getPrice());
        m.put("supplierId", p.getSupplierId());
        m.put("category", p.getCategory());
        return m;
    }

    private static Map<String, Object> supplierToMap(Supplier s) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("supplierId", s.getSupplierId());
        m.put("supplierName", s.getSupplierName());
        m.put("contactEmail", s.getContactEmail());
        m.put("phoneNumber", s.getPhoneNumber());
        m.put("address", s.getAddress());
        m.put("city", s.getCity());
        m.put("country", s.getCountry());
        return m;
    }

    private static String readRequestBody(HttpExchange exchange) throws IOException {
        InputStream requestBody = exchange.getRequestBody();
        return new String(requestBody.readAllBytes(), StandardCharsets.UTF_8);
    }

    private static void sendJson(HttpExchange exchange, int status, Object data) throws IOException {
        byte[] response = toJson(data).getBytes(StandardCharsets.UTF_8);
        addCorsHeaders(exchange);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(status, response.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response);
        }
    }

    private static void sendMessage(HttpExchange exchange, int status, String message) throws IOException {
        sendJson(exchange, status, Map.of("message", message));
    }

    private static void sendError(HttpExchange exchange, int status, String message) throws IOException {
        sendJson(exchange, status, Map.of("error", message));
    }

    private static int parseId(HttpExchange exchange, String idSegment) throws IOException {
        try {
            return Integer.parseInt(idSegment);
        } catch (NumberFormatException e) {
            sendError(exchange, 400, "Invalid ID");
            return -1;
        }
    }

    private static Map<String, Object> inventoryToMap(Inventory inventory) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("inventoryId", inventory.getInventoryId());
        map.put("productId", inventory.getProductId());
        map.put("quantity", inventory.getQuantity());
        map.put("reorderLevel", inventory.getReorderLevel());
        map.put("maximumStock", inventory.getMaximumStock());
        map.put("lastRestockDate", inventory.getLastRestockDate() != null ? inventory.getLastRestockDate().toString() : null);
        map.put("warehouseLocation", inventory.getWarehouseLocation());
        return map;
    }

    private static List<Map<String, Object>> inventoryListToMap(List<Inventory> inventories) {
        List<Map<String, Object>> list = new ArrayList<>();
        for (Inventory inv : inventories) {
            list.add(inventoryToMap(inv));
        }
        return list;
    }
}
