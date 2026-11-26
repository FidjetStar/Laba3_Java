package ru.riskov.main;

import ru.riskov.geometry.Figure;

import java.util.List;

public class AreaCalculator {
    public static double totalArea(List<Figure> figures) { // принимаем набор фигур
        double total = 0.0;
        for (Figure f : figures) {
            if (f != null) {
                total += f.square();
            }
        }
        return total;
    }
}