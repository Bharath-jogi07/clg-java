class Cylinder {
    private double radius;
    private double height;

    // Getters & Setters
    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    // Methods
    public double surfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    public double volume() {
        return Math.PI * radius * radius * height;
    }

    // Constructor
    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
}

public class CylinderMain {
    public static void main(String[] args) {
        Cylinder c = new Cylinder(5, 10);

        System.out.println("Surface Area: " + c.surfaceArea());
        System.out.println("Volume: " + c.volume());
    }
}
