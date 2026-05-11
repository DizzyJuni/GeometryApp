import geometry.FigureMethod;

public class Sphere implements FigureMethod {
    private final double radius;
    private static final double PI = 3.14159265358979;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return 4 * PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * PI * radius;
    }
}
