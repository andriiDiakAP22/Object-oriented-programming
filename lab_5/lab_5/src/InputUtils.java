import java.util.Scanner;

public class InputUtils {
    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine(); 
                return value;
            } else {
                System.out.println("Помилка: Введено не дійсне число! Спробуйте ще раз.");
                scanner.next(); 
            }
        }
    }
}