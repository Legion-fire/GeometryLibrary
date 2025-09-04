public interface PerimetrAndArea {
    double area();
    double perimeter();
    default String name() {
        return getClass().getSimpleName();
    }
}