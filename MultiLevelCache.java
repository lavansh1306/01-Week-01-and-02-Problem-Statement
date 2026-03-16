import java.util.LinkedHashMap;
import java.util.Map;

public class MultiLevelCache {
    private final int L1_SIZE = 10000;
    private final Map<String, String> l1 = new LinkedHashMap<>(L1_SIZE, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry eldest) { return size() > L1_SIZE; }
    };

    public String getVideo(String videoId) {
        if (l1.containsKey(videoId)) return l1.get(videoId);
        // Fallback simulation
        String content = "DatabaseContent_" + videoId;
        l1.put(videoId, content);
        return content;
    }
}