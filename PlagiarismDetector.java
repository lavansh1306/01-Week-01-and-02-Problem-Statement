import java.util.*;

public class PlagiarismDetector {
    private final Map<Integer, Set<String>> ngramIndex = new HashMap<>();

    public void analyzeDocument(String docId, String content) {
        String[] words = content.toLowerCase().split("\\W+");
        for (int i = 0; i <= words.length - 5; i++) {
            int hash = Objects.hash(words[i], words[i+1], words[i+2], words[i+3], words[i+4]);
            ngramIndex.computeIfAbsent(hash, k -> new HashSet<>()).add(docId);
        }
    }
}