import java.util.*;

public class TransactionChecker {
    public List<Integer> findTwoSum(int[] transactions, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < transactions.length; i++) {
            int complement = target - transactions[i];
            if (seen.containsKey(complement)) {
                return List.of(seen.get(complement), i);
            }
            seen.put(transactions[i], i);
        }
        return Collections.emptyList();
    }
}