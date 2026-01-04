package calculator;

public class CalculatorValidator {

    public static String removeWhitespaces(String input) {
        if (input == null) {
            return "";
        }
        return input.replaceAll("\\s+", "");
    }

    public static void checkDivision(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
    }

    public static boolean validateExpression(String expr) {
        String cleanExpr = removeWhitespaces(expr);
        return !cleanExpr.isEmpty();
    }
}
