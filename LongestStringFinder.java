import java.util.List;

public class LongestStringFinder {
    
    public static String getLongestString(List<Character> characters, String[] strings) {
        String longestValidString = "";
        
        for (String str : strings) {
            if (isValidString(str, characters) && str.length() > longestValidString.length()) {
                longestValidString = str;
            }
        }
        
        return longestValidString;
    }
    
    private static boolean isValidString(String str, List<Character> validCharacters) {
        // Check for repetitive identical characters
        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                return false;
            }
        }
        
        // Check if all characters are in the valid list
        for (char c : str.toCharArray()) {
            if (!validCharacters.contains(c)) {
                return false;
            }
        }
        
        return true;
    }
    
    // Example usage
    public static void main(String[] args) {
        List<Character> characters = List.of('A', 'B', 'C', 'D');
        String[] strings = {"AABCDA", "ABCDZADC", "ABCDBCA", "ABCDABDCA"};
        
        String result = getLongestString(characters, strings);
        System.out.println("Longest valid string: " + result);
    }
}