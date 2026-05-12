public class NumberAnalyzer {
    
    // Метод, що приймає три числа, виводить та повертає найменше
    public double findAndPrintMinimum(double a, double b, double c) {
        // Використовуємо вбудований метод Math.min для знаходження мінімуму
        double min = Math.min(a, Math.min(b, c));
        
        // Виводимо в консоль
        System.out.printf("Серед чисел (%.2f, %.2f, %.2f) найменшим є: %.2f\n", a, b, c, min);
        
        // Повертаємо результат програмі, що викликала метод
        return min;
    }
}