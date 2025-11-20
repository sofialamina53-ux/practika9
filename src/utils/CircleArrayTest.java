package utils;

import models.Circle;
import services.CircleService;

/**
 * Утилитарный класс для тестирования функциональности Circle
 */
public class CircleArrayTest {

    public static void main(String[] args) {
        // Тест 1: Основной сценарий
        testBasicScenario();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Тест 2: Расширенный сценарий
        testExtendedScenario();
    }

    private static void testBasicScenario() {
        System.out.println("ТЕСТ 1: Основной сценарий");

        // Создаем массив из 5 кругов
        Circle[] circles = createCircleArray();

        // Выводим информацию о всех кругах
        CircleService.printAllCircles(circles);

        // Находим круг с максимальной площадью
        Circle maxAreaCircle = CircleService.findCircleWithMaxArea(circles);
        System.out.println("\nКруг с максимальной площадью:");
        System.out.println(maxAreaCircle);
        System.out.printf("Площадь: %.2f\n", maxAreaCircle.getArea());
    }

    private static void testExtendedScenario() {
        System.out.println("ТЕСТ 2: Расширенный сценарий");

        // Создаем массив из 7 кругов
        Circle[] circles = {
                new Circle(2.5),
                new Circle(4.0),
                new Circle(1.8),
                new Circle(6.2),
                new Circle(3.1),
                new Circle(5.7),
                new Circle(2.9)
        };

        // Выводим информацию о всех кругах
        CircleService.printAllCircles(circles);

        // Находим круг с максимальной площадью
        Circle maxCircle = CircleService.findCircleWithMaxArea(circles);
        System.out.println("\n🔺 Круг с МАКСИМАЛЬНОЙ площадью:");
        System.out.printf("Радиус: %.2f, Площадь: %.2f\n",
                maxCircle.getRadius(), maxCircle.getArea());

        // Находим круг с минимальной площадью
        Circle minCircle = CircleService.findCircleWithMinArea(circles);
        System.out.println("\n🔻 Круг с МИНИМАЛЬНОЙ площадью:");
        System.out.printf("Радиус: %.2f, Площадь: %.2f\n",
                minCircle.getRadius(), minCircle.getArea());

        // Вычисляем среднюю площадь
        double averageArea = CircleService.calculateAverageArea(circles);
        System.out.printf("\n📊 Средняя площадь всех кругов: %.2f\n", averageArea);

        // Сравниваем максимальный круг с минимальным
        double areaDifference = maxCircle.getArea() - minCircle.getArea();
        System.out.printf("📈 Разница площадей: %.2f\n", areaDifference);
    }

    private static Circle[] createCircleArray() {
        return new Circle[] {
                new Circle(3.0),
                new Circle(5.5),
                new Circle(2.0),
                new Circle(7.2),
                new Circle(4.1)
        };
    }
}
