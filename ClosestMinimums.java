public class ClosestMinimums {
    
    public static int findMinDistance(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        
        // Find the minimum value in the array
        int minValue = Integer.MAX_VALUE;
        for (int num : arr) {
            if (num < minValue) {
                minValue = num;
            }
        }
        
        int minDistance = Integer.MAX_VALUE;
        int lastMinIndex = -1;
        
        // Find all occurrences of the minimum value and calculate distances
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == minValue) {
                if (lastMinIndex != -1) {
                    int distance = i - lastMinIndex;
                    if (distance < minDistance) {
                        minDistance = distance;
                    }
                }
                lastMinIndex = i;
            }
        }
        
        return minDistance;
    }
    
    // More efficient single-pass solution
    public static int findMinDistanceOptimized(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        
        int minValue = Integer.MAX_VALUE;
        int minDistance = Integer.MAX_VALUE;
        int lastMinIndex = -1;
        
        // Single pass: find min value and track closest occurrences simultaneously
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < minValue) {
                // Found new minimum, reset tracking
                minValue = arr[i];
                minDistance = Integer.MAX_VALUE;
                lastMinIndex = i;
            } else if (arr[i] == minValue) {
                if (lastMinIndex != -1) {
                    int distance = i - lastMinIndex;
                    if (distance < minDistance) {
                        minDistance = distance;
                    }
                }
                lastMinIndex = i;
            }
        }
        
        return minDistance;
    }
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 5, 2};
        int result = findMinDistance(arr);
        System.out.println("Distance between closest minimums: " + result); // Output: 3
        
        // Additional test cases
        int[] test1 = {5, 3, 1, 7, 1, 9, 1}; // Minimum 1 at indices 2,4,6
        System.out.println("Test 1: " + findMinDistance(test1)); // Output: 2 (4-2)
        
        int[] test2 = {2, 2, 2, 2, 2}; // All minimums
        System.out.println("Test 2: " + findMinDistance(test2)); // Output: 1
        
        int[] test3 = {4, 3, 2, 1, 5, 1, 6, 1}; // Minimum 1 at indices 3,5,7
        System.out.println("Test 3: " + findMinDistance(test3)); // Output: 2 (5-3)
    }
}