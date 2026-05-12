public class Main {
    public static void main(String[] args) {
        System.out.println("=== Лабораторна робота №8 ===");

        // Перевіряємо, чи передав користувач усі необхідні аргументи
        if (args.length < 4) {
            System.out.println("Помилка: Недостатньо аргументів командного рядка!");
            System.out.println("Як запускати: java Main <ім'я_файлу> <мінімум> <максимум> <кількість_чисел>");
            System.out.println("Приклад: java Main numbers.txt 10 50 15");
            return;
        }

        try {
            // Зчитуємо параметри з командного рядка
            String fileName = args[0];
            int minRange = Integer.parseInt(args[1]);
            int maxRange = Integer.parseInt(args[2]);
            int count = Integer.parseInt(args[3]);

            System.out.println("Налаштування: Файл = " + fileName + ", Діапазон = [" + minRange + ", " + maxRange + "], Кількість = " + count);

            // 1. Генеруємо послідовність
            RandomSequenceGenerator generator = new RandomSequenceGenerator(minRange, maxRange);
            int[] sequence = generator.generateSequence(count);

            // 2. Працюємо з файлом
            FileManager fileManager = new FileManager(fileName);
            fileManager.writeNumbers(sequence);
            fileManager.readAndPrintContent();

        } catch (NumberFormatException e) {
            System.out.println("Помилка: Аргументи діапазону та кількості повинні бути цілими числами!");
        }
    }
}