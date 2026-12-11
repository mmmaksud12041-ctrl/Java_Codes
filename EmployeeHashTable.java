// Import Hashtable for key-value mapping, Iterator and Map for entry traversal, and Scanner for input
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

// Main driver class demonstrating Hashtable population, entry iteration, and key lookup
public class EmployeeHashTable {
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);
        // Initialize a Hashtable mapping employee names (String) to salaries (Double)
        Hashtable<String, Double> employees = new Hashtable<>();

        // Prompt for the number of employee records to enter
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        // Consume leftover newline after nextInt()
        sc.nextLine();

        // Read each employee's name and salary and store them in the Hashtable
        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine();
            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();
            // Consume leftover newline after nextDouble()
            sc.nextLine();
            employees.put(name, salary);
        }

        // Iterate over all key-value entries in the Hashtable and print them
        System.out.println("\nEmployee Hash Table:");
        Iterator> it =
        employees.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Double> entry = it.next();
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Prompt for an employee name and look up their salary if present
        System.out.print("\nEnter employee name to search: ");
        String searchName = sc.nextLine();
        if (employees.containsKey(searchName)) {
            System.out.println("Salary of " + searchName +
            " = " + employees.get(searchName));
        } else {
            System.out.println("Employee not found.");
        }

        // Close Scanner to release input stream resources
        sc.close();
    }
}
