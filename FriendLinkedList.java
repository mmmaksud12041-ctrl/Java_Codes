// Import Iterator for list traversal, LinkedList for dynamic list storage, and Scanner for input
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

// Main driver class demonstrating LinkedList input collection and iteration
public class FriendLinkedList {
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
            System.out.print("Enter friend " + (i + 1) + ": ");
            friends.add(sc.nextLine());
        }

        // Iterate through the LinkedList and print each friend's name
        System.out.println("\nFriends in LinkedList:");
        Iterator<String> it = friends.iterator();
        while (it.hasNext()) {
        System.out.println(it.next());
        }

        // Close Scanner to release input stream resources
        sc.close();
    }
}
