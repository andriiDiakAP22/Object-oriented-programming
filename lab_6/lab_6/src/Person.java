public class Person {
    private String fullName;

    // Конструктор без параметрів [cite: 99]
    public Person() {
        this.fullName = "Невідома особа";
    }

    // Конструктор з параметрами [cite: 99]
    public Person(String fullName, int age) {
        this.fullName = fullName;
    }

    public void move() {
        System.out.println(fullName + " рухається.");
    }

    // Метод, що виводить повідомлення [cite: 98]
    public void talk() {
        System.out.println(fullName + " говорить.");
    }
}