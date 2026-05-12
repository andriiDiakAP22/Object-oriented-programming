public class Car {
    private double horsepower;
    private double engineVolume;
    
    // 5 додаткових полів
    private String brand;
    private String model;
    private int year;
    private String color;
    private boolean isElectric;

    public Car(double horsepower, double engineVolume, String brand, String model, int year, String color, boolean isElectric) {
        this.horsepower = horsepower;
        this.engineVolume = engineVolume;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.isElectric = isElectric;
    }

    // Гетери для полів, які потрібні для розрахунків
    public double getHorsepower() { return horsepower; }
    public double getEngineVolume() { return engineVolume; }
}