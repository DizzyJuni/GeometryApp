package geometry_utils;

public class UnitConverter {

    public static double cmToMm(double cm) {
        return cm * 10;
    }

    public static double cmToMeters(double cm) {
        return cm / 100;
    }

    public static double metersToCm(double meters) {
        return meters * 100;
    }

    public static double sqCmToSqMeters(double sqCm) {
        return sqCm / 10000;
    }
}
