import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Налаштування кодування для коректного відображення української мови
        
        Charset consoleCharset = Charset.defaultCharset();
        Scanner scanner = new Scanner(System.in, consoleCharset);

        // --- Завдання 1 ---
        System.out.println("===  1: Квадратне рівняння ===");
        System.out.println("Вводьте коефіцієнти по одному:");
        double a = InputUtils.readDouble(scanner, "Введіть коефіцієнт a: ");
        double b = InputUtils.readDouble(scanner, "Введіть коефіцієнт b: ");
        double c = InputUtils.readDouble(scanner, "Введіть коефіцієнт c: ");
        QuadraticEquation equation = new QuadraticEquation(a, b, c);
        System.out.println("Результат: " + equation.solve());

        // --- Завдання 2 ---
        System.out.println("\n=== Завдання 2: Квадрант точки ===");
        double xPoint = InputUtils.readDouble(scanner, "Введіть координату x: ");
        double yPoint = InputUtils.readDouble(scanner, "Введіть координату y: ");
        Point point = new Point(xPoint, yPoint);
        System.out.println("Результат: Точка знаходиться у " + point.getQuadrant());

        // --- Завдання 3 ---
        System.out.println("\n=== Завдання 3: Аналіз числа ===");
        int num = InputUtils.readInt(scanner, "Введіть ціле число: ");
        NumberAnalyzer analyzer = new NumberAnalyzer(num);
        System.out.println("Результат: " + analyzer.analyzeDetails());

        // --- Завдання 4.1 ---
        System.out.println("\n=== Завдання 4.1 (Варіант 7): Обчислення функції f(x) ===");
        double xFunc = InputUtils.readDouble(scanner, "Введіть значення x: ");
        PiecewiseFunction function = new PiecewiseFunction();
        System.out.printf("Результат: f(%.2f) = %.4f\n", xFunc, function.calculate(xFunc));

        // --- Завдання 4.2 ---
        System.out.println("\n=== Завдання 4.2 (Варіант 7): Текстове меню ===");
        System.out.println("1 - Обчислити добуток двох чисел");
        System.out.println("2 - Обчислити суму двох чисел");
        System.out.println("3 - Обчислити різницю двох чисел");

        int choice = InputUtils.readInt(scanner, "Оберіть пункт меню (1-3): ");
        double num1 = InputUtils.readDouble(scanner, "Введіть перше число: ");
        double num2 = InputUtils.readDouble(scanner, "Введіть друге число: ");

        Calculator calc = new Calculator();

        switch (choice) {
            case 1:
                System.out.printf("Добуток: %.2f\n", calc.multiply(num1, num2));
                break;
            case 2:
                System.out.printf("Сума: %.2f\n", calc.add(num1, num2));
                break;
            case 3:
                System.out.printf("Різниця: %.2f\n", calc.subtract(num1, num2));
                break;
            default:
                System.out.println("Помилка: Невірний пункт меню.");
                break;
        }

        scanner.close();
    }
}
