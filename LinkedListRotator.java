public class LinkedListRotator {

    // Node class for linked list
    static class ListNode {
        String val;
        ListNode next;
        
        ListNode(String val) {
            this.val = val;
            this.next = null;
        }
        
        ListNode(String val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static ListNode rotateRight(ListNode head, int n) {
        if (head == null || head.next == null || n == 0) {
            return head;
        }
        
        // Step 1: Find the length of the list
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        
        // Step 2: Calculate effective rotation (handle cases where n >= length)
        int k = n % length;
        if (k == 0) {
            return head; // No rotation needed
        }
        
        // Step 3: Find the new tail (length - k - 1 steps from head)
        ListNode newTail = head;
        for (int i = 0; i < length - k - 1; i++) {
            newTail = newTail.next;
        }
        
        // Step 4: Perform rotation
        ListNode newHead = newTail.next;
        newTail.next = null;
        tail.next = head;
        
        return newHead;
    }
    
    // Helper method to create a linked list from array
    public static ListNode createList(String[] values) {
        if (values == null || values.length == 0) {
            return null;
        }
        
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        
        return head;
    }
    
    // Helper method to print linked list
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print("->");
            }
            current = current.next;
        }
        System.out.println("->null");
    }
    
    public static void main(String[] args) {
        // Create the example list
        String[] values = {"ID_A01", "ID_A02", "ID_A03", "ID_A04", "ID_A05", "ID_A06"};
        ListNode head = createList(values);
        
        System.out.println("Original list:");
        printList(head);
        
        // Rotate by n=2
        int n = 2;
        ListNode rotated = rotateRight(head, n);
        
        System.out.println("Rotated list (n=" + n + "):");
        printList(rotated);
        
        // Expected output: "ID_A05"->"ID_A06"->"ID_A01"->"ID_A02"->"ID_A03"->"ID_A04"->null
        
        // Additional test cases
        System.out.println("\nAdditional test cases:");
        
        // Test with n = length (should return original list)
        ListNode rotated2 = rotateRight(createList(values), 6);
        System.out.println("Rotated by n=6 (length):");
        printList(rotated2);
        
        // Test with n > length
        ListNode rotated3 = rotateRight(createList(values), 8); // 8 % 6 = 2
        System.out.println("Rotated by n=8 (equivalent to n=2):");
        printList(rotated3);
    }
}