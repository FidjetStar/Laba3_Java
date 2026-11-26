package ru.riskov.main;

import ru.riskov.contacts.PhoneDirectory;
import ru.riskov.geometry.*;
import ru.riskov.students.range_grades;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Статические импорты для задания "Возведение в степень"
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {

    // Метод для задания с аргументами командной строки
    private static double power(String xStr, String yStr) {
        return pow(parseInt(xStr), parseInt(yStr));
    }

    public static void main(String[] args) {
        // 1. Проверка аргументов командной строки (если передали 2 числа)
        if (args.length == 2) {
            try {
                System.out.println("Результат возведения " + args[0] + " в степень " + args[1] + " = " + power(args[0], args[1]));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: аргументы должны быть числами!");
            }
            return; // Завершаем программу
        }

        // 2. Главное циклическое меню
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n================ ГЛАВНОЕ МЕНЮ ================");
            System.out.println("1. Point2D (Точка)");
            System.out.println("2. Point3D (3D Точка)");
            System.out.println("3. Circle (Круг)");
            System.out.println("4. Square (Квадрат)");
            System.out.println("5. Rectangle (Прямоугольник)");
            System.out.println("6. Triangle (Треугольник)");
            System.out.println("7. Polyline (Ломаная)");
            System.out.println("8. PhoneDirectory (Телефонный справочник)");
            System.out.println("9. range_grades (Студент)");
            System.out.println("10. Point2D_equals (Сравнение точек)");
            System.out.println("11. AreaCalculator (Общая площадь)");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": taskPoint2D(scanner); break;
                case "2": taskPoint3D(scanner); break;
                case "3": taskCircle(scanner); break;
                case "4": taskSquare(scanner); break;
                case "5": taskRectangle(scanner); break;
                case "6": taskTriangle(scanner); break;
                case "7": taskPolyline(scanner); break;
                case "8": taskPhoneDirectory(scanner); break;
                case "9": taskStudent(scanner); break;
                case "10": taskEquals(scanner); break;
                case "11": taskAreaCalculator(scanner); break;
                case "0":
                    System.out.println("Выход из программы.");
                    return;
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
    }

    // Вспомогательный метод для выбора режима (Авто или Ручной)
    private static boolean isManual(Scanner scanner) {
        System.out.print("\n1. Готовый пример\n2. Ручной ввод\nВыбор: ");
        return scanner.nextLine().trim().equals("2");
    }

    // ================= 1. POINT2D =================
    private static void taskPoint2D(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.print("Введите X: "); double x = Double.parseDouble(scanner.nextLine());
                System.out.print("Введите Y: "); double y = Double.parseDouble(scanner.nextLine());
                System.out.println("Результат: " + new Point2D(x, y));
            } catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            System.out.println("Пример: " + new Point2D(3.5, -2.0));
        }
    }

    // ================= 2. POINT3D =================
    private static void taskPoint3D(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.print("Введите X: "); double x = Double.parseDouble(scanner.nextLine());
                System.out.print("Введите Y: "); double y = Double.parseDouble(scanner.nextLine());
                System.out.print("Введите Z: "); double z = Double.parseDouble(scanner.nextLine());
                System.out.println("Результат: " + new Point3D(x, y, z));
            } catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            System.out.println("Пример: " + new Point3D(1, 2, 3));
        }
    }

    // ================= 3. CIRCLE =================
    private static void taskCircle(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.print("Центр X: "); double x = Double.parseDouble(scanner.nextLine());
                System.out.print("Центр Y: "); double y = Double.parseDouble(scanner.nextLine());
                System.out.print("Радиус: "); double r = Double.parseDouble(scanner.nextLine());
                Circle c = new Circle(new Point2D(x, y), r);
                System.out.println("Круг: " + c + " | Площадь: " + c.square());
            } catch (IllegalArgumentException e) { System.out.println("Ошибка: " + e.getMessage()); }
            catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            Circle c = new Circle(new Point2D(0, 0), 5);
            System.out.println("Пример: " + c + " | Площадь: " + c.square());
        }
    }

    // ================= 4. SQUARE =================
    private static void taskSquare(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.print("Угол X: "); double x = Double.parseDouble(scanner.nextLine());
                System.out.print("Угол Y: "); double y = Double.parseDouble(scanner.nextLine());
                System.out.print("Сторона: "); double side = Double.parseDouble(scanner.nextLine());
                Square s = new Square(x, y, side);
                System.out.println("Квадрат: " + s + " | Площадь: " + s.square());
            } catch (IllegalArgumentException e) { System.out.println("Ошибка: " + e.getMessage()); }
            catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            Square s = new Square(5, 3, 10);
            System.out.println("Пример: " + s + " | Площадь: " + s.square());
        }
    }

    // ================= 5. RECTANGLE =================
    private static void taskRectangle(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.print("Угол X: "); double x = Double.parseDouble(scanner.nextLine());
                System.out.print("Угол Y: "); double y = Double.parseDouble(scanner.nextLine());
                System.out.print("Ширина: "); double w = Double.parseDouble(scanner.nextLine());
                System.out.print("Высота: "); double h = Double.parseDouble(scanner.nextLine());
                Rectangle r = new Rectangle(new Point2D(x, y), w, h);
                System.out.println("Прямоугольник: " + r + " | Площадь: " + r.square());
            } catch (IllegalArgumentException e) { System.out.println("Ошибка: " + e.getMessage()); }
            catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            Rectangle r = new Rectangle(new Point2D(2, 2), 4, 6);
            System.out.println("Пример: " + r + " | Площадь: " + r.square());
        }
    }

    // ================= 6. TRIANGLE =================
    private static void taskTriangle(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.println("Введите координаты 3 точек:");
                System.out.print("X1: "); double x1 = Double.parseDouble(scanner.nextLine());
                System.out.print("Y1: "); double y1 = Double.parseDouble(scanner.nextLine());
                System.out.print("X2: "); double x2 = Double.parseDouble(scanner.nextLine());
                System.out.print("Y2: "); double y2 = Double.parseDouble(scanner.nextLine());
                System.out.print("X3: "); double x3 = Double.parseDouble(scanner.nextLine());
                System.out.print("Y3: "); double y3 = Double.parseDouble(scanner.nextLine());
                Triangle t = new Triangle(new Point2D(x1, y1), new Point2D(x2, y2), new Point2D(x3, y3));
                System.out.println("Треугольник: " + t + " | Площадь: " + t.square());
            } catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            Triangle t = new Triangle(new Point2D(0, 0), new Point2D(3, 0), new Point2D(0, 4));
            System.out.println("Пример: " + t + " | Площадь: " + t.square());
        }
    }

    // ================= 7. POLYLINE =================
    private static void taskPolyline(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.print("Сколько точек в ломаной? "); int count = Integer.parseInt(scanner.nextLine());
                Polyline poly = new Polyline();
                for (int i = 0; i < count; i++) {
                    System.out.print("Точка " + (i + 1) + " (X): "); double x = Double.parseDouble(scanner.nextLine());
                    System.out.print("Точка " + (i + 1) + " (Y): "); double y = Double.parseDouble(scanner.nextLine());
                    poly.addPoints(new Point2D(x, y));
                }
                System.out.println("Ломаная: " + poly + " | Длина: " + poly.length());
            } catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            Polyline poly = new Polyline(new Point2D(0, 0), new Point2D(3, 0), new Point2D(3, 4));
            System.out.println("Пример: " + poly + " | Длина: " + poly.length());
        }
    }

    // ================= 8. PHONE DIRECTORY =================
    private static void taskPhoneDirectory(Scanner scanner) {
        PhoneDirectory dir = new PhoneDirectory();
        if (isManual(scanner)) {
            while (true) {
                System.out.println("\n1. Добавить\n2. Найти\n3. Показать\n0. Назад");
                System.out.print("Выбор: ");
                String act = scanner.nextLine();
                if (act.equals("0")) break;
                if (act.equals("1")) {
                    System.out.print("Имя: "); String name = scanner.nextLine();
                    System.out.print("Телефон: "); String phone = scanner.nextLine();
                    String old = dir.addContact(phone, name);
                    if (old != null) System.out.println("Заменен! Старый номер: " + old);
                    else System.out.println("Добавлено.");
                } else if (act.equals("2")) {
                    System.out.print("Имя: "); System.out.println("Тел: " + dir.getPhone(scanner.nextLine()));
                } else if (act.equals("3")) {
                    System.out.println(dir);
                }
            }
        } else {
            dir.addContact("89003337788", "Вася");
            dir.addContact("89005556677", "Петя");
            System.out.println("Пример работы:\n" + dir);
            System.out.println("Поиск Пети: " + dir.getPhone("Петя"));
        }
    }

    // ================= 9. STUDENT =================
    private static void taskStudent(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.print("Имя студента: "); String name = scanner.nextLine();
                range_grades student = new range_grades(name);
                System.out.print("Сколько оценок добавить? "); int count = Integer.parseInt(scanner.nextLine());
                for (int i = 0; i < count; i++) {
                    System.out.print("Оценка " + (i + 1) + ": ");
                    student.addGrade(Integer.parseInt(scanner.nextLine()));
                }
                System.out.println(student);
                System.out.println("Средний балл: " + student.getAverageGrade());
                System.out.println("Отличник: " + student.isExcellent());
            } catch (IllegalArgumentException e) { System.out.println("Ошибка: " + e.getMessage()); }
            catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            range_grades student = new range_grades("Иван");
            try {
                student.addGrade(5); student.addGrade(4); student.addGrade(3);
                System.out.println("Пример: " + student);
                System.out.println("Средний балл: " + student.getAverageGrade());
                System.out.println("Пробуем добавить 6...");
                student.addGrade(6);
            } catch (RuntimeException e) {
                System.out.println("Поймали ошибку: " + e.getMessage());
            }
        }
    }

    // ================= 10. EQUALS =================
    private static void taskEquals(Scanner scanner) {
        if (isManual(scanner)) {
            try {
                System.out.println("Введите 1-ю точку:");
                System.out.print("X: "); double x1 = Double.parseDouble(scanner.nextLine());
                System.out.print("Y: "); double y1 = Double.parseDouble(scanner.nextLine());
                System.out.println("Введите 2-ю точку:");
                System.out.print("X: "); double x2 = Double.parseDouble(scanner.nextLine());
                System.out.print("Y: "); double y2 = Double.parseDouble(scanner.nextLine());

                Point2D_equals p1 = new Point2D_equals(x1, y1);
                Point2D_equals p2 = new Point2D_equals(x2, y2);
                System.out.println("Точка 1: " + p1 + ", Точка 2: " + p2);
                System.out.println("Они равны? " + p1.equals(p2));
            } catch (Exception e) { System.out.println("Ошибка ввода!"); }
        } else {
            Point2D_equals p1 = new Point2D_equals(3, 4);
            Point2D_equals p2 = new Point2D_equals(3, 4);
            System.out.println("Пример: p1=" + p1 + ", p2=" + p2);
            System.out.println("p1.equals(p2): " + p1.equals(p2));
        }
    }

    // ================= 11. AREA CALCULATOR =================
    private static void taskAreaCalculator(Scanner scanner) {
        List<Figure> figures = new ArrayList<>();

        if (isManual(scanner)) {
            try {
                System.out.print("Сколько фигур вы хотите добавить? ");
                int count = Integer.parseInt(scanner.nextLine());

                for (int i = 0; i < count; i++) {
                    System.out.println("\n--- Фигура №" + (i + 1) + " ---");
                    System.out.println("1. Круг\n2. Квадрат\n3. Прямоугольник\n4. Треугольник");
                    System.out.print("Выберите тип: ");
                    String type = scanner.nextLine();

                    if (type.equals("1")) {
                        System.out.print("Центр X: "); double cx = Double.parseDouble(scanner.nextLine());
                        System.out.print("Центр Y: "); double cy = Double.parseDouble(scanner.nextLine());
                        System.out.print("Радиус: "); double r = Double.parseDouble(scanner.nextLine());
                        figures.add(new Circle(new Point2D(cx, cy), r));
                    } else if (type.equals("2")) {
                        System.out.print("Угол X: "); double sx = Double.parseDouble(scanner.nextLine());
                        System.out.print("Угол Y: "); double sy = Double.parseDouble(scanner.nextLine());
                        System.out.print("Сторона: "); double side = Double.parseDouble(scanner.nextLine());
                        figures.add(new Square(sx, sy, side));
                    } else if (type.equals("3")) {
                        System.out.print("Угол X: "); double rx = Double.parseDouble(scanner.nextLine());
                        System.out.print("Угол Y: "); double ry = Double.parseDouble(scanner.nextLine());
                        System.out.print("Ширина: "); double w = Double.parseDouble(scanner.nextLine());
                        System.out.print("Высота: "); double h = Double.parseDouble(scanner.nextLine());
                        figures.add(new Rectangle(new Point2D(rx, ry), w, h));
                    } else if (type.equals("4")) {
                        System.out.print("X1: "); double x1 = Double.parseDouble(scanner.nextLine());
                        System.out.print("Y1: "); double y1 = Double.parseDouble(scanner.nextLine());
                        System.out.print("X2: "); double x2 = Double.parseDouble(scanner.nextLine());
                        System.out.print("Y2: "); double y2 = Double.parseDouble(scanner.nextLine());
                        System.out.print("X3: "); double x3 = Double.parseDouble(scanner.nextLine());
                        System.out.print("Y3: "); double y3 = Double.parseDouble(scanner.nextLine());
                        figures.add(new Triangle(new Point2D(x1, y1), new Point2D(x2, y2), new Point2D(x3, y3)));
                    } else {
                        System.out.println("Неверный тип. Пропущено.");
                        i--; // Даем попытку заново
                    }
                }
            } catch (Exception e) {
                System.out.println("Ошибка ввода! Возврат в меню.");
                return;
            }
        } else {
            // Готовый пример
            figures.add(new Circle(new Point2D(0, 0), 5));
            figures.add(new Square(0, 0, 10));
            figures.add(new Rectangle(new Point2D(0, 0), 4, 6));
        }

        System.out.println("\n--- ИТОГОВЫЙ СПИСОК ФИГУР ---");
        for (Figure f : figures) {
            System.out.printf("%s -> Площадь: %.2f\n", f, f.square());
        }

        // Вызов AreaCalculator из пакета main
        double total = AreaCalculator.totalArea(figures);
        System.out.printf("\nОБЩАЯ ПЛОЩАДЬ ВСЕХ ФИГУР: %.2f\n", total);
    }
}