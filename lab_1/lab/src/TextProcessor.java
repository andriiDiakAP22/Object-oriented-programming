public class TextProcessor {
    public String buildSentence(String... words) {
        // Використовуємо StringBuilder для ефективної роботи з рядками в ООП
        StringBuilder sentence = new StringBuilder();
        for (String word : words) {
            sentence.append(word).append(" ");
        }
        return sentence.toString().trim() + ".";
    }
}