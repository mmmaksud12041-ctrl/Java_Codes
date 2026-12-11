// Import Iterator for forward traversal, LinkedList for doubly-linked list operations, and ListIterator for bidirectional traversal
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

// Main driver class demonstrating LinkedList traversal, reverse iteration, and sublist insertion
public class ColorLinkedList {
    public static void main(String[] args) {
        // Create a LinkedList and populate initial color elements
        LinkedList<String> colors = new LinkedList<>();
        colors.add("red");
        colors.add("blue");
        colors.add("yellow");
        colors.add("orange");

        // Traverse and print elements in forward order using Iterator
        System.out.println("Contents using Iterator:");
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Start a ListIterator at the end of the list and traverse backward in reverse order
        System.out.println("\nContents in reverse using ListIterator:");
        ListIterator<String> listIterator =
        colors.listIterator(colors.size());
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // Create a second LinkedList with additional colors to insert
        LinkedList<String> newColors = new LinkedList<>();
        newColors.add("pink");
        newColors.add("green");

        // Find the index of "yellow" and insert newColors right before it
        int index = colors.indexOf("yellow");
        colors.addAll(index, newColors);

        // Traverse and print the updated LinkedList contents
        System.out.println("\nAfter inserting pink and green:");
        Iterator<String> finalIterator = colors.iterator();
        while (finalIterator.hasNext()) {
            System.out.println(finalIterator.next());
        }
    }
}
