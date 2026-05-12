import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЗАВДАННЯ 1: Person ===");
        Person p1 = new Person(); 
        Person p2 = new Person("Шевченко Тарас", 47); 
        p1.talk();
        p2.move();

        System.out.println("\n=== ЗАВДАННЯ 2: Phone ===");
        Phone phone1 = new Phone("050-111-22-33", "iPhone 13", 170.0);
        Phone phone2 = new Phone("067-555-44-33", "Samsung S22");
        
        phone1.receiveCall("Мама");
        phone2.receiveCall("Керівник", "099-000-00-00");
        phone1.sendMessage("063-123-45-67", "097-987-65-43");

        System.out.println("\n=== ЗАВДАННЯ 4: Car ===");
        Car mySedan = new Sedan("Toyota Camry", "Чорний");
        Car myTruck = new Truck("Volvo FH", "Білий");
        mySedan.gas();
        mySedan.brake();
        myTruck.brake();

        System.out.println("\n=== ЗАВДАННЯ 5 та 6 (Варіант 7): Багаж ===");
        Scanner scanner = new Scanner(System.in);
        
        // --- ЗАХИЩЕНЕ ВВЕДЕННЯ ДАНИХ ПАСАЖИРА ---
        String passengerName = InputUtils.readFullName(scanner, "Введіть прізвище та ім'я пасажира: ");
        boolean isFragile = InputUtils.readBoolean(scanner, "Чи є багаж крихким?");

        // Створюємо екземпляр з перевіреними даними
        FlightLuggage myLuggage = new FlightLuggage(passengerName, isFragile);
        
        // Метод вводу теж має використовувати InputUtils (див. нижче)
        myLuggage.inputData(scanner);
        
        myLuggage.displayData();
        
        scanner.close();
    }
}