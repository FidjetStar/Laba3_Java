package ru.riskov.geometry;

public class Point2D_equals {
    private double x;
    private double y;

    public Point2D_equals(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // this этот объект для которого вызывалс метод obj тот который передали
        if (obj == null || getClass() != obj.getClass()) return false; // проверяем одинаковостт типов
        Point2D_equals other = (Point2D_equals) obj; // приводим тип  чтобы смочь достать координаты
        return this.x == other.x && this.y == other.y;
    }
}