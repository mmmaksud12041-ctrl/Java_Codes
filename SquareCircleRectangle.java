import java.util.Scanner;

interface Shape {              //interface Shape
    double area();              //interface method
}

class Rectangle implements Shape {            //Rectangle class implements interface Shape
    protected double length;
    protected double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
                                                        //interface methods implementation
    public double area() {
        return length * breadth;
    }
}

class Square extends Rectangle {                  //Square class extends Rectangle class as both have same method for calculating area where square sides are taken into account in place of length and breadth
    Square(double side) {
        super(side, side);
    }

    public double area() {
        return super.area();
    }
}

class Circle implements Shape {     //Circle class implements interface Shape
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }      
                                          //implementing interface methods
    public double area() {
        return Math.PI * radius * radius;
    }
}

public class SquareCircleRectangle {                            //main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                //initializing scanner

        System.out.print("Enter length of rectangle: ");
        double length = sc.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        double breadth = sc.nextDouble();

        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();

        System.out.print("Enter radius of circle: ");
        double radius = sc.nextDouble();

        Rectangle rectangle = new Rectangle(length, breadth);            //object of Rectangle class 
        Square square = new Square(side);                                //object of Square class
        Circle circle = new Circle(radius);                              //object of Circle class

        System.out.println("\nArea of Rectangle: " + rectangle.area());
        System.out.println("Area of Square: " + square.area());
        System.out.println("Area of Circle: " + circle.area());

        sc.close();            //closing scanner
    }
|
