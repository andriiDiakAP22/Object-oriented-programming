public class StaticArrayProcessor {
    private final int[] array;

    // Конструктор приймає масив для обробки
    public StaticArrayProcessor(int[] array) {
        this.array = array;
    }

    public void printUsingWhile() {
        System.out.print("Перебір циклом WHILE: ");
        int i = 0;
        while (i < array.length) {
            System.out.print(array[i] + " ");
            i++;
        }
        System.out.println();
    }

    public void printUsingFor() {
        System.out.print("Перебір циклом FOR: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public void printOddIndicesUsingWhile() {
        System.out.print("Елементи з непарним індексом (WHILE): ");
        int i = 1; // Починаємо з індексу 1 (непарний)
        while (i < array.length) {
            System.out.print(array[i] + " ");
            i += 2;
        }
        System.out.println();
    }

    public void printEvenIndicesUsingFor() {
        System.out.print("Елементи з парним індексом (FOR): ");
        for (int i = 0; i < array.length; i += 2) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public void printReverse() {
        System.out.print("Масив у зворотньому порядку: ");
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}