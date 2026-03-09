import java.util.*;

public class FlashSaleInventory {

    // productId -> stock
    HashMap<String, Integer> stockMap = new HashMap<>();

    // productId -> waiting list
    HashMap<String, Queue<Integer>> waitingList = new HashMap<>();

    // Add product with stock
    void addProduct(String productId, int stock) {
        stockMap.put(productId, stock);
        waitingList.put(productId, new LinkedList<>());
    }

    // Check stock
    void checkStock(String productId) {
        int stock = stockMap.getOrDefault(productId, 0);
        System.out.println(stock + " units available");
    }

    // Purchase item
    void purchaseItem(String productId, int userId) {

        int stock = stockMap.get(productId);

        if (stock > 0) {
            stockMap.put(productId, stock - 1);
            System.out.println("Success! Remaining stock: " + (stock - 1));
        } else {
            Queue<Integer> queue = waitingList.get(productId);
            queue.add(userId);
            System.out.println("Added to waiting list, position #" + queue.size());
        }
    }

    public static void main(String[] args) {

        FlashSaleInventory system = new FlashSaleInventory();

        system.addProduct("IPHONE15_256GB", 2);

        system.checkStock("IPHONE15_256GB");

        system.purchaseItem("IPHONE15_256GB", 12345);
        system.purchaseItem("IPHONE15_256GB", 67890);

        // stock finished
        system.purchaseItem("IPHONE15_256GB", 99999);
    }
}