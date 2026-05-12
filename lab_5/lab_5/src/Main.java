import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== ЛАБОРАТОРНА РОБОТА №5 ===");

        // --- Завдання 1 (Варіант 7): Площа кола ---
        System.out.println("\n--- ЗАВДАННЯ 1: Площа кола ---");
        double radius = InputUtils.readDouble(scanner, "Введіть радіус кола: ");
        Circle circle = new Circle(radius);
        double area = circle.calculateArea();
        System.out.printf("Площа кола з радіусом %.2f дорівнює: %.4f\n", radius, area);

        // --- Завдання 2: Найменше число ---
        System.out.println("\n--- ЗАВДАННЯ 2: Найменше з трьох чисел ---");
        NumberAnalyzer analyzer = new NumberAnalyzer();
        double num1 = InputUtils.readDouble(scanner, "Введіть перше число: ");
        double num2 = InputUtils.readDouble(scanner, "Введіть друге число: ");
        double num3 = InputUtils.readDouble(scanner, "Введіть третє число: ");
        // Метод сам виведе результат у консоль і поверне його нам
        double minimum = analyzer.findAndPrintMinimum(num1, num2, num3);
        System.out.println("(Повернене значення з методу збережено у змінну: " + minimum + ")");

        // --- Завдання 3 та 4: Робота з масивами ---
        System.out.println("\n--- ЗАВДАННЯ 3 та 4: Вивід масиву та пошук максимуму ---");
        int[] testArray = {15, -4, 88, 42, 0, 7, 99, 13};
        
        ArrayHandler arrayHandler = new ArrayHandler(testArray);
        
        // Завдання 3: Виводимо масив
        arrayHandler.printArray();
        
        // Завдання 4: Повертаємо найбільше число
        int maxNumber = arrayHandler.findMaxNumber();
        System.out.println("Найбільше число в переданому масиві: " + maxNumber);

        scanner.close();
    }
}