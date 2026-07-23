package oop;

// ABSTRACTION
// An abstract class defines "what must be done" without saying "how".
// Subclasses are forced to provide the "how" by implementing the
// abstract method(s). Users of Shape only need to know calculateArea()
// exists - not how each shape computes it.
abstract class Shape {
    abstract double calculateArea(); // no body - subclasses must implement

    void describe() { // concrete (shared) method
        System.out.println("This shape's area is: " + calculateArea());
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return width * height;
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(3);
        Shape rectangle = new Rectangle(4, 5);

        // Shape s = new Shape(); // NOT ALLOWED - abstract classes can't be instantiated

        circle.describe();
        rectangle.describe();
    }
}
