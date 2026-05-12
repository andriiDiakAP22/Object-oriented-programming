import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Завдання 1 ---
        System.out.println("=== ЗАВДАННЯ 1 ===");
        PhrasePrinter phrasePrinter = new PhrasePrinter("Об'єктно-орієнтоване програмування - це круто!", 50);
        phrasePrinter.printUsingFor();
        phrasePrinter.printUsingWhile();

        // --- Завдання 2, 3, 4 ---
        System.out.println("\n=== ЗАВДАННЯ 2, 3, 4 ===");
        TimePrinter timePrinter = new TimePrinter(2, 59, 59);
         timePrinter.printHoursMinutesFor();
         //timePrinter.printHoursMinutesWhile();
         //timePrinter.printHoursMinutesSeconds();
        System.out.println("Методи виводу часу успішно ініціалізовано (вивід приховано).");

        // --- Завдання 5 (Варіант 7) ---
        System.out.println("\n=== ЗАВДАННЯ 5 ===");
        
        // ВИКОРИСТОВУЄМО БЕЗПЕЧНИЙ ВВІД ЧЕРЕЗ InputUtils
        double rangeMin = InputUtils.readDouble(scanner, "Введіть нижню границю діапазону для пошуку значень (наприклад, -5): ");
        double rangeMax = InputUtils.readDouble(scanner, "Введіть верхню границю діапазону для пошуку значень (наприклад, 5): ");

        MathFunction myFunc = new Variant7Function();
        // Проміжок [-1; 2], крок 0.2 (згідно варіанту 7)
        FunctionTabulator tabulator = new FunctionTabulator(myFunc, -1.0, 2.0, 0.2); 

        tabulator.tabulateUsingFor(rangeMin, rangeMax);
        tabulator.tabulateUsingWhile(rangeMin, rangeMax);

        scanner.close();
    }
}