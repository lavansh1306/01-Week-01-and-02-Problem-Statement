import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InventoryManager {
    private final ConcurrentHashMap<String, AtomicInteger> stock = new ConcurrentHashMap<>();
    private final ConcurrentLinkedQueue<Long> waitingList = new ConcurrentLinkedQueue<>();

    public String purchaseItem(String productId, long userId) {
        AtomicInteger count = stock.get(productId);
        if (count == null) return "Product not found";

        while (true) {
            int current = count.get();
            if (current <= 0) {
                waitingList.add(userId);
                return "Added to waiting list, position #" + waitingList.size();
            }
            if (count.compareAndSet(current, current - 1)) {
                return "Success, " + (current - 1) + " remaining";
            }
        }
    }
}