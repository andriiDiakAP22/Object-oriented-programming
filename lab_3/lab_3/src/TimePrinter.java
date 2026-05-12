public class TimePrinter {
    private final int maxHours;
    private final int maxMinutes;
    private final int maxSeconds;

    public TimePrinter(int maxHours, int maxMinutes, int maxSeconds) {
        this.maxHours = maxHours;
        this.maxMinutes = maxMinutes;
        this.maxSeconds = maxSeconds;
    }

    // Завдання 2
    public void printHoursMinutesFor() {
        for (int h = 0; h <= maxHours; h = h+10) {
            for (int m = 0; m <= maxMinutes; m++) {
                System.out.printf("%d h %d min\n", h, m);
            }
        }
    }

    // Завдання 3
    public void printHoursMinutesWhile() {
        int h = 0;
        while (h <= maxHours) {
            int m = 0;
            while (m <= maxMinutes) {
                System.out.printf("%d h %d min\n", h, m);
                m++;
            }
            h++;
        }
    }

    // Завдання 4
    public void printHoursMinutesSeconds() {
        for (int h = 0; h <= maxHours; h++) {
            for (int m = 0; m <= maxMinutes; m++) {
                for (int s = 0; s <= maxSeconds; s++) {
                    System.out.printf("%d h %d min %d sec\n", h, m, s);
                }
            }
        }
    }
}