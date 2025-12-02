class Rectangle {
    int length;
    int breadth;

    // Constructor 1 (default 4 × 5)
    Rectangle() {
        this.length = 4;
        this.breadth = 5;
    }

    // Constructor 2 (custom)
    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int area() {
        return length * breadth;
    }
}

public class RectangleMain {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();          // 4 × 5
        Rectangle r2 = new Rectangle(10, 20);    // custom

        System.out.println("Area 1: " + r1.area());
        System.out.println("Area 2: " + r2.area());
    }
}
