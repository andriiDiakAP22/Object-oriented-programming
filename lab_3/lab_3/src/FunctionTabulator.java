public class FunctionTabulator {
    private final MathFunction function;
    private final double start;
    private final double end;
    private final double step;

    public FunctionTabulator(MathFunction function, double start, double end, double step) {
        this.function = function;
        this.start = start;
        this.end = end;
        this.step = step;
    }

    public void tabulateUsingFor(double rangeMin, double rangeMax) {
        System.out.println("\n--- Табулювання циклом FOR ---");
        System.out.printf("%-10s | %-10s\n", "x", "f(x)");
        System.out.println("-----------------------");

        int countInRange = 0;
        // Обчислюємо кількість кроків (щоб уникнути похибок типу double при додаванні кроку)
        int steps = (int) Math.round((end - start) / step);

        for (int i = 0; i <= steps; i++) {
            double x = start + i * step;
            double y = function.calculate(x);
            System.out.printf("%-10.2f | %-10.4f\n", x, y);

            if (y >= rangeMin && y <= rangeMax) {
                countInRange++;
            }
        }
        printResultInfo(countInRange);
    }

    public void tabulateUsingWhile(double rangeMin, double rangeMax) {
        System.out.println("\n--- Табулювання циклом WHILE ---");
        System.out.printf("%-10s | %-10s\n", "x", "f(x)");
        System.out.println("-----------------------");

        int countInRange = 0;
        int steps = (int) Math.round((end - start) / step);
        int i = 0;

        while (i <= steps) {
            double x = start + i * step;
            double y = function.calculate(x);
            System.out.printf("%-10.2f | %-10.4f\n", x, y);

            if (y >= rangeMin && y <= rangeMax) {
                countInRange++;
            }
            i++;
        }
        printResultInfo(countInRange);
    }

    private void printResultInfo(int count) {
        if (count > 0) {
            System.out.println("Кількість значень функції у заданому діапазоні: " + count);
        } else {
            System.out.println("Повідомлення: У заданому діапазоні не знайдено жодного значення функції.");
        }
    }
}