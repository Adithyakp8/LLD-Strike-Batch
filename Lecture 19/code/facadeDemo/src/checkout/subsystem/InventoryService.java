package checkout.subsystem;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {
    private final Map<String, Integer> stock = new HashMap<>();

    public InventoryService() {
        stock.put("P101", 5);
    }

    public boolean isAvailable(String productId) {
        System.out.println("Checking stock for " + productId);
        return stock.getOrDefault(productId, 0) > 0;
    }

    public void reduceStock(String productId) {
        stock.put(productId, stock.get(productId) - 1);
        System.out.println("Stock updated for " + productId);
    }
}
