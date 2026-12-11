// Import Iterator for list traversal, LinkedList for doubly-linked list operations, and Scanner for input
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

// Main driver class demonstrating LinkedList input, head insertion, tail removal, and size check
public class IntegerLinkedList {
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);
        // Initialize an empty LinkedList to store Integer elements
        LinkedList<Integer> numbers = new LinkedList<>();

        // Prompt for the number of integer elements to read
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        // Read each integer and append it to the LinkedList
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers.add(sc.nextInt());
        }

        // Iterate through and print the original LinkedList contents
        System.out.println("\nOriginal LinkedList:");
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // Read a new element and insert it at the beginning of the LinkedList
        System.out.print("Enter element to add at first position: ");
        int first = sc.nextInt();
        numbers.addFirst(first);

        // Remove the last element if the LinkedList is not empty
        if (!numbers.isEmpty()) {
            numbers.removeLast();
        }

        // Print the updated LinkedList contents after insertion and removal
        System.out.println("LinkedList after operations:");
        it = numbers.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // Display the current number of elements in the LinkedList
        System.out.println("Size of LinkedList: " + numbers.size());

        // Close Scanner to release input stream resources
        sc.close();
    }
}
