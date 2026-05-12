import java.util.HashMap;
import java.util.Map;

public class PhoneBook {
    // Використовуємо HashMap: Ключ - Прізвище, Значення - Телефон
    private final Map<String, String> contacts;

    public PhoneBook() {
        this.contacts = new HashMap<>();
    }

    // 1. put() - додає елемент
    public void addContact(String surname, String phoneNumber) {
        contacts.put(surname, phoneNumber);
    }

    // 2. get() - шукає значення
    public void findPhoneBySurname(String surname) {
        String phone = contacts.get(surname);
        if (phone != null) {
            System.out.println("Знайдено номер для " + surname + ": " + phone);
        } else {
            System.out.println("Прізвище '" + surname + "' в книзі не знайдено!");
        }
    }

    // 3. remove() - видаляє елемент
    public void removeContact(String surname) {
        if (contacts.containsKey(surname)) {
            contacts.remove(surname);
            System.out.println("Контакт " + surname + " успішно видалено.");
        }
    }

    // 4. containsKey() - перевіряє наявність ключа
    public boolean hasContact(String surname) {
        return contacts.containsKey(surname);
    }

    // 5. containsValue() - перевіряє наявність значення (телефону)
    public boolean hasPhoneNumber(String phoneNumber) {
        return contacts.containsValue(phoneNumber);
    }

    // 6. size() - повертає розмір
    public void printSize() {
        System.out.println("Кількість записів у телефонній книзі: " + contacts.size());
    }

    // Вивід усіх записів за допомогою циклу (Map.Entry)
    public void displayAllContacts() {
        System.out.println("\n--- Всі контакти телефонної книги ---");
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println("Прізвище: " + entry.getKey() + " | Телефон: " + entry.getValue());
        }
        System.out.println("-------------------------------------\n");
    }
}