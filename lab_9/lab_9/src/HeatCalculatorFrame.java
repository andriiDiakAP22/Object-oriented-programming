import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class HeatCalculatorFrame extends JFrame {
    private JTextField fieldC, fieldM, fieldDT, fieldQ;
    private JButton btnCalculate, btnClear;
    private HeatCalculator calculator; // Композиція: підключаємо нашу математику

    public HeatCalculatorFrame() {
        calculator = new HeatCalculator();
        
        setTitle("Закон нагрівання (Варіант 7)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 250);
        setLocationRelativeTo(null); // Центруємо вікно на екрані
        
        // Використовуємо GridLayout замість AbsoluteLayout для красивого дизайну
        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(new GridLayout(5, 2, 10, 15));
        setContentPane(contentPane);

        // Ініціалізація компонентів
        contentPane.add(new JLabel("Питома теплоємність, c (Дж/кг·°C):"));
        fieldC = new JTextField();
        contentPane.add(fieldC);

        contentPane.add(new JLabel("Маса речовини, m (кг):"));
        fieldM = new JTextField();
        contentPane.add(fieldM);

        contentPane.add(new JLabel("Зміна температури, ΔT (°C):"));
        fieldDT = new JTextField();
        contentPane.add(fieldDT);

        contentPane.add(new JLabel("Кількість теплоти, Q (Дж):"));
        fieldQ = new JTextField();
        contentPane.add(fieldQ);

        btnCalculate = new JButton("Обчислити");
        contentPane.add(btnCalculate);

        btnClear = new JButton("Очистити");
        contentPane.add(btnClear);

        setupListeners();
    }

    private void setupListeners() {
        // Слухач змін у текстових полях (реалізація додаткового завдання)
        DocumentListener documentListener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { checkFieldsStatus(); }
            public void removeUpdate(DocumentEvent e) { checkFieldsStatus(); }
            public void changedUpdate(DocumentEvent e) { checkFieldsStatus(); }
        };

        fieldC.getDocument().addDocumentListener(documentListener);
        fieldM.getDocument().addDocumentListener(documentListener);
        fieldDT.getDocument().addDocumentListener(documentListener);
        fieldQ.getDocument().addDocumentListener(documentListener);

        // Дія для кнопки очищення
        btnClear.addActionListener(e -> {
            fieldC.setText("");
            fieldM.setText("");
            fieldDT.setText("");
            fieldQ.setText("");
        });

        // Дія для кнопки обчислення
        btnCalculate.addActionListener(e -> processCalculation());
    }

    // Метод, що блокує четверте поле, якщо заповнено три інших
    private void checkFieldsStatus() {
        boolean hasC = !fieldC.getText().trim().isEmpty();
        boolean hasM = !fieldM.getText().trim().isEmpty();
        boolean hasDT = !fieldDT.getText().trim().isEmpty();
        boolean hasQ = !fieldQ.getText().trim().isEmpty();

        int filledCount = (hasC ? 1 : 0) + (hasM ? 1 : 0) + (hasDT ? 1 : 0) + (hasQ ? 1 : 0);

        if (filledCount == 3) {
            fieldC.setEditable(hasC);
            fieldM.setEditable(hasM);
            fieldDT.setEditable(hasDT);
            fieldQ.setEditable(hasQ);
        } else {
            // Якщо полів менше 3 або всі 4 (після розрахунку), дозволяємо редагування
            fieldC.setEditable(true);
            fieldM.setEditable(true);
            fieldDT.setEditable(true);
            fieldQ.setEditable(true);
        }
    }

    // Метод, що аналізує, яке поле порожнє, і делегує розрахунок Моделі
    private void processCalculation() {
        try {
            boolean hasC = !fieldC.getText().trim().isEmpty();
            boolean hasM = !fieldM.getText().trim().isEmpty();
            boolean hasDT = !fieldDT.getText().trim().isEmpty();
            boolean hasQ = !fieldQ.getText().trim().isEmpty();

            if (!hasQ && hasC && hasM && hasDT) {
                double c = Double.parseDouble(fieldC.getText());
                double m = Double.parseDouble(fieldM.getText());
                double dt = Double.parseDouble(fieldDT.getText());
                fieldQ.setText(String.format("%.2f", calculator.calculateQ(c, m, dt)));
                
            } else if (!hasC && hasQ && hasM && hasDT) {
                double q = Double.parseDouble(fieldQ.getText());
                double m = Double.parseDouble(fieldM.getText());
                double dt = Double.parseDouble(fieldDT.getText());
                fieldC.setText(String.format("%.2f", calculator.calculateC(q, m, dt)));
                
            } else if (!hasM && hasQ && hasC && hasDT) {
                double q = Double.parseDouble(fieldQ.getText());
                double c = Double.parseDouble(fieldC.getText());
                double dt = Double.parseDouble(fieldDT.getText());
                fieldM.setText(String.format("%.4f", calculator.calculateM(q, c, dt)));
                
            } else if (!hasDT && hasQ && hasC && hasM) {
                double q = Double.parseDouble(fieldQ.getText());
                double c = Double.parseDouble(fieldC.getText());
                double m = Double.parseDouble(fieldM.getText());
                fieldDT.setText(String.format("%.2f", calculator.calculateDT(q, c, m)));
                
            } else {
                JOptionPane.showMessageDialog(this, "Заповніть рівно 3 параметри для обчислення 4-го!", "Увага", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Помилка вводу! Перевірте правильність введених чисел (використовуйте крапку для дробів).", "Помилка", JOptionPane.ERROR_MESSAGE);
        }
    }
}