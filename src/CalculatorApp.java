import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CalculatorApp extends JFrame implements ActionListener, KeyListener {
    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean operatorPressed = false;
    private boolean equalsPressed = false;

    public CalculatorApp() {
        setTitle("Java Swing Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        // Create display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createLoweredBevelBorder());
        add(display, BorderLayout.NORTH);
        
        // Create button panel
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Button configuration: [text, background color, foreground color]
        String[][] buttons = {
            {"C", "FF6B6B", "FFFFFF"},    // Clear - Red
            {"←", "FF6B6B", "FFFFFF"},    // Backspace - Red
            {"%", "4ECDC4", "FFFFFF"},    // Percentage - Teal
            {"÷", "4ECDC4", "FFFFFF"},    // Division - Teal
            {"7", "95A5A6", "FFFFFF"},    // 7 - Gray
            {"8", "95A5A6", "FFFFFF"},    // 8 - Gray
            {"9", "95A5A6", "FFFFFF"},    // 9 - Gray
            {"×", "4ECDC4", "FFFFFF"},    // Multiplication - Teal
            {"4", "95A5A6", "FFFFFF"},    // 4 - Gray
            {"5", "95A5A6", "FFFFFF"},    // 5 - Gray
            {"6", "95A5A6", "FFFFFF"},    // 6 - Gray
            {"-", "4ECDC4", "FFFFFF"},    // Subtraction - Teal
            {"1", "95A5A6", "FFFFFF"},    // 1 - Gray
            {"2", "95A5A6", "FFFFFF"},    // 2 - Gray
            {"3", "95A5A6", "FFFFFF"},    // 3 - Gray
            {"+", "4ECDC4", "FFFFFF"},    // Addition - Teal
            {"±", "95A5A6", "FFFFFF"},    // Plus/Minus - Gray
            {"0", "95A5A6", "FFFFFF"},    // 0 - Gray
            {".", "95A5A6", "FFFFFF"},    // Decimal - Gray
            {"=", "FF6B6B", "FFFFFF"}     // Equals - Red
        };
        
        for (String[] buttonInfo : buttons) {
            JButton button = new JButton(buttonInfo[0]);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setBackground(Color.decode("#" + buttonInfo[1]));
            button.setForeground(Color.decode("#" + buttonInfo[2]));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createRaisedBevelBorder());
            button.addActionListener(this);
            buttonPanel.add(button);
        }
        
        add(buttonPanel, BorderLayout.CENTER);
        
        // Add keyboard listener
        addKeyListener(this);
        setFocusable(true);
        
        // Set window properties
        pack();
        setLocationRelativeTo(null);
        setSize(350, 450);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        switch (command) {
            case "C":
                clear();
                break;
            case "←":
                backspace();
                break;
            case "±":
                toggleSign();
                break;
            case "=":
                calculate();
                break;
            case ".":
                addDecimal();
                break;
            case "%":
                percentage();
                break;
            default:
                if (command.matches("[0-9]")) {
                    addNumber(command);
                } else if (command.matches("[+\\-×÷]")) {
                    setOperator(command);
                }
                break;
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        char keyChar = e.getKeyChar();
        
        // Number keys
        if (keyChar >= '0' && keyChar <= '9') {
            addNumber(String.valueOf(keyChar));
        }
        // Decimal point
        else if (keyChar == '.') {
            addDecimal();
        }
        // Operators
        else if (keyChar == '+') {
            setOperator("+");
        }
        else if (keyChar == '-') {
            setOperator("-");
        }
        else if (keyChar == '*') {
            setOperator("×");
        }
        else if (keyChar == '/') {
            setOperator("÷");
        }
        // Enter or equals
        else if (keyCode == KeyEvent.VK_ENTER || keyChar == '=') {
            calculate();
        }
        // Escape or C for clear
        else if (keyCode == KeyEvent.VK_ESCAPE || keyChar == 'c' || keyChar == 'C') {
            clear();
        }
        // Backspace
        else if (keyCode == KeyEvent.VK_BACK_SPACE) {
            backspace();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}
    
    private void addNumber(String number) {
        if (equalsPressed) {
            clear();
        }
        
        if (operatorPressed) {
            currentInput = "";
            operatorPressed = false;
        }
        
        if (currentInput.equals("0")) {
            currentInput = number;
        } else {
            currentInput += number;
        }
        
        updateDisplay();
    }
    
    private void addDecimal() {
        if (equalsPressed) {
            clear();
        }
        
        if (operatorPressed) {
            currentInput = "0";
            operatorPressed = false;
        }
        
        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) {
                currentInput = "0.";
            } else {
                currentInput += ".";
            }
            updateDisplay();
        }
    }
    
    private void setOperator(String op) {
        if (!operator.isEmpty() && !currentInput.isEmpty() && !operatorPressed) {
            calculate();
        }
        
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
        }
        
        operator = op;
        operatorPressed = true;
        equalsPressed = false;
    }
    
    private void calculate() {
        if (!operator.isEmpty() && !currentInput.isEmpty() && !operatorPressed) {
            double secondNumber = Double.parseDouble(currentInput);
            double result = 0;
            
            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "×":
                    result = firstNumber * secondNumber;
                    break;
                case "÷":
                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    } else {
                        display.setText("Error");
                        return;
                    }
                    break;
            }
            
            // Format result to remove unnecessary decimal places
            if (result == (long) result) {
                currentInput = String.valueOf((long) result);
            } else {
                currentInput = String.valueOf(result);
            }
            
            operator = "";
            equalsPressed = true;
            updateDisplay();
        }
    }
    
    private void clear() {
        currentInput = "";
        operator = "";
        firstNumber = 0;
        operatorPressed = false;
        equalsPressed = false;
        display.setText("0");
    }
    
    private void backspace() {
        if (!currentInput.isEmpty() && !operatorPressed) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            if (currentInput.isEmpty()) {
                display.setText("0");
            } else {
                updateDisplay();
            }
        }
    }
    
    private void toggleSign() {
        if (!currentInput.isEmpty() && !operatorPressed) {
            if (currentInput.startsWith("-")) {
                currentInput = currentInput.substring(1);
            } else {
                currentInput = "-" + currentInput;
            }
            updateDisplay();
        }
    }
    
    private void percentage() {
        if (!currentInput.isEmpty() && !operatorPressed) {
            double number = Double.parseDouble(currentInput);
            currentInput = String.valueOf(number / 100);
            updateDisplay();
        }
    }
    
    private void updateDisplay() {
        if (currentInput.isEmpty()) {
            display.setText("0");
        } else {
            display.setText(currentInput);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new CalculatorApp().setVisible(true);
        });
    }
}
