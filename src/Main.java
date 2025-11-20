
import models.Circle;
import services.CircleService;

/**
 * Главный класс приложения
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== ПРОГРАММА ДЛЯ РАБОТЫ С КРУГАМИ ===\n");

        // Создаем массив кругов
        Circle[] circles = createCircles();

        // Демонстрируем функциональность
        demonstrateCircleFunctionality(circles);
    }

    private static Circle[] createCircles() {
        return new Circle[] {
                new Circle(2.0),
                new Circle(4.5),
                new Circle(3.2),
                new Circle(6.1),
                new Circle(1.5),
                new Circle(5.0)
        };
    }

    private static void demonstrateCircleFunctionality(Circle[] circles) {
        // Выводим все круги
        CircleService.printAllCircles(circles);

        // Анализируем круги
        analyzeCircles(circles);

        // Демонстрация отдельных операций
        demonstrateIndividualOperations(circles);
    }

    private static void analyzeCircles(Circle[] circles) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("АНАЛИЗ КРУГОВ:");
        System.out.println("=".repeat(40));

        Circle maxCircle = CircleService.findCircleWithMaxArea(circles);
        Circle minCircle = CircleService.findCircleWithMinArea(circles);
        double averageArea = CircleService.calculateAverageArea(circles);

        System.out.printf("Самый большой круг: радиус=%.1f, площадь=%.2f\n",
                maxCircle.getRadius(), maxCircle.getArea());
        System.out.printf("Самый маленький круг: радиус=%.1f, площадь=%.2f\n",
                minCircle.getRadius(), minCircle.getArea());
        System.out.printf("Средняя площадь: %.2f\n", averageArea);
    }

    private static void demonstrateIndividualOperations(Circle[] circles) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("ДОПОЛНИТЕЛЬНЫЕ ОПЕРАЦИИ:");
        System.out.println("=".repeat(40));

        // Создаем отдельный круг для демонстрации
        Circle testCircle = new Circle(3.0);
        System.out.println("Тестовый круг: " + testCircle);
        System.out.printf("Диаметр: %.2f\n", testCircle.getDiameter());
        System.out.printf("Периметр: %.2f\n", testCircle.getPerimeter());
    }
}
