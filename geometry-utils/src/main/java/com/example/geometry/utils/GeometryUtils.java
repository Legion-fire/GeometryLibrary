public final class GeometryUtils {
    private GeometryUtils() {}

    public static double metersToCentimeters(double meters) { return meters * 100.0; }
    public static double centimetersToMeters(double cm) { return cm / 100.0; }

    public static PerimetrAndArea largerByArea(PerimetrAndArea a, PerimetrAndArea b) {
        return a.area() >= b.area() ? a : b;
    }

    public static int compareByPerimeter(PerimetrAndArea a, PerimetrAndArea b) {
        return Double.compare(a.perimeter(), b.perimeter());
    }
}
