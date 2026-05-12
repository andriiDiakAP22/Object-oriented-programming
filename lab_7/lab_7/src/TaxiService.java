import java.util.Random;

public class TaxiService {

    // Метод приймає масив машин, вибирає випадкову і виводить повідомлення
    public Car dispatchRandomCar(Car[] cars) {
        if (cars == null || cars.length == 0) {
            System.out.println("Немає доступних автомобілів.");
            return null;
        }

        int randomIndex = new Random().nextInt(cars.length);
        Car selectedCar = cars[randomIndex];

        System.out.printf("Автомобіль марки %s з водієм %s виїхав за вами.\n", 
                          selectedCar.getModel(), selectedCar.getDriver().getName());
        
        return selectedCar; // Повертаємо вибраний автомобіль
    }

    // Метод, що приймає автомобіль і сповіщає про прибуття
    public void notifyArrival(Car car) {
        if (car != null) {
            System.out.printf("Водій %s прибув на місце.\n", car.getDriver().getName());
        }
    }
}