public class Phone {
    private String number;
    // Конструктор з трьома параметрами [cite: 107]
    public Phone(String number, String model, double weight) {
        this.number = number;
    }

    // Конструктор з двома параметрами [cite: 108]
    public Phone(String number, String model) {
        this.number = number;
    }

    // Конструктор без параметрів [cite: 109]
    public Phone() {
    }

    // Метод з одним параметром [cite: 105]
    public void receiveCall(String callerName) {
        System.out.println("Дзвонить " + callerName);
    }

    // Перевантажений метод з двома параметрами [cite: 110]
    public void receiveCall(String callerName, String callerNumber) {
        System.out.println("Дзвонить " + callerName + " (номер: " + callerNumber + ")");
    }

    // Повертає номер телефону [cite: 106]
    public String getNumber() {
        return number;
    }

    // Метод з аргументами змінної довжини [cite: 112]
    public void sendMessage(String... numbers) {
        System.out.println("Надсилаємо повідомлення на номери:");
        for (String num : numbers) {
            System.out.println("- " + num);
        }
    }
}