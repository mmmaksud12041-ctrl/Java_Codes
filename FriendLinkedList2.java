// Import Iterator for list traversal, LinkedList for dynamic list storage, and Scanner for input
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

// Main driver class demonstrating LinkedList input collection and iteration
public class FriendLinkedList2 {
    // Entry point of the program
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);
        // Initialize an empty LinkedList to store friend names
        LinkedList<String> friends = new LinkedList<>();

        // Prompt for the number of friends to enter
        System.out.print("Enter number of friends: ");
        int n = sc.nextInt();
        // Consume leftover newline after nextInt()
        sc.nextLine();

        // Read each friend's name and append it to the LinkedList
        for (int i = 0; i < n; i++) {
            // Prompt for the current friend's name (1-based index)
            System.out.print("Enter friend " + (i + 1) + ": ");
            // Add the entered name to the end of the LinkedList
            friends.add(sc.nextLine());
        }

        // Print a header before displaying the stored list
        System.out.println("\nFriends in LinkedList:");
        // Obtain an Iterator to traverse the LinkedList sequentially
        Iterator<String> it = friends.iterator();
        // Loop while more elements remain in the LinkedList
        while (it.hasNext()) {
            // Advance the iterator and print the next friend's name
            System.out.println(it.next());
        }

        // Close Scanner to release input stream resources
        sc.close();
    }
}
