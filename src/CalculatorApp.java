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
        setTitle("Colorful Java Swing Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(248, 249, 250)); // Light gray background
        
        // Create display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(240, 248, 255)); // Light blue background
        display.setForeground(Color.BLACK); // Dark black text
        display.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        add(display, BorderLayout.NORTH);
        
        // Create button panel
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Button configuration: [text, background color, foreground color]
        String[][] buttons = {
            {"C", "FF4757", "000000"},    // Clear - Bright Red background, Black text
            {"←", "FF6B35", "000000"},    // Backspace - Orange Red background, Black text
            {"%", "2ED573", "000000"},    // Percentage - Bright Green background, Black text
            {"÷", "1E90FF", "000000"},    // Division - Dodger Blue background, Black text
            {"7", "FFA502", "000000"},    // 7 - Orange background, Black text
            {"8", "FF6348", "000000"},    // 8 - Tomato background, Black text
            {"9", "FF3838", "000000"},    // 9 - Red background, Black text
            {"×", "3742FA", "000000"},    // Multiplication - Blue background, Black text
            {"4", "2ED573", "000000"},    // 4 - Green background, Black text
            {"5", "7BED9F", "000000"},    // 5 - Light Green background, Black text
            {"6", "70A1FF", "000000"},    // 6 - Light Blue background, Black text
            {"-", "FF6B6B", "000000"},    // Subtraction - Pink background, Black text
            {"1", "FF9FF3", "000000"},    // 1 - Pink background, Black text
            {"2", "54A0FF", "000000"},    // 2 - Blue background, Black text
            {"3", "5F27CD", "000000"},    // 3 - Purple background, Black text
            {"+", "00D2D3", "000000"},    // Addition - Cyan background, Black text
            {"±", "FF9F43", "000000"},    // Plus/Minus - Yellow Orange background, Black text
            {"0", "FF6348", "000000"},    // 0 - Tomato background, Black text
            {".", "A4B0BE", "000000"},    // Decimal - Light Gray background, Black text
            {"=", "FF3838", "000000"}     // Equals - Bright Red background, Black text
        };
        
        for (String[] buttonInfo : buttons) {
            JButton button = new JButton(buttonInfo[0]);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setBackground(Color.decode("#" + buttonInfo[1]));
            button.setForeground(Color.decode("#" + buttonInfo[2]));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createRaisedBevelBorder());
            
            // Add hover effects
            Color originalColor = button.getBackground();
            button.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    button.setBackground(originalColor.brighter());
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    button.setBackground(originalColor);
                }
                public void mousePressed(java.awt.event.MouseEvent evt) {
                    button.setBackground(originalColor.darker());
                }
                public void mouseReleased(java.awt.event.MouseEvent evt) {
                    button.setBackground(originalColor);
                }
            });
            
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
            new CalculatorApp().setVisible(true);
        });
    }
}
