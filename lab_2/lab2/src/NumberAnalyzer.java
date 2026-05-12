public class NumberAnalyzer {
    private final int number;

    public NumberAnalyzer(int number) {
        this.number = number;
    }

    // Метод, що повертає детальний текстовий аналіз числа
    public String analyzeDetails() {
        int absNumber = Math.abs(number);
        
        boolean isTwoDigit = absNumber >= 10 && absNumber <= 99;
        boolean isEven = number % 2 == 0;

        // Формуємо детальний опис
        String digitStatus = isTwoDigit ? "двозначним" : "не двозначним (має іншу кількість цифр)";
        String evenStatus = isEven ? "парним" : "непарним";

        if (isTwoDigit && isEven) {
            return "Число ідеально відповідає умовам: воно є двозначним і парним.";
        } else {
            return String.format("Число частково або повністю НЕ відповідає умовам. Насправді воно є %s та %s.", 
                                 digitStatus, evenStatus);
        }
    }
}