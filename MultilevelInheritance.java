import java.util.Scanner;

class Employee {              //Employee class
    protected String name;        //protected variables
    protected double salary;

    Employee(String name, double salary) {          //Employee class constructor
        this.name = name;
        this.salary = salary;
    }

    void display() {                   //display function
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {                //Developer class inherits Employee class
    protected String projectname;            //protected variables

    Developer(String name, double salary, String projectname) {                  //Developer class constructor
        super(name, salary);  
        this.projectname = projectname;
    }

    void display() {                                                //display function
        super.display();
        System.out.println("Project Name: " + projectname);
    }
}

class Programmer extends Developer {                //Programmer class inherits Developer class
    private String proglanguage;                    //protected variables

    Programmer(String name, double salary, String projectname, String proglanguage) {              //Programmer class constructor
        super(name, salary, projectname);
        this.proglanguage = proglanguage;
    }

    void display() {                            //display function
        super.display();
        System.out.println("Programming Language: " + proglanguage);
    }
}

public class MultilevelInheritance {       //main class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                      //initializing scanner 

        System.out.print("Enter Developer name: ");
        String name = sc.nextLine();

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter project name: ");
        String projectname = sc.nextLine();

        Developer developer = new Developer(name, salary, projectname);      //Object of Developer class

        System.out.println("\nDeveloper Details:");
        developer.display();

        System.out.println("\nInheritance: Employee -> Developer -> Programmer");

        sc.close();                  //closing scanner
    }
}
