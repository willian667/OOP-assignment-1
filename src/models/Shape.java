package models;

import java.util.ArrayList;

public class Shape {

    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double sum = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());

            sum += current.distance(next);
        }

        return sum;
    }

    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }

        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double longest = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());

            double side = current.distance(next);

            if (side > longest) {
                longest = side;
            }
        }

        return longest;
    }

    public double getLongest() {
        return getLongestSide();
    }
}