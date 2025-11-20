package services;

import models.Circle;

/**
 * Сервисный класс для операций с кругами
 */
public class CircleService {

    /**
     * Находит круг с максимальной площадью в массиве
     */
    public static Circle findCircleWithMaxArea(Circle[] circles) {
        if (circles == null || circles.length == 0) {
            return null;
        }

        Circle maxCircle = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() > maxCircle.getArea()) {
                maxCircle = circles[i];
            }
        }
        return maxCircle;
    }

    /**
     * Находит круг с минимальной площадью в массиве
     */
    public static Circle findCircleWithMinArea(Circle[] circles) {
        if (circles == null || circles.length == 0) {
            return null;
        }

        Circle minCircle = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() < minCircle.getArea()) {
                minCircle = circles[i];
            }
        }
        return minCircle;
    }

    /**
     * Вычисляет среднюю площадь всех кругов в массиве
     */
    public static double calculateAverageArea(Circle[] circles) {
        if (circles == null || circles.length == 0) {
            return 0;
        }

        double totalArea = 0;
        for (Circle circle : circles) {
            totalArea += circle.getArea();
        }
        return totalArea / circles.length;
    }

    /**
     * Выводит информацию о всех кругах в массиве
     */
    public static void printAllCircles(Circle[] circles) {
        System.out.println("Информация о всех кругах:");
        for (int i = 0; i < circles.length; i++) {
            System.out.println((i + 1) + ". " + circles[i]);
        }
    }
}
