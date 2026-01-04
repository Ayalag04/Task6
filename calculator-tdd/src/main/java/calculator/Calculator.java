package calculator;

public class Calculator {

    private final CalculatorCore core;

    public Calculator() {
        this.core = new CalculatorCore();
    }

    public double calculate(String expression) {

        if (!CalculatorValidator.validateExpression(expression)) {
            throw new IllegalArgumentException("Invalid expression");
        }

        String cleanedExpression = CalculatorValidator.removeWhitespaces(expression);

        return core.calculate(cleanedExpression);
    }
}
