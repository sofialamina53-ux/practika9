package models;

/**
 * Класс Circle представляет геометрическую фигуру круг
 */
public class Circle {
    private double radius;

    // Конструкторы
    public Circle() {
        this.radius = 1.0;
    }

    public Circle(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            throw new IllegalArgumentException("Радиус должен быть положительным");
        }
    }

    // Геттеры и сеттеры
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            throw new IllegalArgumentException("Радиус должен быть положительным");
        }
    }

    // Методы для вычислений
    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getDiameter() {
        return 2 * radius;
    }

    @Override
    public String toString() {
        return String.format("Circle[radius=%.2f, area=%.2f, perimeter=%.2f]",
                radius, getArea(), getPerimeter());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Circle circle = (Circle) obj;
        return Math.abs(circle.radius - radius) < 0.001;
    }
}
