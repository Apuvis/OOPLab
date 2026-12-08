package OOPLab;

abstract class Shape2D {
    protected static final double PI = 3.14;
    protected double height;
    protected double radius;
    protected double width;

    public Shape2D(double height, double width) {
        this.height = height;
        this.width = width;
    }

    public Shape2D(double radius) {
        this.radius = radius;
    }

    public abstract double getArea();

    public String toString() {
        return "Area: " + getArea();
    }
}

class Circle extends Shape2D {
    public Circle(double radius) {
        super(radius);
    }

    public double getArea() {
        return PI * radius * radius;
    }
}

class Square extends Shape2D {
    public Square(double width) {
        super(width, width);
    }

    public double getArea() {
        return width * width;
    }
}

class Rectangle extends Shape2D {
    public Rectangle(double height, double width) {
        super(height, width);
    }

    public double getArea() {
        return height * width;
    }
}

abstract class Shape3D extends Shape2D {
    protected double depth;

    public Shape3D(double depth, double height, double width) {
        super(height, width);
        this.depth = depth;
    }

    public Shape3D(double height, double radius) {
        super(radius);
        this.height = height;
    }

    public abstract double getVolume();

    public String toString() {
        return "Area: " + getArea() + ", Volume: " + getVolume();
    }
}

class Cylinder extends Shape3D {
    public Cylinder(double height, double radius) {
        super(height, radius);
    }

    public double getVolume() {
        return PI * radius * radius * height;
    }

    public double getArea() {
        return 2 * PI * radius * (radius + height);
    }
}

class Sphere extends Shape3D {
    public Sphere(int depth, double radius) {
        super(depth, radius);
    }

    public double getVolume() {
        return 4.0 / 3.0 * PI * radius * radius * radius;
    }

    public double getArea() {
        return 4 * PI * radius * radius;
    }
}

class Pyramid extends Shape3D {
    public Pyramid(int depth, int height, int width) {
        super(depth, height, width);
    }

    public double getVolume() {
        return width * depth * height / 3.0;
    }

    public double getArea() {
        double base = width * depth;
        double side1 = width * Math.sqrt(Math.pow(depth / 2.0, 2) + height * height);
        double side2 = depth * Math.sqrt(Math.pow(width / 2.0, 2) + height * height);
        return base + side1 + side2;
    }
}

class Cone extends Shape3D {
    public Cone(double height, double radius) {
        super(height, radius);
    }

    public double getVolume() {
        return PI * radius * radius * height / 3.0;
    }

    public double getArea() {
        double slant = Math.sqrt(radius * radius + height * height);
        return PI * radius * (radius + slant);
    }
}

class TestMain {
    public static void main(String[] args) {
        Shape2D c = new Circle(3);
        Shape2D sq = new Square(4);
        Shape2D r = new Rectangle(5, 6);

        System.out.println("Circle: " + c);
        System.out.println("Square: " + sq);
        System.out.println("Rectangle: " + r);

        Shape3D cyl = new Cylinder(5, 2);
        Shape3D sp = new Sphere(1, 3);
        Shape3D py = new Pyramid(4, 5, 6);
        Shape3D co = new Cone(5, 2);

        System.out.println("Cylinder: " + cyl);
        System.out.println("Sphere: " + sp);
        System.out.println("Pyramid: " + py);
        System.out.println("Cone: " + co);
    }
}

public class LabWeek9 {
    public static void main(String[] args) {
        TestMain.main(args);
    }
}