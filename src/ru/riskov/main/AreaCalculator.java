package ru.riskov.main;
import ru.riskov.geometry.Figure;

import java.util.List;

public class AreaCalculator {
    public static double totalArea(List<Figure> figures) { // принимаем набор фигур, методе статический чтобы не нужно было создавать объекты
        // Благодаря полиморфизму, в этот список можно положить всё, что наследуется от Figure
        double total = 0.0;
        for (Figure f : figures) {
            total += f.square();
        }
        return total;
    }
}