package geometry;

public class Circle implements FigureMethod {
    private final double radius;
    private static final double PI = 3.14159265358979;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * PI * radius;
    }
}
