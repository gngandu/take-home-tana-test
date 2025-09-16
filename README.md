

# Coding Solutions

## Programming Language
- **Java 17** (or higher compatible version)

## Solutions Overview

### 1. Longest String with Unique Characters
**Solution**: Finds the longest string without consecutive duplicate characters and using only valid characters.  
**How it works**: Iterates through strings, validates character uniqueness and validity, tracks the longest valid string.

### 2. First Unique Product Finder
**Solution**: Finds the first product that appears only once in an array.  
**How it works**: Uses LinkedHashMap to count occurrences while maintaining insertion order, returns first entry with count 1.

### 3. Closest Minimums Distance
**Solution**: Finds the smallest distance between occurrences of the minimum value in an array.  
**How it works**: Finds minimum value, then tracks indices of occurrences to calculate minimum distance between them.

### 4. Three Most Common Words
**Solution**: Returns the three most frequent words in a sentence in alphabetical order.  
**How it works**: Counts word frequencies, sorts by frequency then alphabetically, returns top 3 sorted alphabetically.

### 5. Linked List Rotation
**Solution**: Rotates a linked list to the right by n positions.  
**How it works**: Calculates effective rotation, finds new head/tail positions, and rearranges pointers accordingly.

## How to Run the Code

### Compilation and Execution:
```bash
# Compile all Java files
javac *.java

# Run individual solutions:
java LongestStringFinder
java UniqueProductFinder
java ClosestMinimums
java MostCommonWords
java LinkedListRotator
```

### Alternative: Run specific class directly
```bash
# Compile and run in one step
javac ClassName.java && java ClassName
```

### Example for LongestStringFinder:
```bash
javac LongestStringFinder.java
java LongestStringFinder
```

### Requirements:
- Java Development Kit (JDK) 17 or higher
- Basic command-line tools

Each Java file contains a `main()` method with example test cases that demonstrate the functionality when executed.