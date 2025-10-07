package calculator;

public class calculator_logic {
    private double num1 = 0;
    private double num2 = 0;
    private char operator = ' ';
    private boolean startNewNumber = true;

    public String process(String input, String currentText) {
        switch (input) {
            case "C":
                num1 = num2 = 0;
                operator = ' ';
                startNewNumber = true;
                return "";

            case "+":
            case "-":
            case "×":
            case "÷":
                num1 = Double.parseDouble(currentText);
                operator = input.charAt(0);
                startNewNumber = true;
                return currentText;

            case "=":
                num2 = Double.parseDouble(currentText);
                double result = calculate();
                startNewNumber = true;
                return String.valueOf(result);

            default:
                if (startNewNumber) {
                    startNewNumber = false;
                    return input;
                } else {
                    return currentText + input;
                }
        }
    }

    private double calculate() {
        switch (operator) {
            case '+': return num1 + num2;
            case '-': return num1 - num2;
            case '×': return num1 * num2;
            case '÷': return num2 != 0 ? num1 / num2 : 0;
            default: return num2;
        }
    }
}
