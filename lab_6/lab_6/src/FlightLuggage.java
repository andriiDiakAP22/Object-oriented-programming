// Клас-спадкоємець, який розширює можливості [cite: 151]
public class FlightLuggage extends Luggage {
    // Два нові поля [cite: 152]
    private String passengerName;
    private boolean isFragile;

    public FlightLuggage(String passengerName, boolean isFragile) {
        super();
        this.passengerName = passengerName;
        this.isFragile = isFragile;
    }

    // Перевизначення функції виведення даних на екран [cite: 152]
    @Override
    public void displayData() {
        System.out.println("\n--- Авіабагаж пасажира: " + passengerName + " ---");
        System.out.println("Обережно (крихке): " + (isFragile ? "Так" : "Ні"));
        super.displayData(); // Викликаємо метод батьківського класу
    }
}