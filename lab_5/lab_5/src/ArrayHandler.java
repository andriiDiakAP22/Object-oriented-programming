public class ArrayHandler {
    private final int[] array;

    // Приймаємо масив (передача за посиланням, як описано в теоретичних відомостях)
    public ArrayHandler(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Масив не може бути порожнім!");
        }
        this.array = array;
    }

    // Метод, що виводить масив
    public void printArray() {
        System.out.print("Поточний масив: [ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    // Метод, що повертає найбільше число з масиву
    public int findMaxNumber() {
        int max = array[0]; // Припускаємо, що перший елемент - найбільший
        for (int element : array) {
            if (element > max) {
                max = element;
            }
        }
        return max;
    }
}