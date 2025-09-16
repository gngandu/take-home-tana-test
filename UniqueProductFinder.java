import java.util.LinkedHashMap;
import java.util.Map;

public class UniqueProductFinder {
    
    public static String firstUniqueProduct(String[] products) {
        if (products == null || products.length == 0) {
            return null;
        }
        
        // Use LinkedHashMap to maintain insertion order and count occurrences
        Map<String, Integer> productCount = new LinkedHashMap<>();
        
        // Count occurrences of each product
        for (String product : products) {
            productCount.put(product, productCount.getOrDefault(product, 0) + 1);
        }
        
        // Find the first product with count = 1
        for (Map.Entry<String, Integer> entry : productCount.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        
        return null; // No unique product found
    }
    
    // Alternative solution using array iteration (more space efficient)
    public static String firstUniqueProductAlternative(String[] products) {
        if (products == null || products.length == 0) {
            return null;
        }
        
        for (int i = 0; i < products.length; i++) {
            boolean isUnique = true;
            
            // Check if current product appears only once
            for (int j = 0; j < products.length; j++) {
                if (i != j && products[i].equals(products[j])) {
                    isUnique = false;
                    break;
                }
            }
            
            if (isUnique) {
                return products[i];
            }
        }
        
        return null; // No unique product found
    }
    
    // Example usage
    public static void main(String[] args) {
        String[] products = {"Apple", "Computer", "Apple", "Bag"};
        String result = firstUniqueProduct(products);
        System.out.println("First unique product: " + result); // Output: "Computer"
        
        // Test with no unique products
        String[] noUnique = {"Apple", "Apple", "Banana", "Banana"};
        String result2 = firstUniqueProduct(noUnique);
        System.out.println("Result with no unique: " + result2); // Output: null
    }
}