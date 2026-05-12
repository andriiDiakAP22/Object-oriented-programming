public class Car {
    private final String model;
    private final Driver driver;

    public Car(String model, Driver driver) {
        this.model = model;
        this.driver = driver;
    }

    public String getModel() {
        return model;
    }

    public Driver getDriver() {
        return driver;
    }
}