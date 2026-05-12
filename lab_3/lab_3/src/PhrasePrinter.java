public class PhrasePrinter {
    private final String phrase;
    private final int repeatCount;

    public PhrasePrinter(String phrase, int repeatCount) {
        this.phrase = phrase;
        this.repeatCount = repeatCount;
    }

    public void printUsingFor() {
        System.out.println("--- Друк циклом FOR ---");
        for (int i = 1; i <= repeatCount; i++) {
            System.out.println(i + ". " + phrase);
        }
    }

    public void printUsingWhile() {
        System.out.println("--- Друк циклом WHILE ---");
        int i = 1;
        while (i <= repeatCount) {
            System.out.println(i + ". " + phrase);
            i++;
        }
    }
}