package lab7a;

public class Point implements Comparable<Point> {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public int compareTo(Point otherPoint) {
        double result;

        result = this.x - otherPoint.x;

        // If the hour is the same for both times, result will be 0 and we need to
        // consider the minutes
        if (result == 0) {
            result = this.y - otherPoint.y;
        }

        return (int) result;
    }

    public String toString() {
        return String.format("%f %f", x, y);
    }
}
