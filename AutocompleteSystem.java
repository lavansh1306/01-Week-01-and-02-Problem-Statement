import java.util.*;
import java.util.stream.Collectors;

public class AutocompleteSystem {
    private final Map<String, Integer> queryStats = new HashMap<>();

    public List<String> search(String prefix) {
        return queryStats.entrySet().stream()
            .filter(e -> e.getKey().startsWith(prefix))
            .sorted((a, b) -> b.getValue() - a.getValue())
            .limit(10)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
}