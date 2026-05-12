public class HeatCalculator {
    // Знайти кількість теплоти (Q)
    public double calculateQ(double c, double m, double dT) {
        return c * m * dT;
    }

    // Знайти питому теплоємність (c)
    public double calculateC(double Q, double m, double dT) {
        return Q / (m * dT);
    }

    // Знайти масу (m)
    public double calculateM(double Q, double c, double dT) {
        return Q / (c * dT);
    }

    // Знайти зміну температури (ΔT)
    public double calculateDT(double Q, double c, double m) {
        return Q / (c * m);
    }
}