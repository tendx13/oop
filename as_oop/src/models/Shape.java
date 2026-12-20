package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<Point>();

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double perimeter = 0;

        if (points.size() < 2) {
            return perimeter;
        }

        for (int i = 0; i < points.size(); i++) {
            Point firstPoint = points.get(i);
            Point secondPoint;

            if (i == points.size() - 1) {
                secondPoint = points.get(0);
            } else {
                secondPoint = points.get(i + 1);
            }

            perimeter = perimeter + firstPoint.distance(secondPoint);
        }

        return perimeter;
    }

    public double getLongestSide() {
        double longestSide = 0;

        if (points.size() < 2) {
            return longestSide;
        }

        for (int i = 0; i < points.size(); i++) {
            Point firstPoint = points.get(i);
            Point secondPoint;

            if (i == points.size() - 1) {
                secondPoint = points.get(0);
            } else {
                secondPoint = points.get(i + 1);
            }

            double side = firstPoint.distance(secondPoint);

            if (side > longestSide) {
                longestSide = side;
            }
        }

        return longestSide;
    }

    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }

        return calculatePerimeter() / points.size();
    }
}
