public class Calculator {
    
    // Використовуємо varargs (числа змінної довжини) для гнучкості
    public int calculateSum(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    public int calculateDifference(int first, int... rest) {
        int result = first;
        for (int num : rest) {
            result -= num;
        }
        return result;
    }

    public long calculateProduct(int... numbers) {
        long product = 1;
        for (int num : numbers) {
            product *= num;
        }
        return product;
    }

    public double calculateDivision(int first, int... rest) {
        double result = first;
        for (int num : rest) {
            if (num != 0) {
                result /= num;
            } else {
                System.out.println("Помилка: ділення на нуль!");
                return 0;
            }
        }
        return result;
    }

    // Завдання 5: Реверс числа [cite: 99-100]
    public int reverseThreeDigitNumber(int number) {
        int lastDigit = number % 10;
        int middleDigit = (number / 10) % 10;
        int firstDigit = number / 100;
        return (lastDigit * 100) + (middleDigit * 10) + firstDigit;
    }
}