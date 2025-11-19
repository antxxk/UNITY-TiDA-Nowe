package org;

import org.example.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void testSum() {
        Calculator c = new Calculator();
        assertEquals(5.0, c.sum(2.0, 3.0));
    }

    @Test
    void testDivide() {
        Calculator c = new Calculator();
        assertEquals(2.5, c.divide(5.0, 2.0));
    }

    @Test
    void testDivideByZero() {
        Calculator c = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> c.divide(5.0, 0));
    }
}
