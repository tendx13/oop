package models;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point other) {
        double xDifference = x - other.x;
        double yDifference = y - other.y;

        return Math.sqrt(xDifference * xDifference + yDifference * yDifference);
    }

    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
