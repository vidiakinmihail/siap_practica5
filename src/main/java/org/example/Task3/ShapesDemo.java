package org.example.Task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * Практическая работа №5 (продолжение проекта геометрического калькулятора).
 * Демонстрирует:
 * - абстрактный базовый класс Shape и двух конкретных наследников Circle и Rectangle;
 * - обработку объектов через общий абстрактный тип (ссылка Shape и список List<Shape>);
 * - стандартную сортировку объектов Java через интерфейс Comparable<Shape>.
 */
public class ShapesDemo {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Shape> userShapes = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt();
            switch (choice) {
                case 1 -> performCircleCalculation();
                case 2 -> performRectangleCalculation();
                case 3 -> showAndSortUserShapes();
                case 4 -> demonstratePolymorphismAndSorting();
                case 5 -> printAboutProgram();
                case 6 -> printAboutDeveloper();
                case 7 -> {
                    System.out.println("Выход из программы. До свидания!");
                    running = false;
                }
                default -> System.out.println("Ошибка: такого пункта меню нет. Попробуйте снова.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("        ГЛАВНОЕ МЕНЮ ПРОГРАММЫ");
        System.out.println("========================================");
        System.out.println("1. Выполнить расчёт для круга");
        System.out.println("2. Выполнить расчёт для прямоугольника");
        System.out.println("3. Показать и отсортировать добавленные фигуры");
        System.out.println("4. Демонстрация полиморфизма и сортировки (Shape, Comparable)");
        System.out.println("5. Информация о программе");
        System.out.println("6. Информация о разработчике");
        System.out.println("7. Выход");
        System.out.println("========================================");
    }

    static void performCircleCalculation() {
        System.out.println("\n--- Расчёт параметров круга: S = 3.14 * r * r ---");
        Double r = readDouble("Введите радиус (r > 0), или 'exit' для отмены: ");
        if (r == null) {
            System.out.println("Расчёт отменён.");
            return;
        }

        try {
            // Ссылка абстрактного типа Shape хранит объект конкретного наследника Circle
            Shape shape = new Circle(r);
            outputResult(shape);
            userShapes.add(shape);
            System.out.println("Фигура добавлена в список (всего фигур: " + userShapes.size() + ").");
        } catch (IllegalArgumentException e) {
            System.out.println("Расчёт отменён: " + e.getMessage());
        }
    }

    static void performRectangleCalculation() {
        System.out.println("\n--- Расчёт параметров прямоугольника: S = a * b ---");
        Double a = readDouble("Введите сторону a (a > 0), или 'exit' для отмены: ");
        if (a == null) {
            System.out.println("Расчёт отменён.");
            return;
        }

        Double b = readDouble("Введите сторону b (b > 0), или 'exit' для отмены: ");
        if (b == null) {
            System.out.println("Расчёт отменён.");
            return;
        }

        try {
            // Ссылка абстрактного типа Shape хранит объект конкретного наследника Rectangle
            Shape shape = new Rectangle(a, b);
            outputResult(shape);
            userShapes.add(shape);
            System.out.println("Фигура добавлена в список (всего фигур: " + userShapes.size() + ").");
        } catch (IllegalArgumentException e) {
            System.out.println("Расчёт отменён: " + e.getMessage());
        }
    }

    /**
     * Общий метод вывода результата для любой фигуры через абстрактный тип Shape.
     */
    static void outputResult(Shape shape) {
        System.out.println(shape.getDescription());
        System.out.printf("Площадь  = %.2f%n", shape.area());
        System.out.printf("Периметр = %.2f%n", shape.perimeter());
        System.out.println("toString = " + shape);
    }

    /**
     * Показывает добавленные пользователем фигуры и сортирует их через Collections.sort().
     */
    static void showAndSortUserShapes() {
        if (userShapes.isEmpty()) {
            System.out.println("\nСписок добавленных фигур пуст.");
            System.out.println("Добавьте фигуры через пункты 1–2 или запустите готовую демонстрацию (пункт 4).");
            return;
        }

        System.out.println("\n=== Добавленные фигуры ДО сортировки ===");
        printShapes(userShapes);

        List<Shape> sorted = new ArrayList<>(userShapes);
        Collections.sort(sorted);

        System.out.println("\n=== Добавленные фигуры ПОСЛЕ Collections.sort() ===");
        System.out.println("(по возрастанию площади, при равенстве — по периметру и названию)");
        printShapes(sorted);
        printSummary(sorted);
    }

    /**
     * Демонстрация иерархии Shape -> Circle, Rectangle, обработки через общий тип List<Shape>,
     * стандартной сортировки с помощью Comparable<Shape>, а также toString(), equals() и hashCode().
     */
    static void demonstratePolymorphismAndSorting() {
        // 1. Ссылки абстрактного типа Shape (создать new Shape(...) напрямую нельзя)
        Shape largeCircle = new Circle(5);       // S = 78.50, P = 31.40
        Shape rectWide = new Rectangle(3, 8);    // S = 24.00, P = 22.00
        Shape smallCircle = new Circle(1.5);     // S = 7.07,  P = 9.42
        Shape rectCompact = new Rectangle(4, 6); // S = 24.00, P = 20.00 (площадь равна rectWide, периметр меньше)
        Shape mediumCircle = new Circle(3);      // S = 28.26, P = 18.84

        // 2. Список общего абстрактного типа List<Shape> с объектами разных наследников
        List<Shape> shapes = new ArrayList<>();
        shapes.add(largeCircle);
        shapes.add(rectWide);
        shapes.add(smallCircle);
        shapes.add(rectCompact);
        shapes.add(mediumCircle);

        // 3. Обработка списка через общий тип ДО сортировки
        System.out.println("\n=== Список фигур (List<Shape>) ДО сортировки ===");
        printShapes(shapes);

        // 4. Сортировка стандартными средствами Java — работает благодаря Comparable<Shape>
        Collections.sort(shapes);

        // 5. Вывод списка ПОСЛЕ сортировки
        System.out.println("\n=== Список фигур ПОСЛЕ Collections.sort(shapes) ===");
        System.out.println("(по возрастанию площади; при равной площади — по возрастанию периметра)");
        printShapes(shapes);

        // 6. Полиморфная агрегация и стандартные Collections.min / Collections.max (тоже используют Comparable)
        printSummary(shapes);

        // 7. Демонстрация toString(), equals() и hashCode()
        System.out.println("\n=== toString(), equals() и hashCode() ===");
        Shape circleCopy = new Circle(5);
        System.out.println("largeCircle                 = " + largeCircle);
        System.out.println("largeCircle.equals(copy)    = " + largeCircle.equals(circleCopy));
        System.out.println("hashCode largeCircle        = " + largeCircle.hashCode());
        System.out.println("hashCode circleCopy         = " + circleCopy.hashCode());
        System.out.println("largeCircle.equals(rect1)   = " + largeCircle.equals(rectWide)
                + "  // разные типы -> false");
    }

    /**
     * Общий метод обработки списка фигур через абстрактный тип Shape.
     */
    static void printShapes(List<Shape> shapes) {
        int index = 1;
        for (Shape shape : shapes) {
            System.out.printf("%d. %s%n", index++, shape.getDescription());
            System.out.printf("   площадь = %.2f | периметр = %.2f%n", shape.area(), shape.perimeter());
        }
    }

    /**
     * Сводка по списку фигур: суммарная площадь, минимальная и максимальная фигуры.
     */
    static void printSummary(List<Shape> shapes) {
        double totalArea = 0.0;
        double totalPerimeter = 0.0;
        for (Shape shape : shapes) {
            totalArea += shape.area();
            totalPerimeter += shape.perimeter();
        }
        Shape minShape = Collections.min(shapes);
        Shape maxShape = Collections.max(shapes);

        System.out.println("\n=== Итоги по списку фигур ===");
        System.out.printf("Всего фигур: %d | Суммарная площадь: %.2f | Суммарный периметр: %.2f%n",
                shapes.size(), totalArea, totalPerimeter);
        System.out.printf("Наименьшая фигура: %s (S = %.2f)%n", minShape.getDescription(), minShape.area());
        System.out.printf("Наибольшая фигура: %s (S = %.2f)%n", maxShape.getDescription(), maxShape.area());
    }

    static int readInt() {
        while (true) {
            System.out.print("Выберите пункт меню: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                return 7;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число (или 'exit' для выхода).");
            }
        }
    }

    static Double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введено не число. Попробуйте снова.");
            }
        }
    }

    static void printAboutProgram() {
        System.out.println("\n--- О программе ---");
        System.out.println("Название: Калькулятор геометрических фигур (ООП, практика №5)");
        System.out.println("Назначение: расчёт площади и периметра круга (S = 3.14 * r * r) и прямоугольника (S = a * b)");
        System.out.println("            с использованием абстрактного класса Shape, наследников Circle и Rectangle,");
        System.out.println("            обработки через общий тип List<Shape> и сортировки через Comparable<Shape>.");
    }

    static void printAboutDeveloper() {
        System.out.println("\n--- О разработчике ---");
        System.out.println("Студент: Видякин Михаил Александрович");
        System.out.println("Группа: РИ-250912");
        System.out.println("Учебное заведение: УрФУ");
    }
}
