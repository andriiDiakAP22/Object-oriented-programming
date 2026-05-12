public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЗАВДАННЯ 1: Служба таксі ===");
        
        // Створюємо масив автомобілів з водіями
        Car[] cars = {
            new Car("Toyota Camry", new Driver("Олександр")),
            new Car("Renault Logan", new Driver("Василь")),
            new Car("Skoda Octavia", new Driver("Микола")),
            new Car("Honda Civic", new Driver("Андрій")),
            new Car("BMW X5", new Driver("Ігор"))
        };

        TaxiService taxiService = new TaxiService();
        
        // Викликаємо випадкове авто і передаємо результат у наступний метод
        Car dispatchedCar = taxiService.dispatchRandomCar(cars);
        taxiService.notifyArrival(dispatchedCar);


        System.out.println("\n=== ЗАВДАННЯ 2: Телефонна книга (HashMap) ===");
        
        PhoneBook myPhoneBook = new PhoneBook();
        
        // Додаємо 10 записів (метод put)
        myPhoneBook.addContact("Шевченко", "+380501112233");
        myPhoneBook.addContact("Франко", "+380671112233");
        myPhoneBook.addContact("Леся Українка", "+380631112233");
        myPhoneBook.addContact("Коцюбинський", "+380991112233");
        myPhoneBook.addContact("Симоненко", "+380971112233");
        myPhoneBook.addContact("Стус", "+380931112233");
        myPhoneBook.addContact("Довженко", "+380661112233");
        myPhoneBook.addContact("Хвильовий", "+380981112233");
        myPhoneBook.addContact("Тичина", "+380731112233");
        myPhoneBook.addContact("Грушевський", "+380509998877");

        // Перевіряємо розмір (метод size)
        myPhoneBook.printSize();

        // Виводимо всі контакти циклом
        myPhoneBook.displayAllContacts();

        // Шукаємо існуючий контакт (метод get)
        myPhoneBook.findPhoneBySurname("Стус");

        // Шукаємо неіснуючий контакт (вивід повідомлення про відсутність)
        myPhoneBook.findPhoneBySurname("Бандера");

        // Перевіряємо наявність телефону (метод containsValue)
        System.out.println("Чи є номер +380501112233 у базі? " + myPhoneBook.hasPhoneNumber("+380501112233"));

        // Видаляємо контакт (метод remove)
        myPhoneBook.removeContact("Тичина");
        
        // Перевіряємо наявність ключа після видалення (метод containsKey)
        System.out.println("Чи залишився контакт 'Тичина'? " + myPhoneBook.hasContact("Тичина"));
        myPhoneBook.printSize();
    }
}