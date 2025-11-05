// Interface
interface Drawable {
    void draw();
}

// Abstract class
abstract class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    abstract double area(); // abstract method
}

// Concrete class implementing both
class Circle extends Shape implements Drawable {
    double radius;

    Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }

    void showDetails() {
        draw();
        System.out.println("Area: " + area());
    }
}

// Main class
public class Q11 {
// public class AbstractInterfaceExample {
    public static void main(String[] args) {
        Circle c = new Circle("blue", 5.0);
        c.showDetails();
    }
}
