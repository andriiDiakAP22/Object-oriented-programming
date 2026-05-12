public class User {
    // Інкапсуляція: поля приватні
    private int id;
    private int age;
    private String name;
    private String surname;
    private double weight;
    private double height;

    // Конструктор
    public User(int id, int age, String name, String surname, double weight, double height) {
        this.id = id;
        this.age = age;
        this.name = name;
        this.surname = surname;
        this.weight = weight;
        this.height = height;
    }

    // Гетери (Getters) для доступу до приватних полів
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public double getHeight() { return height; }
}