package org.example.Task3;

import java.util.Objects;

/**
 * Абстрактный базовый класс геометрической фигуры.
 * Демонстрирует инкапсуляцию (все поля private), абстракцию
 * и естественный порядок сортировки через интерфейс Comparable<Shape>.
 *
 * Критерий сравнения (Comparable<Shape>):
 * 1. По возрастанию площади (area()).
 * 2. При равной площади — по возрастанию периметра (perimeter()).
 * 3. При равном периметре — по названию фигуры (name).
 *
 * Формулы:
 * Круг:          S = 3.14 * r * r,  P = 2 * 3.14 * r
 * Прямоугольник: S = a * b,         P = 2 * (a + b)
 */
public abstract class Shape implements Comparable<Shape> {

    private String name;       // название фигуры
    private String formula;    // формула площади

    public Shape(String name, String formula) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название фигуры не может быть пустым");
        }
        if (formula == null || formula.isBlank()) {
            throw new IllegalArgumentException("Формула не может быть пустой");
        }
        this.name = name;
        this.formula = formula;
    }

    // Геттеры и сеттеры (инкапсуляция)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название фигуры не может быть пустым");
        }
        this.name = name;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        if (formula == null || formula.isBlank()) {
            throw new IllegalArgumentException("Формула не может быть пустой");
        }
        this.formula = formula;
    }

    // Абстрактные методы для переопределения в наследниках
    public abstract double area();
    public abstract double perimeter();

    /**
     * Общий метод. В наследниках переопределяется и добавляет свои данные.
     */
    public String getDescription() {
        return name + " (формула: " + formula + ")";
    }

    /**
     * Естественный порядок сравнения фигур для стандартной сортировки Java.
     * Сравнение выполняется по возрастанию площади; при равенстве площадей —
     * по возрастанию периметра, затем по названию фигуры.
     */
    @Override
    public int compareTo(Shape other) {
        Objects.requireNonNull(other, "Фигура для сравнения не может быть null");
        int areaCompare = Double.compare(this.area(), other.area());
        if (areaCompare != 0) {
            return areaCompare;
        }
        int perimeterCompare = Double.compare(this.perimeter(), other.perimeter());
        if (perimeterCompare != 0) {
            return perimeterCompare;
        }
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', formula='" + formula + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shape shape = (Shape) o;
        return Objects.equals(name, shape.name) && Objects.equals(formula, shape.formula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, formula);
    }
}