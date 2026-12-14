package com.example.Devopscie_2;





import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    void testAdd() {
        assertEquals(8, calc.add(5, 3));
    }

    @Test
    void testAddZero() {
        assertEquals(5, calc.add(5, 0));
    }

    @Test
    void testSubtract() {
        assertEquals(5, calc.subtract(10, 5));
    }

    @Test
    void testSubtractZero() {
        assertEquals(0, calc.subtract(5, 5));
    }

    @Test
    void testNegativeNumbers() {
        assertEquals(-15, calc.subtract(-10, 5));
    }

    @Test
    void testAddNegativeNumbers() {
        assertEquals(-8, calc.add(-5, -3));
    }

    @Test
    void testBoundaryValues() {
        assertEquals(Integer.MAX_VALUE, calc.add(Integer.MAX_VALUE, 0));
    }

    @Test
    void testBoundarySubtract() {
        assertEquals(Integer.MIN_VALUE, calc.subtract(Integer.MIN_VALUE, 0));
    }
}