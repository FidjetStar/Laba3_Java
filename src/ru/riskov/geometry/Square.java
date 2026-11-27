package ru.riskov.geometry;

public class Square extends Figure {
    private Point2D topLeft;
    private double side;

    public Square(Point2D topLeft, double side) {
        this.topLeft = topLeft;
        setSide(side);
    }

    public Square(double x, double y, double side) {
        this.topLeft = new Point2D(x, y);
        setSide(side);
    }

    public double getSide() {
        return side;
    }
    public void setTopLeft(Point2D topLeft) {this.topLeft = topLeft;}
    public Point2D getTopLeft() {
        return topLeft;
    }
    public void setSide(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона квадрата должна быть больше 0!");
        }
        this.side = side;
    }

    public Polyline getPolyline() {
        Point2D p1 = topLeft; // левый верхний
        Point2D p2 = new Point2D(topLeft.getX() + side, topLeft.getY()); // правый верхний
        Point2D p3 = new Point2D(topLeft.getX() + side, topLeft.getY() - side); // правый нижний
        Point2D p4 = new Point2D(topLeft.getX(), topLeft.getY() - side); // левый нижний

        return new Polyline(p1, p2, p3, p4);
    }

    @Override
    public double square() {
        return side * side;
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }
}