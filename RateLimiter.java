import java.util.concurrent.ConcurrentHashMap;

public class RateLimiter {
    private final ConcurrentHashMap<String, Long> requests = new ConcurrentHashMap<>();

    public boolean checkRateLimit(String clientId) {
        long hourWindow = System.currentTimeMillis() / 3600000;
        String key = clientId + ":" + hourWindow;
        long count = requests.merge(key, 1L, Long::sum);
        return count <= 1000;
    }
}