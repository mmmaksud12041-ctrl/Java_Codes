// Import Scanner class to read user input from the console
import java.util.Scanner;

// Abstract base class representing general staff members
abstract class Staff {
    // Fields accessible within subclasses and the same package
    protected String name;
    protected String address;

    // Constructor to initialize common staff attributes
    Staff(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Abstract method to be implemented by subclasses for salary calculation
    abstract double calculateSalary();

    // Print shared staff details
    void displayBasicDetails() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}

// Subclass representing full-time staff with fixed salary plus allowances
class FullTimeStaff extends Staff {
    // Full-time specific attributes
    private String department;
    private double salary;
    private double hra;
    private double da;

    // Constructor initializing base fields, department, base salary, HRA (8%), and DA (5%)
    FullTimeStaff(String name, String address, String department, double salary) {
        super(name, address);
        this.department = department;
        this.salary = salary;
        hra = 0.08 * salary;
        da = 0.05 * salary;
    }

    // Compute total salary including HRA and DA
    double calculateSalary() {
        return salary + hra + da;
    }

    // Display full-time staff details and calculated total salary
    void display() {
        displayBasicDetails();
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + salary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

// Subclass representing part-time staff paid hourly
class PartTimeStaff extends Staff {
    // Part-time specific attributes
    private double numberOfHours;
    private double ratePerHour;

    // Constructor initializing base fields, hours worked, and hourly rate
    PartTimeStaff(String name, String address, double numberOfHours, double ratePerHour) {
        super(name, address);
        this.numberOfHours = numberOfHours;
        this.ratePerHour = ratePerHour;
    }

    // Compute total pay based on hours worked and hourly rate
    double calculateSalary() {
        return numberOfHours * ratePerHour;
    }

    // Display part-time staff details and calculated total salary
    void display() {
        displayBasicDetails();
        System.out.println("Number of Hours: " + numberOfHours);
        System.out.println("Rate per Hour: " + ratePerHour);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

// Main driver class for collecting staff data and displaying salary summaries
public class StaffSalary {
    public static void main(String[] args) {
        // Create Scanner to read input from standard input
        Scanner sc = new Scanner(System.in);

        // Prompt for total number of staff entries
        System.out.print("Enter number of staff members: ");
        int n = sc.nextInt();
        // Consume leftover newline after nextInt()
        sc.nextLine();

        // Array holding polymorphic Staff references
        Staff[] staff = new Staff[n];

        // Loop to gather input for each staff member
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Staff " + (i + 1));

            // Select staff type
            System.out.print("Enter 1 for Full-Time or 2 for Part-Time: ");
            int choice = sc.nextInt();
            // Consume leftover newline after nextInt()
            sc.nextLine();

            // Read common details
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Address: ");
            String address = sc.nextLine();

            if (choice == 1) {
                // Read full-time details and instantiate FullTimeStaff
                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();
                // Consume leftover newline after nextDouble()
                sc.nextLine();

                staff[i] = new FullTimeStaff(name, address, department, salary);
            } else {
                // Read part-time details and instantiate PartTimeStaff
                System.out.print("Number of Hours: ");
                double hours = sc.nextDouble();

                System.out.print("Rate per Hour: ");
                double rate = sc.nextDouble();
                // Consume leftover newline after nextDouble()
                sc.nextLine();

                staff[i] = new PartTimeStaff(name, address, hours, rate);
            }
        }

        // Display all full-time staff members
        System.out.println("\n===== Full-Time Staff =====");
        for (Staff member : staff) {
            if (member instanceof FullTimeStaff) {
                ((FullTimeStaff) member).display();
                System.out.println("--------------------");
            }
        }

        // Display all part-time staff members
        System.out.println("\n===== Part-Time Staff =====");
        for (Staff member : staff) {
            if (member instanceof PartTimeStaff) {
                ((PartTimeStaff) member).display();
                System.out.println("--------------------");
            }
        }

        // Close Scanner to release input stream resources
        sc.close();
    }
}
