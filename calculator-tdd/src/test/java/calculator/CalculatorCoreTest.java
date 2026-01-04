package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatorCoreTest {

    private final CalculatorCore calculator = new CalculatorCore();

    @Test
    void shouldCalculateSimpleAddition() {
        double result = calculator.calculate("1+2");
        assertEquals(3.0, result, "Simple addition should return correct result");
    }

    @Test
    void shouldCalculateSimpleSubtraction() {
        double result = calculator.calculate("5-2");
        assertEquals(3.0, result, "Simple subtraction should return correct result");
    }

    @Test
    void shouldCalculateSimpleMultiplication() {
        double result = calculator.calculate("2*3");
        assertEquals(6.0, result, "Simple multiplication should return correct result");
    }

    @Test
    void shouldCalculateSimpleDivision() {
        double result = calculator.calculate("6/3");
        assertEquals(2.0, result, "Simple division should return correct result");
    }

    @Test
    void shouldRespectOperationPrecedence() {
        double result = calculator.calculate("2+3*5");
        assertEquals(17.0, result, "Operation precedence should be respected");
    }

    @Test
    void shouldHandleMultipleOperations() {
        double result = calculator.calculate("2+3*10.5-6/2");
        assertEquals(30.5, result, "Multiple operations should be calculated correctly");
    }

    @Test
    void shouldHandleComplexOperations() {
        double result = calculator.calculate("5*2+10/2-3");
        assertEquals(12.0, result, "Complex operations should be calculated correctly");
    }

    @Test
    void shouldHandleNegativeNumbers() {
        double result = calculator.calculate("3*-2");
        assertEquals(-6.0, result);
        assertEquals(1.0, calculator.calculate("-2+3"));
        assertEquals(-1.0, calculator.calculate("5+-6"));

    }

}
