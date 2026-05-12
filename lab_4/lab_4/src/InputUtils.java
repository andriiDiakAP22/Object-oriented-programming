import java.util.Scanner;

public class InputUtils {

    // Метод для безпечного вводу дробових чисел (double)
    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Очищення буфера після зчитування числа
                return value;
            } else {
                System.out.println("Помилка: Введено не дійсне число! (Використовуйте кому для дробів). Спробуйте ще раз.");
                scanner.next(); // Пропускаємо неправильний ввід
            }
        }
    }

    // Метод для безпечного вводу цілих чисел (int)
    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt(); 
                scanner.nextLine(); // Очищення буфера
                return value;
            } else {
                System.out.println("Помилка: Введіть ЦІЛЕ число (без літер чи крапок)!");
                scanner.next(); // Пропускаємо неправильний ввід
            }
        }
    }
}