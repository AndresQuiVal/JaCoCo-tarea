package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    void testAdd() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(0, calc.add(-1, 1));
        assertEquals(0, calc.add(0, 0));
    }

    @Test
    void testSubtract() {
        assertEquals(2, calc.subtract(5, 3));
        assertEquals(-2, calc.subtract(3, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(6, calc.multiply(2, 3));
        assertEquals(-6, calc.multiply(-2, 3));
    }

    @Test
    void testDivide() {
        assertEquals(3.0, calc.divide(6, 2));
        assertThrows(IllegalArgumentException.class, () -> calc.divide(5, 0));
    }

    @Test
    void testPower() {
        assertEquals(8, calc.power(2, 3));
        assertEquals(1, calc.power(5, 0));
    }
   
    @Test
    void testDivideDecimals() {
        assertEquals(2.5, calc.divide(5, 2), 0.001);
    }
    
    @Test
    void testIsPositive() {
        assertTrue(calc.isPositive(5));
        assertFalse(calc.isPositive(-3));
        assertNull(calc.isPositive(0)); // Nueva prueba
    }
}
