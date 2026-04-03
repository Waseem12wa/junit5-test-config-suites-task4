package com.assignment.task4.fast;

import com.assignment.task4.service.CalculatorService;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Tag("fast")
class CalculatorFastTest {

    private final CalculatorService service = new CalculatorService();

    @Test
    void should_addNumbers_when_validInputsProvided() {
        assertEquals(9, service.add(4, 5));
    }

    @Test
    void should_subtractNumbers_when_validInputsProvided() {
        assertEquals(1, service.subtract(4, 3));
    }

    @ParameterizedTest(name = "{0} * {1} = {2}")
    @CsvSource({"2,3,6", "5,4,20", "7,0,0"})
    void should_multiplyNumbers_when_parameterizedDataProvided(int a, int b, int expected) {
        assertEquals(expected, service.multiply(a, b));
    }

    @Test
    void should_throwException_when_dividingByZero() {
        assertThrows(IllegalArgumentException.class, () -> service.divide(10, 0));
    }
}
