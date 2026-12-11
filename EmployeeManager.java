// Import Scanner class to read user input from the console
import java.util.Scanner;

// Base class representing an employee with basic details and salary
class Employee {
    // Private fields encapsulating employee attributes
    private int id;
    private String name;
    private String department;
    private double salary;

    // Default constructor delegating to the parameterized constructor with default values
    Employee() {
        this(0, "Unknown", "Unknown", 0);
    }

    // Parameterized constructor initializing all employee fields
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Read employee details from the provided Scanner
    void accept(Scanner sc) {
        System.out.print("Employee ID: ");
        id = sc.nextInt();
        // Consume leftover newline after nextInt()
        sc.nextLine();

        System.out.print("Employee Name: ");
        name = sc.nextLine();

        System.out.print("Department: ");
        department = sc.nextLine();

        System.out.print("Salary: ");
        salary = sc.nextDouble();
    }

    // Print employee details to the console
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }

    // Return the employee's base salary
    double getSalary() {
        return salary;
    }
}

// Subclass representing a manager who receives an additional bonus
class Manager extends Employee {
    // Additional bonus amount for the manager
    private double bonus;

    // Default constructor calling Employee's default constructor and setting bonus to 0
    Manager() {
        super();
        bonus = 0;
    }

    // Parameterized constructor initializing Employee fields and manager bonus
    Manager(int id, String name, String department, double salary, double bonus) {
        super(id, name, department, salary);
        this.bonus = bonus;
    }

    // Read base employee fields first, then read manager bonus
    void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Bonus: ");
        bonus = sc.nextDouble();
    }

    // Display base employee details along with bonus and total salary
    void display() {
        super.display();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + getTotalSalary());
    }

    // Compute total salary as base salary plus bonus
    double getTotalSalary() {
        return getSalary() + bonus;
    }
}

// Main driver class to collect manager records and find the highest total salary
public class EmployeeManager {
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);

        // Prompt for the number of managers to enter
        System.out.print("Enter number of managers: ");
        int n = sc.nextInt();

        // Array to store Manager objects
        Manager[] managers = new Manager[n];

        // Collect input for each manager
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Manager " + (i + 1));
            managers[i] = new Manager();
            managers[i].accept(sc);
        }

        // Assume the first manager has the highest total salary initially
        Manager maxManager = managers[0];

        // Compare remaining managers to find the one with the maximum total salary
        for (int i = 1; i < n; i++) {
            if (managers[i].getTotalSalary() > maxManager.getTotalSalary())
                maxManager = managers[i];
        }

        // Display details of the manager with the maximum total salary
        System.out.println("\nManager with Maximum Total Salary:");
        maxManager.display();

        // Close Scanner to release input stream resources
        sc.close();
    }
}
