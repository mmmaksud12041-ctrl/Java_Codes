// Import Scanner class (unused in current main method)
import java.util.Scanner;

// Interface defining a contract for shapes with an area calculation method
interface Shape {
    // Abstract method to compute and display the area
    abstract void area();
}

// Class representing a 2D circle implementing Shape
class Circle implements Shape{
    // Constant approximation of pi and immutable radius
    final double PI = 3.14; 
    final double radius;

    // Constructor initializing circle radius
    Circle(double radius){
        this.radius = radius;
    }

    // Calculate and print the area of the circle (pi * r^2)
    @Override 
    public void area(){
        double result = PI * radius * radius;
        System.out.println("Area of Circle: "+ result);
    }
} 

// Class representing a 3D sphere implementing Shape
class Sphere implements Shape {
    // Constant approximation of pi and immutable radius
    final double PI = 3.14;
    final double radius;
    
    // Constructor initializing sphere radius
    Sphere(double radius){
        this.radius = radius;
    }

    // Calculate and print the surface area of the sphere (4 * pi * r^2)
    @Override 
    public void area(){
        double result = 4 * PI * radius * radius;
        System.out.println("Surface Area of Sphere: "+result);
    }
}

// Main driver class testing Circle and Sphere area calculations
public class ShapeCircleSphere{
    public static void main(String args[]){
        // Fixed radius value used for both shapes
        final double r = 5;
        
        // Instantiate Circle and compute its area
        Circle c = new Circle(r);
        c.area();
        
        // Instantiate Sphere and compute its surface area
        Sphere s = new Sphere(r);
        s.area();
    }
}
