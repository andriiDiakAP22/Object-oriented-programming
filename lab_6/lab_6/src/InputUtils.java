import java.util.Scanner;

public class InputUtils {
    
    // Новий метод для перевірки ПІБ
    public static String readFullName(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            // Регулярний вираз: 
            // ^[a-zA-Zа-яА-ЯіїєґІЇЄҐ']+ — перше слово (тільки літери)
            // \s+ — один або більше пробілів
            // [a-zA-Zа-яА-ЯіїєґІЇЄҐ']+$ — друге слово (тільки літери)
            if (input.matches("^[a-zA-Zа-яА-ЯіїєґІЇЄҐ']+\\s+[a-zA-Zа-яА-ЯіїєґІЇЄҐ']+$")) {
                return input;
            } else {
                System.out.println("Помилка: Введіть рівно 2 слова (Прізвище Ім'я) без цифр!");
            }
        }
    }

    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("Помилка: Введіть ціле число!");
                scanner.next();
            }
        }
    }

    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("Помилка: Введіть число (для дробів використовуйте кому)!");
                scanner.next();
            }
        }
    }

    public static boolean readBoolean(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt + " (так/ні): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("так") || input.equals("yes")) return true;
            if (input.equals("ні") || input.equals("no")) return false;
            System.out.println("Помилка: Введіть 'так' або 'ні'.");
        }
    }
}