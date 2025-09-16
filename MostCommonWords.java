import java.util.*;
import java.util.stream.Collectors;

public class MostCommonWords {
    
    public static List<String> findThreeMostCommon(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        // Split the sentence into words
        String[] words = sentence.toLowerCase().split("\\s+");
        
        // Count word frequencies
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
        
        // Create a list of map entries and sort by frequency (descending) then alphabetically (ascending)
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordCount.entrySet());
        
        entries.sort((a, b) -> {
            // First sort by frequency descending
            int freqCompare = b.getValue().compareTo(a.getValue());
            if (freqCompare != 0) {
                return freqCompare;
            }
            // If frequencies are equal, sort alphabetically ascending
            return a.getKey().compareTo(b.getKey());
        });
        
        // Get the top 3 most common words
        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(3, entries.size()); i++) {
            result.add(entries.get(i).getKey());
        }
        
        // Sort the result alphabetically (ascending)
        Collections.sort(result);
        
        return result;
    }
    
    // Alternative solution using Java Streams
    public static List<String> findThreeMostCommonStreams(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        return Arrays.stream(sentence.toLowerCase().split("\\s+"))
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()))
                .entrySet().stream()
                .sorted((a, b) -> {
                    int freqCompare = Long.compare(b.getValue(), a.getValue());
                    return freqCompare != 0 ? freqCompare : a.getKey().compareTo(b.getKey());
                })
                .limit(3)
                .map(Map.Entry::getKey)
                .sorted()
                .collect(Collectors.toList());
    }
    
    public static void main(String[] args) {
        String input = "hi there care to discuss algorithm basis or how to solve algorithm or";
        
        List<String> result = findThreeMostCommon(input);
        System.out.println("Three most common words: " + result); // Output: ["algorithm", "or", "to"]
        
        List<String> result2 = findThreeMostCommonStreams(input);
        System.out.println("Using streams: " + result2); // Output: ["algorithm", "or", "to"]
        
        // Additional test cases
        String test1 = "a a a b b b c c c d";
        System.out.println("Test 1: " + findThreeMostCommon(test1)); // Output: ["a", "b", "c"] (sorted alphabetically)
        
        String test2 = "apple banana apple cherry banana apple";
        System.out.println("Test 2: " + findThreeMostCommon(test2)); // Output: ["apple", "banana", "cherry"]
        
        String test3 = "the quick brown fox jumps over the lazy dog the";
        System.out.println("Test 3: " + findThreeMostCommon(test3)); // Output: ["the", "brown", "dog"] (or similar based on frequency)
    }
}