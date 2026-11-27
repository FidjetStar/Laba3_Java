package ru.riskov.geometry;
import java.util.Objects;


public class Point2D_equals implements Cloneable { // интерфейс чтобы могли клонировать явное разрешение
    double x;
    double y;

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
        if (this == obj) return true; // this это объект для которого вызывается метод, obj тот который мы передаем
        if (obj == null || getClass() != obj.getClass()) return false; // проверка на одинаковость типов
        Point2D_equals other = (Point2D_equals) obj; // приводим тип чтобы взять после координаты
        return this.x == other.x && this.y == other.y;
    }

    // Переопределение метода клонирования из класса Object
    @Override
    public Point2D_equals clone() { // Переопределяем метод clone(), который унаследован от Object.
        // в классе Object он объявлен как protected
        try {
            // super.clone() создает поверхностную копию объекта
            return (Point2D_equals) super.clone(); // метод super.clone() возвращает тип Object. Мы приводим его к нашей точке, чтобы метод возвращал именно Point2D_equals
        }
        catch (CloneNotSupportedException e) {
            throw new RuntimeException("Клонирование не поддерживается", e);
        }
    }
}