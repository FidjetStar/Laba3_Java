package ru.riskov.geometry;

public class Rectangle extends Figure {
    private Point2D topLeft;
    private double width;  // ширина
    private double height; // высота

    public Rectangle(Point2D topLeft, double width, double height) {
        this.topLeft = topLeft;
        setWidth(width);     // Проверка на > 0
        setHeight(height);   // Проверка на > 0
    }

    public Point2D getTopLeft() {return topLeft;}
    public double getWidth() {return width;}
    public double getHeight() {return height;}
    public void setTopLeft(Point2D topLeft) {this.topLeft = topLeft;}

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Ширина должна быть > 0");
        }
        this.width = width;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Высота должна быть > 0");
        }
        this.height = height;
    }

    @Override
    public double square() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Прямоугольник (угол: " + topLeft + ", ширина: " + width + ", высота: " + height + ")";
    }
}