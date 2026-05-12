public class PiecewiseFunction {
    public double calculate(double x) {
        if (x < 0) {
            // |x + 7|
            return Math.abs(x + 7);
        } else if (x >= 0 && x <= 5) {
            // Квадратний корінь з x плюс корінь 4-го степеня з (x - 1)
            // Примітка: для 0 <= x < 1 (x - 1) буде від'ємним, що дасть NaN при добуванні кореня 4-го степеня в дійсних числах.
            return Math.sqrt(x) + Math.pow(x - 1, 0.25); 
        } else {
            // Натуральний логарифм (ln) з x
            return Math.log(x); 
        }
    }
}