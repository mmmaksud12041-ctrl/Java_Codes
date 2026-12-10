import java.util.Scanner;

interface Operation {      //interface
    double PI = 3.142;
    double area();         //interface function
    double volume();
}

class Circle implements Operation {         //Circle class implements Opperation interface
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }                                                //implementing parent functions

    public double area() {
        return PI * radius * radius;
    }

    public double volume() {
        return 0;
    }
}

class Cylinder implements Operation {          //Cylinder class implements Opperation interface
    private double radius;
    private double height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
                                                  //implementing parent functions
    public double area() {
        return 2 * PI * radius * (radius + height);
    }

    public double volume() {
        return PI * radius * radius * height;
    }
}

public class OperationCircleCylinder {                  //main class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);            //initializing scanner

        System.out.print("Enter radius of circle: ");
        double circleRadius = sc.nextDouble();

        Circle circle = new Circle(circleRadius);            //object of Circle class
        System.out.println("Area of Circle: " + circle.area());

        System.out.print("Enter radius of cylinder: ");
        double cylinderRadius = sc.nextDouble();
        System.out.print("Enter height of cylinder: ");
        double height = sc.nextDouble();

        Cylinder cylinder = new Cylinder(cylinderRadius, height);                //object of Cylinder class
        System.out.println("Surface Area of Cylinder: " + cylinder.area());
        System.out.println("Volume of Cylinder: " + cylinder.volume());

        sc.close();            //closing scanner
    }
}
