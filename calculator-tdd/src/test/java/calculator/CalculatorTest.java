package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void shouldReturnCorrectResultForSimpleExpression() {
        Calculator calculator = new Calculator();
        
        double result = calculator.calculate("2+3*4-6/2");
        
        assertEquals(11.0, result, "The dummy function should return 0 for now");
    }
}
