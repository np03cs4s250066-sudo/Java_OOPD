package package1;
import java.util.*;

public class InventoryService {
    private Map<String, Integer> stock = new HashMap<>();

    public void addProduct(String name, int quantity) {
        stock.put(name, quantity);
    }

    public boolean isProductAvailable(String productName, int quantity) {
        return stock.containsKey(productName) &&
               stock.get(productName) >= quantity;
    }
}
