import java.util.concurrent.ConcurrentHashMap;

public class DNSResolver {
    record DNSEntry(String ip, long expiry) {}
    private final ConcurrentHashMap<String, DNSEntry> cache = new ConcurrentHashMap<>();

    public String resolve(String domain) {
        DNSEntry entry = cache.get(domain);
        if (entry != null && System.currentTimeMillis() < entry.expiry) {
            return entry.ip + " (Cache HIT)";
        }
        // Simulate Upstream Query
        String ip = "172.217.14.206"; 
        cache.put(domain, new DNSEntry(ip, System.currentTimeMillis() + 300000));
        return ip + " (Cache MISS)";
    }
}