import geometry.Circle;
import geometry.FigureMethod;
import geometry.Rectangle;
import geometry.Triangle;
import geometry_utils.FigureComparator;
import geometry_utils.UnitConverter;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(4, 6);
        Triangle triangle = new Triangle(3, 4, 5);
        Cube cube = new Cube(5);
        Sphere sphere = new Sphere(6);

        System.out.println("=== Площадь и периметр ===");
        System.out.printf("Круг: площадь = %.2f, периметр = %.2f%n",
                circle.getArea(), circle.getPerimeter());
        System.out.printf("Прямоугольник: площадь = %.2f, периметр = %.2f%n",
                rectangle.getArea(), rectangle.getPerimeter());
        System.out.printf("Треугольник: площадь = %.2f, периметр = %.2f%n",
                triangle.getArea(), triangle.getPerimeter());

        System.out.println("\n=== Утилиты: конвертация единиц ===");
        double areaInCm = circle.getArea();
        double areaInMm = UnitConverter.cmToMm(areaInCm);
        double areaInM = UnitConverter.sqCmToSqMeters(areaInCm);
        System.out.printf("Площадь круга: %.2f см² = %.4f м²%n", areaInCm, areaInM);
        System.out.printf("Площадь круга: %.2f см² = %.4f мм²%n", areaInCm, areaInMm);

        System.out.println("\n=== Утилиты: сравнение фигур ===");
        FigureMethod larger = FigureComparator.larger(circle, rectangle);
        System.out.printf("Большая фигура (круг vs прямоугольник): %s с площадью %.2f%n",
                larger.getClass().getSimpleName(), larger.getArea());

        System.out.printf("Площади круга и треугольника равны? %b%n",
                FigureComparator.equals(circle, triangle));

        System.out.println("\n=== 3D фигуры ===");
        System.out.printf("Куб: площадь поверхности %.2f. Сумма ребер %.2f%n",
                cube.getArea(), cube.getPerimeter());
        System.out.printf("Сфера: площадь поверхности = %.2f. Длина окружности = %.2f%n",
                sphere.getArea(), sphere.getPerimeter());
    }
}