import java.util.Random;

public class RealNumberArrayMath {
    private final double[] array;

    // Створюємо масив на n елементів і заповнюємо випадковими дійсними числами
    public RealNumberArrayMath(int n) {
        array = new double[n];
        Random random = new Random();
        System.out.print("Згенерований масив дійсних чисел: ");
        for (int i = 0; i < array.length; i++) {
            // Генеруємо числа від 0.0 до 100.0
            array[i] = random.nextDouble() * 100;
            System.out.printf("%.2f  ", array[i]);
        }
        System.out.println();
    }

    // Метод для обчислення суми
    public double calculateSum() {
        double sum = 0.0;
        for (double element : array) {
            sum += element;
        }
        return sum;
    }
}