public class QuadraticEquation {
    private final double a;
    private final double b;
    private final double c;

    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String solve() {
        if (a == 0) {
            return "Помилка: це не квадратне рівняння (a = 0).";
        }

        double d = Math.pow(b, 2) - 4 * a * c;

        if (d > 0) {
            // Два дійсних корені
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);
            return String.format("Два дійсних корені: x1 = %.4f, x2 = %.4f", x1, x2);
            
        } else if (d == 0) {
            // Один дійсний корінь
            double x = -b / (2 * a);
            return String.format("Один дійсний корінь: x = %.4f", x);
            
        } else {
            // Комплексні корені (d < 0)
            double realPart = -b / (2 * a);
            // Беремо корінь з модуля дискримінанта (тобто з додатного числа)
            double imaginaryPart = Math.sqrt(-d) / (2 * a); 
            
            // Форматуємо вивід у вигляді: дійсне + уявне*i
            return String.format("Два комплексних корені: x1 = %.4f + %.4fi, x2 = %.4f - %.4fi", 
                                 realPart, imaginaryPart, realPart, imaginaryPart);
        }
    }
}