import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    private final File file;

    // Конструктор приймає ім'я файлу
    public FileManager(String fileName) {
        this.file = new File(fileName);
    }

    // Запис чисел у файл
    public void writeNumbers(int[] numbers) {
        try {
            // Перевірка існування файлу згідно з завданням
            if (!file.exists()) {
                System.out.println("Файл не знайдено. Створюємо новий файл: " + file.getAbsolutePath());
                file.createNewFile();
            } else {
                System.out.println("Файл вже існує: " + file.getAbsolutePath() + " (дані будуть перезаписані).");
            }

            // Використовуємо FileWriter у блоці try-with-resources для автоматичного закриття потоку
            try (FileWriter writer = new FileWriter(file, false)) {
                for (int num : numbers) {
                    writer.write(num + " "); // Записуємо числа через пробіл
                }
                writer.write("\n"); // Перехід на новий рядок в кінці
                System.out.println("Успішно записано " + numbers.length + " чисел у файл.");
            }

        } catch (IOException e) {
            System.err.println("Помилка вводу/виводу при записі файлу: " + e.getMessage());
        }
    }

    // Читання чисел з файлу
    public void readAndPrintContent() {
        System.out.println("\n--- Вміст файлу ---");
        try (FileReader reader = new FileReader(file)) {
            int character;
            // Читаємо файл посимвольно
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println("-------------------");
        } catch (IOException e) {
            System.err.println("Помилка при читанні файлу: " + e.getMessage());
        }
    }
}