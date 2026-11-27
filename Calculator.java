import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/* Logic class (Encapsulation): does only the maths */
class Calculator {
    public double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) throw new ArithmeticException("Cannot divide by zero");
                return a / b;
            default:
                throw new IllegalArgumentException("Unknown operator");
        }
    }
}

/* GUI class: Inheritance (extends JFrame) + Interface (implements ActionListener) */
public class Main extends JFrame implements ActionListener {
    private final JTextField display = new JTextField("0");
    private final Calculator calc = new Calculator();

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNew = true;

    public Main() {
        super("Simple Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        add(display, BorderLayout.NORTH);

        String[] labels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };
        JPanel buttons = new JPanel(new GridLayout(4, 4, 5, 5));
        for (String text : labels) {
            JButton b = new JButton(text);
            b.setFont(new Font("Arial", Font.BOLD, 20));
            b.addActionListener(this);
            buttons.add(b);
        }
        add(buttons, BorderLayout.CENTER);

        JButton clear = new JButton("C");
        clear.setFont(new Font("Arial", Font.BOLD, 20));
        clear.addActionListener(this);
        add(clear, BorderLayout.SOUTH);

        setSize(320, 420);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.matches("[0-9]")) {
            if (startNew) { display.setText(cmd); startNew = false; }
            else display.setText(display.getText() + cmd);
        } else if (cmd.equals(".")) {
            if (startNew) { display.setText("0."); startNew = false; }
            else if (!display.getText().contains(".")) display.setText(display.getText() + ".");
        } else if (cmd.equals("C")) {
            reset();
        } else if (cmd.equals("=")) {
            if (!operator.isEmpty()) {
                compute();
                operator = "";
                startNew = true;
            }
        } else { // + - * /
            if (!operator.isEmpty() && !startNew) compute();
            firstNumber = Double.parseDouble(display.getText());
            operator = cmd;
            startNew = true;
        }
    }

    private void compute() {
        try {
            double second = Double.parseDouble(display.getText());
            double result = calc.calculate(firstNumber, second, operator);
            display.setText(format(result));
            firstNumber = result;
        } catch (ArithmeticException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            reset();
        }
    }

    private String format(double value) {
        if (value == (long) value) return String.valueOf((long) value);
        return String.valueOf(value);
    }

    private void reset() {
        display.setText("0");
        firstNumber = 0;
        operator = "";
        startNew = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
