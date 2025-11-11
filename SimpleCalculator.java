
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {
    private JTextField display;

    private String firstOperand = "";
    private String operator = "";
    private String secondOperand = "";

    public SimpleCalculator() {
        setTitle("Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        display = new JTextField();
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        for (String b : buttons) {
            JButton btn = new JButton(b);
            btn.setFont(new Font("Arial", Font.PLAIN, 20));
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if ("0123456789.".contains(cmd)) {
            if (operator.isEmpty()) {
                firstOperand += cmd;
                display.setText(firstOperand);
            } else {
                secondOperand += cmd;
                display.setText(firstOperand + operator + secondOperand);
            }
        } else if ("+-*/".contains(cmd)) {
            if (!firstOperand.isEmpty() && secondOperand.isEmpty()) {
                operator = cmd;
                display.setText(firstOperand + operator);
            }
        } else if ("=".equals(cmd)) {
            if (!firstOperand.isEmpty() && !operator.isEmpty() && !secondOperand.isEmpty()) {
                try {
                    double op1 = Double.parseDouble(firstOperand);
                    double op2 = Double.parseDouble(secondOperand);
                    double result = 0;

                    switch (operator) {
                        case "+": result = op1 + op2; break;
                        case "-": result = op1 - op2; break;
                        case "*": result = op1 * op2; break;
                        case "/": result = op1 / op2; break;
                    }

                    display.setText(firstOperand + operator + secondOperand + "=" + result);
                    // Reset for next calculation
                    firstOperand = Double.toString(result);
                    operator = "";
                    secondOperand = "";
                } catch (NumberFormatException ex) {
                    display.setText("Error");
                }
            }
        }
    }


}

