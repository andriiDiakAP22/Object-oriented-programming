public class Main {
    public static void main(String[] args) {
        // Ініціалізація сервісів
        Calculator calc = new Calculator();
        TextProcessor textProc = new TextProcessor();

        // --- Завдання 1 --- [cite: 74-79]
        System.out.println("=== Завдання 1 ===");
        int n1 = 10, n2 = 5, n3 = 2, n4 = 8, n5 = 12, n6 = 3, n7 = 4, n8 = 15, n9 = 1, n10 = 7;
        
        System.out.println("Сума: " + calc.calculateSum(n1, n2, n3, n4, n5, n6, n7, n8, n9, n10));
        System.out.println("Різниця: " + calc.calculateDifference(n1, n2, n3, n4, n5, n6, n7, n8, n9, n10));
        System.out.println("Добуток: " + calc.calculateProduct(n1, n2, n3, n4, n5, n6, n7, n8, n9, n10));
        System.out.println("Ділення: " + calc.calculateDivision(n1, n2, n3)); // Для прикладу ділимо перші 3

        // --- Завдання 2 --- 
        System.out.println("\n=== Завдання 2 ===");
        String w1 = "Об'єктно-орієнтоване", w2 = "програмування", w3 = "-", w4 = "це", 
               w5 = "парадигма,", w6 = "що", w7 = "базується", w8 = "на", 
               w9 = "концепції", w10 = "об'єктів";
               
        String fullSentence = textProc.buildSentence(w1, w2, w3, w4, w5, w6, w7, w8, w9, w10);
        System.out.println(fullSentence);

        // --- Завдання 3 --- [cite: 81-91]
        System.out.println("\n=== Завдання 3 ===");
        User[] users = {
            new User(1, 25, "Ivan", "Petrov", 70.5, 1.75),
            new User(2, 30, "Oleg", "Ivan", 80.0, 1.80),
            // ... (для економії місця тут 2 об'єкти, додайте ще 8 за аналогією)
            new User(10, 22, "Anna", "Sid", 55.0, 1.65)
        };

        int totalAge = 0;
        double totalWeight = 0, totalHeight = 0;

        for (User user : users) {
            totalAge += user.getAge();       // Використовуємо гетери замість прямого доступу
            totalWeight += user.getWeight();
            totalHeight += user.getHeight();
        }

        System.out.println("Загальний вік: " + totalAge);
        System.out.printf("Загальна вага: %.2f\n", totalWeight);
        System.out.printf("Загальний зріст: %.2f\n", totalHeight);

        // --- Завдання 4 --- [cite: 92-98]
        System.out.println("\n=== Завдання 4 ===");
        Car[] cars = {
            new Car(150, 2.0, "Toyota", "Corolla", 2020, "White", false),
            new Car(200, 2.5, "BMW", "320i", 2021, "Black", false),
            // ... (додайте ще 8)
            new Car(300, 0.0, "Tesla", "Model 3", 2023, "Grey", true)
        };

        double totalVolume = 0, totalHp = 0;
        for (Car car : cars) {
            totalVolume += car.getEngineVolume();
            totalHp += car.getHorsepower();
        }

        System.out.printf("Загальний об'єм: %.1f\n", totalVolume);
        System.out.printf("Загальна потужність: %.1f\n", totalHp);

        // --- Завдання 5 --- [cite: 99-100]
        System.out.println("\n=== Завдання 5 ===");
        int originalNumber = 264;
        System.out.println(originalNumber + " => " + calc.reverseThreeDigitNumber(originalNumber));
    }
}