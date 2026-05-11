package geometry_utils;

import geometry.FigureMethod;

public class FigureComparator {

    public static FigureMethod larger(FigureMethod first, FigureMethod second) {
        return first.getArea() >= second.getArea() ? first : second;
    }

    public static FigureMethod smaller(FigureMethod first, FigureMethod second) {
        return first.getArea() <= second.getArea() ? first : second;
    }

    public static double compareByArea(FigureMethod first, FigureMethod second) {
        return first.getArea() - second.getArea();
    }

    public static boolean equals(FigureMethod first, FigureMethod second) {
        return compareByArea(first, second) == 0;
    }
}
