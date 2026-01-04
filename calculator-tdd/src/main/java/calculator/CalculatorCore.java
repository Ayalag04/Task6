package calculator;

import java.util.Stack;

public class CalculatorCore {

    public double calculate(String expression) {
        Stack<Double> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();
        int i = 0;

        while (i < expression.length()) {
            char ch = expression.charAt(i);

            // Handle numbers (including negative numbers)
            if (Character.isDigit(ch) || (ch == '-' && isUnaryMinus(expression, i))) {
                StringBuilder sb = new StringBuilder();

                if (ch == '-') {
                    sb.append(ch);
                    i++;
                }

                while (i < expression.length() &&
                        (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    sb.append(expression.charAt(i));
                    i++;
                }

                numbers.push(Double.parseDouble(sb.toString()));
                continue;
            }

            // Handle operators
            if (isOperator(ch)) {
                while (!operators.isEmpty() &&
                        precedence(operators.peek()) >= precedence(ch)) {
                    computeTop(numbers, operators);
                }
                operators.push(ch);
            }

            i++;
        }

        while (!operators.isEmpty()) {
            computeTop(numbers, operators);
        }

        return numbers.pop();
    }

    private boolean isUnaryMinus(String expression, int index) {
        if (index == 0) {
            return true;
        }
        char prev = expression.charAt(index - 1);
        return isOperator(prev);
    }

    private boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    private int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    private void computeTop(Stack<Double> numbers, Stack<Character> operators) {
        double b = numbers.pop();
        double a = numbers.pop();
        char op = operators.pop();

        switch (op) {
            case '+':
                numbers.push(a + b);
                break;
            case '-':
                numbers.push(a - b);
                break;
            case '*':
                numbers.push(a * b);
                break;
            case '/':
                numbers.push(a / b);
                break;
        }
    }
}
