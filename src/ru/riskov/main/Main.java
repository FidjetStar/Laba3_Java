package ru.riskov.main;
import ru.riskov.contacts.PhoneDirectory;
import ru.riskov.geometry.*;
import ru.riskov.students.range_grades;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {
    // ================= ВОЗВЕДЕНИЕ В СТЕПЕНЬ =================
    private static double power(String xStr, String yStr) {
        return pow(parseInt(xStr), parseInt(yStr));
    }
    public static void main(String[] args) {
        // Если переданы два аргумента командной строки
        if (args.length == 2) {
            try {
                System.out.println(args[0] + " ^ " + args[1] + " = " + power(args[0], args[1]));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: необходимо передать два целых числа!"
                );
            }
            return;
        }
        if (args.length != 0) {
            System.out.println("Ошибка: для возведения в степень необходимо передать два аргумента."
            );
            return;
        }
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("1. Point2D - Двумерная точка");
            System.out.println("2. Point3D - Трехмерная точка");
            System.out.println("3. Circle - Круг");
            System.out.println("4. Square - Квадрат");
            System.out.println("5. Rectangle - Прямоугольник");
            System.out.println("6. Triangle - Треугольник");
            System.out.println("7. Polyline - Ломаная");
            System.out.println("8. PhoneDirectory - Телефонный справочник");
            System.out.println("9. Student - Диапазон оценок");
            System.out.println("10. Point2D_equals - Сравнение и клонирование");
            System.out.println("11. AreaCalculator - Общая площадь");
            System.out.println("0. Выход");
            int choice = readInt(scanner, "Выберите задание: ", 0, 11);
            switch (choice) {
                case 1 -> taskPoint2D(scanner);
                case 2 -> taskPoint3D(scanner);
                case 3 -> taskCircle(scanner);
                case 4 -> taskSquare(scanner);
                case 5 -> taskRectangle(scanner);
                case 6 -> taskTriangle(scanner);
                case 7 -> taskPolyline(scanner);
                case 8 -> taskPhoneDirectory(scanner);
                case 9 -> taskStudent(scanner);
                case 10 -> taskEquals(scanner);
                case 11 -> taskAreaCalculator(scanner);
                case 0 -> {
                    System.out.println("Программа завершена.");
                    return;
                }
            }
        }
    }
    // ================ ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ =================

    private static int getMode(Scanner scanner) {
        System.out.println("\n1. Готовый пример");
        System.out.println("2. Ручной ввод");
        System.out.println("3. Назад");
        return readInt(scanner, "Выберите режим: ", 1, 3);
    }

    private static int readInt(Scanner scanner, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Введите число от " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: необходимо ввести целое число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value)) {
                    return value;
                }
                System.out.println("Введите конечное число.");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: необходимо ввести число.");
            }
        }
    }
    private static String readString(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Строка не должна быть пустой.");
        }
    }
    // ================= 1. POINT2D =================
    private static void taskPoint2D(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        if (mode == 1) {
            Point2D point = new Point2D(3.5, -2.0);
            System.out.println("Точка: " + point);
        }
        else {
            double x = readDouble(scanner, "Введите X: ");
            double y = readDouble(scanner, "Введите Y: ");
            Point2D point = new Point2D(x, y);
            System.out.println("Результат: " + point);
        }
    }
    // ================= 2. POINT3D =================
    private static void taskPoint3D(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        if (mode == 1) {
            Point3D point = new Point3D(1, 2, 3);
            System.out.println("Трехмерная точка: " + point);
        }
        else {
            double x = readDouble(scanner, "Введите X: ");
            double y = readDouble(scanner, "Введите Y: ");
            double z = readDouble(scanner, "Введите Z: ");
            Point3D point = new Point3D(x, y, z);
            System.out.println("Результат: " + point);
        }
    }
    // ================= 3. CIRCLE =================
    private static void taskCircle(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        try {
            Circle circle;
            if (mode == 1) {
                circle = new Circle(new Point2D(0, 0), 5);
            }
            else {
                double x = readDouble(scanner, "Центр X: ");
                double y = readDouble(scanner, "Центр Y: ");
                double radius = readDouble(scanner, "Радиус: ");

                circle = new Circle(new Point2D(x, y), radius);
            }
            System.out.println(circle);
            System.out.println("Площадь: " + circle.square());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    // ================= 4. SQUARE =================
    private static void taskSquare(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        try {
            Square square;
            if (mode == 1) {
                square = new Square(5, 3, 10);
            }
            else {
                double x = readDouble(scanner, "Левый верхний угол X: ");
                double y = readDouble(scanner, "Левый верхний угол Y: ");
                double side = readDouble(scanner, "Сторона квадрата: ");

                square = new Square(x, y, side);
            }
            System.out.println(square);
            System.out.println("Площадь: " + square.square());
            Polyline polyline = square.getPolyline();
            System.out.println("Ломаная квадрата: " + polyline);
            System.out.println("Длина ломаной: " + polyline.length());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    // ================= 5. RECTANGLE =================
    private static void taskRectangle(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        try {
            Rectangle rectangle;
            if (mode == 1) {
                rectangle = new Rectangle(
                        new Point2D(2, 2), 4, 6
                );
            }
            else {
                double x = readDouble(scanner, "Угол X: ");
                double y = readDouble(scanner, "Угол Y: ");
                double width = readDouble(scanner, "Ширина: ");
                double height = readDouble(scanner, "Высота: ");
                rectangle = new Rectangle(
                        new Point2D(x, y), width, height
                );
            }
            System.out.println(rectangle);
            System.out.println("Площадь: " + rectangle.square());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    // ================= 6. TRIANGLE =================
    private static void taskTriangle(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        Triangle triangle;
        if (mode == 1) {
            triangle = new Triangle(
                    new Point2D(0, 0),
                    new Point2D(3, 0),
                    new Point2D(0, 4)
            );
        }
        else {
            System.out.println("Введите координаты трех точек:");
            Point2D p1 = readPoint(scanner, "Первая точка");
            Point2D p2 = readPoint(scanner, "Вторая точка");
            Point2D p3 = readPoint(scanner, "Третья точка");
            triangle = new Triangle(p1, p2, p3);
        }
        System.out.println(triangle);
        System.out.println("Площадь: " + triangle.square());
    }
    // ================= 7. POLYLINE =================
    private static void taskPolyline(Scanner scanner) {
        int mode = getMode(scanner);

        if (mode == 3) return;
        Polyline polyline = new Polyline();
        if (mode == 1) {
            polyline.addPoints(
                    new Point2D(0, 0),
                    new Point2D(3, 0),
                    new Point2D(3, 4)
            );
        }
        else {
            int count = readInt(
                    scanner, "Количество точек (минимум 2): ", 2, 1000
            );
            for (int i = 0; i < count; i++) {
                Point2D point = readPoint(
                        scanner, "Точка " + (i + 1)
                );
                polyline.addPoints(point);
            }
        }
        System.out.println(polyline);
        System.out.println("Длина: " + polyline.length());
        System.out.println("Точки: " + polyline.getPoints());
    }
    private static Point2D readPoint(Scanner scanner, String title) {
        System.out.println(title + ":");
        double x = readDouble(scanner, "X: ");
        double y = readDouble(scanner, "Y: ");
        return new Point2D(x, y);
    }
    // ================= 8. PHONE DIRECTORY =================
    private static void taskPhoneDirectory(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        PhoneDirectory directory = new PhoneDirectory();
        if (mode == 1) {
            directory.addContact("89003337788", "Вася");
            directory.addContact("89005556677", "Петя");
            directory.addContact("89001112233", "Маша");
            System.out.println(directory);
            System.out.println("Телефон Пети: " + directory.getPhone("Петя"));
            System.out.println("Количество контактов: " + directory.size());
            System.out.println("Имена на букву М: " + String.join(", ", directory.getNamesStartingWith("М")));
            return;
        }
        while (true) {
            System.out.println("\n======= ТЕЛЕФОННЫЙ СПРАВОЧНИК =======");
            System.out.println("1. Добавить контакт");
            System.out.println("2. Найти телефон по имени");
            System.out.println("3. Удалить контакт");
            System.out.println("4. Проверить наличие имени");
            System.out.println("5. Проверить наличие телефона");
            System.out.println("6. Показать все контакты");
            System.out.println("7. Показать все телефоны");
            System.out.println("8. Показать все имена");
            System.out.println("9. Получить все пары");
            System.out.println("10. Найти имена по началу строки");
            System.out.println("11. Количество контактов");
            System.out.println("0. Назад");
            int action = readInt(scanner, "Выберите действие: ", 0, 11);
            if (action == 0) break;
            switch (action) {
                case 1 -> {
                    String name = readString(scanner, "Имя: ");
                    String phone = readString(scanner, "Телефон: ");
                    try {
                        String oldPhone = directory.addContact(phone, name);
                        if (oldPhone != null) {
                            System.out.println("Номер заменен. Старый номер: " + oldPhone);
                        } else {
                            System.out.println("Контакт добавлен.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                }
                case 2 -> {
                    String name = readString(scanner, "Введите имя: ");
                    String phone = directory.getPhone(name);
                    if (phone == null) {
                        System.out.println("Контакт не найден.");
                    } else {
                        System.out.println("Телефон: " + phone);
                    }
                }
                case 3 -> {
                    String name = readString(scanner, "Имя для удаления: ");
                    String removed = directory.removeContact(name);
                    if (removed == null) {
                        System.out.println("Контакт не найден.");
                    }
                    else {
                        System.out.println(
                                "Контакт удален. Телефон: " + removed
                        );
                    }
                }
                case 4 -> {
                    String name = readString(scanner, "Введите имя: ");
                    System.out.println(directory.containsName(name) ? "Такое имя есть." : "Такого имени нет."
                    );
                }
                case 5 -> {
                    String phone = readString(scanner, "Введите телефон: ");
                    System.out.println(directory.containsPhone(phone) ? "Такой телефон есть." : "Такого телефона нет.");
                }
                case 6 -> System.out.println(directory);
                case 7 -> {
                    System.out.println("Все телефоны:");
                    for (String phone : directory.getAllPhones()) {
                        System.out.println(phone);
                    }
                }
                case 8 -> {
                    System.out.println("Все имена:");
                    for (String name : directory.getAllNames()) {
                        System.out.println(name);
                    }
                }
                case 9 -> {
                    System.out.println("Все пары:");
                    for (String pair : directory.getAllPairs()) {
                        System.out.println(pair);
                    }
                }
                case 10 -> {
                    String prefix = readString(scanner, "Введите начало имени: ");
                    String[] names = directory.getNamesStartingWith(prefix);
                    if (names.length == 0) {
                        System.out.println("Совпадений нет.");
                    } else {
                        for (String name : names) {
                            System.out.println(name);
                        }
                    }
                }
                case 11 -> System.out.println("Количество контактов: " + directory.size()
                );
            }
        }
    }
    // ================= 9. STUDENT =================
    private static void taskStudent(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        if (mode == 1) {
            range_grades student = new range_grades("Иван");
            student.addGrade(5);
            student.addGrade(4);
            student.addGrade(3);
            System.out.println(student);
            System.out.println("Средняя оценка: " + student.getAverageGrade());
            System.out.println("Проверка неправильной оценки:");
            try {
                student.addGrade(6);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        } else {
            String name = readString(scanner, "Имя студента: ");
            range_grades student = new range_grades(name);
            int count = readInt(scanner, "Количество оценок: ", 0, 1000);
            for (int i = 0; i < count; i++) {
                while (true) {
                    int grade = readInt(scanner, "Оценка " + (i + 1) + " (2-5): ", 2, 5);
                    try {
                        student.addGrade(grade);
                        break;
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }
            System.out.println(student);
            System.out.println("Средняя оценка: " + student.getAverageGrade());
            System.out.println("Отличник: " + student.isExcellent());
            System.out.println("Список оценок: " + student.getGrades());
        }
    }
    // ================= 10. EQUALS И CLONE =================
    private static void taskEquals(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        Point2D_equals p1;
        Point2D_equals p2;
        if (mode == 1) {
            p1 = new Point2D_equals(3, 4);
            p2 = new Point2D_equals(3, 4);
        }
        else {
            System.out.println("Первая точка:");
            double x1 = readDouble(scanner, "X: ");
            double y1 = readDouble(scanner, "Y: ");
            System.out.println("Вторая точка:");
            double x2 = readDouble(scanner, "X: ");
            double y2 = readDouble(scanner, "Y: ");
            p1 = new Point2D_equals(x1, y1);
            p2 = new Point2D_equals(x2, y2);
        }
        System.out.println("Точка 1: " + p1);
        System.out.println("Точка 2: " + p2);
        System.out.println("Равны по состоянию: " + p1.equals(p2));
        Point2D_equals copy = p1.clone();
        System.out.println("\nКлонирование:");
        System.out.println("Копия: " + copy);
        System.out.println("Равны по состоянию: " + p1.equals(copy));
        System.out.println("Это разные объекты: " + (p1 != copy));
    }
    // ================= 11. AREA CALCULATOR =================
    private static void taskAreaCalculator(Scanner scanner) {
        int mode = getMode(scanner);
        if (mode == 3) return;
        List<Figure> figures = new ArrayList<>();
        if (mode == 1) {
            figures.add(new Circle(new Point2D(0, 0), 5));
            figures.add(new Circle(new Point2D(3, 3), 2));
            figures.add(new Square(0, 0, 10));
            figures.add(new Square(2, 2, 4));
            figures.add(new Rectangle(new Point2D(0, 0), 4, 6));
            figures.add(new Triangle(new Point2D(0, 0), new Point2D(3, 0), new Point2D(0, 4)));
        } else {
            int count = readInt(scanner, "Количество фигур: ", 0, 1000);
            int added = 0;
            while (added < count) {
                System.out.println("\nФигура №" + (added + 1));
                System.out.println("1. Круг");
                System.out.println("2. Квадрат");
                System.out.println("3. Прямоугольник");
                System.out.println("4. Треугольник");
                int type = readInt(scanner, "Выберите тип: ", 1, 4);
                try {
                    switch (type) {
                        case 1 -> {
                            double x = readDouble(scanner, "Центр X: ");
                            double y = readDouble(scanner, "Центр Y: ");
                            double r = readDouble(scanner, "Радиус: ");
                            figures.add(
                                    new Circle(new Point2D(x, y), r)
                            );
                        }
                        case 2 -> {
                            double x = readDouble(scanner, "Угол X: ");
                            double y = readDouble(scanner, "Угол Y: ");
                            double side = readDouble(scanner, "Сторона: ");
                            figures.add(new Square(x, y, side));
                        }
                        case 3 -> {
                            double x = readDouble(scanner, "Угол X: ");
                            double y = readDouble(scanner, "Угол Y: ");
                            double w = readDouble(scanner, "Ширина: ");
                            double h = readDouble(scanner, "Высота: ");

                            figures.add(new Rectangle(new Point2D(x, y), w, h));
                        }
                        case 4 -> {
                            Point2D p1 = readPoint(scanner, "Точка 1");
                            Point2D p2 = readPoint(scanner, "Точка 2");
                            Point2D p3 = readPoint(scanner, "Точка 3");
                            figures.add(new Triangle(p1, p2, p3));
                        }
                    }
                    added++;
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                    System.out.println("Попробуйте добавить фигуру заново.");
                }
            }
        }
        System.out.println("\n======= СПИСОК ФИГУР =======");
        for (Figure figure : figures) {System.out.printf("%s | Площадь: %.2f%n", figure, figure.square());
        }
        double total = AreaCalculator.totalArea(figures);
        System.out.printf("%nОБЩАЯ ПЛОЩАДЬ: %.2f%n", total);
    }
}
