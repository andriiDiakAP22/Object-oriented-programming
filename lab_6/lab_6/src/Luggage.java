import java.util.Scanner;

// Клас, що описує багаж пасажира 
public class Luggage {
    protected int itemCount;
    protected double totalWeight;

    // Введення кількості речей і ваги кожної окремо [cite: 133]
// У файлі Luggage.java
public void inputData(Scanner scanner) {
    this.itemCount = InputUtils.readInt(scanner, "Введіть кількість речей: ");
    this.totalWeight = 0.0;

    for (int i = 1; i <= itemCount; i++) {
        // Використовуємо захист для дробових чисел
        this.totalWeight += InputUtils.readDouble(scanner, "Введіть вагу речі №" + i + " (кг): ");
    }
}    // Виведення загальної ваги [cite: 133]
    public void displayData() {
        System.out.println("Загальна кількість речей: " + itemCount);
        System.out.printf("Загальна вага багажу: %.2f кг\n", totalWeight);
    }
}