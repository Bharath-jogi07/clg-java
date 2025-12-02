package module4;

class Shape {
    void displayShape() {
        System.out.println("This is a shape");
    }
}

class Circle extends Shape {
    double radius = 5;

    void area() {
        System.out.println("Circle Area = " + (Math.PI * radius * radius));
    }
}

class Rectangle extends Shape {
    int length = 4, breadth = 6;

    void area() {
        System.out.println("Rectangle Area = " + (length * breadth));
    }
}

public class ShapeMain {
    public static void main(String[] args) {
        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.displayShape();
        c.area();

        r.displayShape();
        r.area();
    }
}
