public class ArrayGenerator {
    
    // Створює масив заданого розміру та заповнює його парними числами
    public int[] generateEvenArray(int size) {
        int[] array = new int[size];
        int value = 2; // Починаємо з першого парного числа
        for (int i = 0; i < array.length; i++) {
            array[i] = value;
            value += 2;
        }
        return array;
    }

    // Створює масив заданого розміру та заповнює його непарними числами
    public int[] generateOddArray(int size) {
        int[] array = new int[size];
        int value = 1; // Починаємо з першого непарного числа
        for (int i = 0; i < array.length; i++) {
            array[i] = value;
            value += 2;
        }
        return array;
    }

    public void printArray(String message, int[] array) {
        System.out.println(message);
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println("\n");
    }
}