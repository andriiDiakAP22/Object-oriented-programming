public class ArrayTransformer {
    
    // Метод змінює знак усіх непарних значень у масиві на протилежний
    public void invertSignOfOddElements(int[] array) {
        for (int i = 0; i < array.length; i++) {
            // Перевіряємо, чи є значення непарним
            if (array[i] % 2 != 0) {
                array[i] = -array[i]; 
            }
        }
    }
}