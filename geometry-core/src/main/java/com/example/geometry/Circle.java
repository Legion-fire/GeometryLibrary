public class Circle implements PerimetrAndArea {
    private final double radius;

    public Circle(double radius) {
        if (radius < 0) throw new IllegalArgumentException("radius < 0");
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    @Override public double area() {
        return Math.PI * radius * radius; }
    @Override public double perimeter() {
        return 2 * Math.PI * radius; }

    @Override public String toString() {
        return "Circle{radius=" + radius + "}"; }
}
