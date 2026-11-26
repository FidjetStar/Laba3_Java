package ru.riskov.geometry;

public class Circle extends Figure {
    private Point2D center;
    private double radius;

    public Circle(Point2D center, double radius) {
        this.center = center;
        setRadius(radius); // Вызываем сеттер для проверки!
    }

    public Point2D getCenter() {return center;}
    public double getRadius() {return radius;}
    public void setCenter(Point2D center) { this.center = center;}
    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть > 0");
        }
        this.radius = radius;
    }

    @Override
    public double square() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Круг (центр: " + center + ", радиус: " + radius + ")";
    }
}