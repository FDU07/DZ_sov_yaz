public class RectangleUtils {
    public static double getPerimeter(double x1, double y1, double x2, double y2) {
        double width = Math.abs(x2 - x1);
        double height = Math.abs(y1 - y2);
        return 2 * (width + height);
    }
}
