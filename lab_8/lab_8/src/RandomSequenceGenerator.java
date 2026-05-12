import java.util.Random;

public class RandomSequenceGenerator {
    private final int min;
    private final int max;
    private final Random random;

    // Конструктор
    public RandomSequenceGenerator(int min, int max) {
        // Захист від того, якщо користувач переплутає мінімум і максимум місцями
        this.min = Math.min(min, max);
        this.max = Math.max(min, max);
        this.random = new Random();
    }

    // Метод генерації масиву випадкових чисел
    public int[] generateSequence(int count) {
        int[] sequence = new int[count];
        for (int i = 0; i < count; i++) {
            // Формула згідно з методичкою
            sequence[i] = random.nextInt(max - min + 1) + min;
        }
        return sequence;
    }
}