abstract class Shape {
    //abstract class is a restricted class that cannot be used to create objects to access it must
    //be inherited from another class abstract method is declared without an implementation
    //subclass must provide it
    abstract void draw();
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a rectangle");
    }
}

public class Abstraction {
    //hiding the complex implementation details and showing only essential features
    public static void main(String[] args) {
        Shape shape1 = new Circle();
        Shape shape2 = new Rectangle();
        shape1.draw(); 
        shape2.draw(); 
    }
}