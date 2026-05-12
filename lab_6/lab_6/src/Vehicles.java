// Абстрактний клас з полями 
abstract class Car {
    protected String model;
    protected String color;
    protected int maxSpeed;

    // Звичайний метод 
    public void gas() {
        System.out.println(model + " газує!");
    }

    // Абстрактний метод 
    public abstract void brake();
}

// Похідні класи 
class Sedan extends Car {
    public Sedan(String model, String color) {
        this.model = model;
        this.color = color;
    }
    @Override
    public void brake() { System.out.println("Седан " + model + " плавно гальмує."); }
}

class Truck extends Car {
    public Truck(String model, String color) {
        this.model = model;
        this.color = color;
    }
    @Override
    public void brake() { System.out.println("Вантажівка " + model + " використовує пневматичні гальма."); }
}