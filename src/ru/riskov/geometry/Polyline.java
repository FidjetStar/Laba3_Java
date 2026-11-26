package ru.riskov.geometry;

import java.util.ArrayList;
import java.util.List;

public class Polyline {
    private List<Point2D> points;

    public Polyline() {
        this.points = new ArrayList<>();
    }

    public Polyline(Point2D... initialPoints) {
        this.points = new ArrayList<>();
        addPoints(initialPoints);
    }

    // Один метод, который принимает и массив, и перечень точек
    public void addPoints(Point2D... newPoints) {
        if (newPoints != null) {
            for (Point2D p : newPoints) {
                if (p != null) {
                    this.points.add(p);
                }
            }
        }
    }

    public List<Point2D> getPoints() {
        return new ArrayList<>(points);
    }

    public double length() {
        if (points.size() < 2) return 0.0;

        double totalLength = 0.0;
        for (int i = 0; i < points.size() - 1; i++) {
            Point2D p1 = points.get(i);
            Point2D p2 = points.get(i + 1);

            double dx = p2.getX() - p1.getX();
            double dy = p2.getY() - p1.getY();
            totalLength += Math.sqrt(dx * dx + dy * dy);
        }
        return totalLength;
    }

    @Override
    public String toString() {
        return "Ломаная из " + points.size() + " точек, длина: " + length();
    }
}