import java.util.Scanner;

class Circle {               //Class Circle
    protected double radius;

    Circle(double radius) {     //constructor
        this.radius = radius;
    }

    double area(){                //area calculation using functions
        return Math.PI * radius * radius;
    }
}
class Cylinder extends Circle {            //Extending class Cylinder   [INHERITANCE CONCEPT]
    private double height;

    Cylinder(double radius,double height){       //constructor
        super(radius);                //accessing parent class's variable
        this.height = height;

    }
    double area(){
        return 2*super.area() + 2 * Math.PI * radius*radius;       //calculating area using function
    }
}
public class CylinderCircle_Super{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);               //Scanner initialization

        System.out.println("Enter radius of the circle: ");
        double circleRadius = sc.nextDouble();
        Circle circle = new Circle(circleRadius);              //object of circle class
        System.out.println("Area of circle: " + circle.area());

        System.out.println("Enter radius of cylinder: ");
        double cylinderRadius = sc.nextDouble();                //object of cylinder class
        System.out.println("Enter the height of the cylinder: ");
        double height = sc.nextDouble();

        Cylinder cylinder = new Cylinder(cylinderRadius,height);
        System.out.println("Surface Area of Cylinder: "+ cylinder.area());

        sc.close();                //closing scanner
    }
}
