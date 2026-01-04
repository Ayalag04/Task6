package calculator;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class CalculatorValidatorTest {

    private final CalculatorValidator validator = new CalculatorValidator();

    @Test
    void shouldRemoveWhitespaces() {
        String input = " 1 + 2 ";
        String result = validator.removeWhitespaces(input);
        assertEquals("1+2", result, "Whitespace should be removed from input string");
    }

    @Test
    void shouldThrowExceptionOnDivisionByZero() {
        ArithmeticException exception = assertThrows(
            ArithmeticException.class,
            () -> validator.checkDivision(5, 0),
            "Division by zero should throw ArithmeticException"
        );
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @Test
    void shouldAllowDivisionWithNonZero() {
        assertDoesNotThrow(() -> validator.checkDivision(10, 2));
    }
}
