import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class UsernameService {
    private final Set<String> takenUsernames = ConcurrentHashMap.newKeySet();
    private final ConcurrentHashMap<String, Integer> attempts = new ConcurrentHashMap<>();

    public boolean checkAvailability(String username) {
        attempts.merge(username, 1, Integer::sum);
        return !takenUsernames.contains(username);
    }

    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();
        int i = 1;
        while (suggestions.size() < 3) {
            String candidate = username + i++;
            if (!takenUsernames.contains(candidate)) suggestions.add(candidate);
        }
        return suggestions;
    }

    public String getMostAttempted() {
        return attempts.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey).orElse("None");
    }
}