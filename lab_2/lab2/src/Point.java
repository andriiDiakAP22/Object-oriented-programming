public class Point {
    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public String getQuadrant() {
        if (x > 0 && y > 0) {
            return "I чверть";
        } else if (x < 0 && y > 0) {
            return "II чверть";
        } else if (x < 0 && y < 0) {
            return "III чверть";
        } else if (x > 0 && y < 0) {
            return "IV чверть";
        } else if (x == 0 && y == 0) {
            return "Початок координат";
        } else {
            return "Точка лежить на осі координат";
        }
    }
}