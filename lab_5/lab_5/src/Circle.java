public class Circle {
    private final double radius;

    // Конструктор ініціалізує стан об'єкта
    public Circle(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радіус кола не може бути від'ємним!");
        }
        this.radius = radius;
    }

    // Метод, що обчислює та повертає площу кола (Варіант 7)
    public double calculateArea() {
        // Формула площі кола: π * r^2
        return Math.PI * Math.pow(radius, 2);
    }
}