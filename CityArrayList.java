// Import ArrayList for dynamic list storage, Iterator for traversal/removal, and Scanner for input
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

// Main driver class demonstrating ArrayList population, iteration, and element removal via Iterator
public class CityArrayList {
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);
        // Initialize an empty ArrayList to store city names
        ArrayList<String> cities = new ArrayList<>();

        // Prompt for the number of cities to enter
        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();
        // Consume leftover newline after nextInt()
        sc.nextLine();

        // Read each city name and add it to the ArrayList
        for (int i = 0; i < n; i++) {
            System.out.print("Enter city " + (i + 1) + ": ");
            cities.add(sc.nextLine());
        }

        // Obtain an Iterator and print each element in the ArrayList
        System.out.println("\nArrayList contents:");
        Iterator<String> it = cities.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // Reset iterator to the start and remove every element safely during iteration
        it = cities.iterator();
        while (it.hasNext()) {
        it.next();
        it.remove();
        }

        // Print the ArrayList to confirm all elements have been removed
        System.out.println("ArrayList after removing all elements:");
        System.out.println(cities);

        // Close Scanner to release input stream resources
        sc.close();
    }
}
