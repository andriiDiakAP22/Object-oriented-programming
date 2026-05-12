import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("====== ЗАВДАННЯ 1: Заповнення масивів ======");
        ArrayGenerator generator = new ArrayGenerator();
        int[] evenArray = generator.generateEvenArray(50);
        int[] oddArray = generator.generateOddArray(50);
        
        generator.printArray("Масив із 50 парних чисел:", evenArray);
        generator.printArray("Масив із 50 непарних чисел:", oddArray);


        System.out.println("====== ЗАВДАННЯ 2: Обхід статичного масиву ======");
        int[] predefinedArray = {2, 17, 13, 6, 22, 31, 45, 66, 100, -18};
        StaticArrayProcessor processor = new StaticArrayProcessor(predefinedArray);
        
        processor.printUsingWhile();
        processor.printUsingFor();
        processor.printOddIndicesUsingWhile();
        processor.printEvenIndicesUsingFor();
        processor.printReverse();


        System.out.println("\n====== ЗАВДАННЯ 3: Сума дійсних чисел ======");
        // Використовуємо твій клас InputUtils (він має бути в цій же папці)
        int n = InputUtils.readInt(scanner, "Введіть кількість елементів масиву (n): ");
        RealNumberArrayMath math = new RealNumberArrayMath(n);
        System.out.printf("Сума елементів масиву: %.2f\n", math.calculateSum());


        System.out.println("\n====== ЗАВДАННЯ 4: Зміна знаку непарних елементів ======");
        // Створимо невеликий масив для демонстрації
        int[] arrayForTask4 = {5, 10, -3, 8, 15, 20};
        ArrayGenerator visualizer = new ArrayGenerator();
        ArrayTransformer transformer = new ArrayTransformer();
        
        visualizer.printArray("Масив ДО зміни знаків:", arrayForTask4);
        transformer.invertSignOfOddElements(arrayForTask4);
        visualizer.printArray("Масив ПІСЛЯ зміни знаків непарних елементів:", arrayForTask4);

        scanner.close();
    }
}