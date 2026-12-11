// Import Iterator for set traversal, Scanner for input, and TreeSet for sorted unique elements
import java.util.Iterator;
import java.util.Scanner;
import java.util.TreeSet;

// Main driver class demonstrating TreeSet sorting, duplicate removal, iteration, and element search
public class SortedUniqueSearch {
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);
        // Initialize an empty TreeSet to store Integer elements in ascending order with no duplicates
        TreeSet<Integer> numbers = new TreeSet<>();

        // Prompt for the number of integers to enter
        System.out.print("Enter number of integers: ");
        int n = sc.nextInt();

        // Read n integers and insert them into the TreeSet
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        // Iterate through the TreeSet and print elements in sorted order
        System.out.println("\nSorted collection without duplicates:");
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
        System.out.print(it.next() + " ");
        }
        System.out.println();

        // Prompt for a target integer and check whether it exists in the TreeSet
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        if (numbers.contains(key)) {
            System.out.println(key + " is present in the collection.");
        } else {
            System.out.println(key + " is not present in the collection.");
        }

        // Close Scanner to release input stream resources
        sc.close();
    }
}
