import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Безпечний запуск графічного інтерфейсу Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                HeatCalculatorFrame frame = new HeatCalculatorFrame();
                frame.setVisible(true);
            }
        });
    }
}