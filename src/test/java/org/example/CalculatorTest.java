package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorTest
{
    private Calculator calculator;

    @BeforeEach
    void setUp()
    {
        calculator = new Calculator();
    }

    @Test
    void test_Pos_Add1()
    {
        assertEquals(15, calculator.add(7, 8));
    }

    @Test
    void test_Pos_Add2()
    {
        assertEquals(19, calculator.add(7, 2));
    }

    @Test
    void test_Neg_Add1() {
        assertEquals(-9, calculator.add(-3, -6));
    }

    @Test
    void test_Neg_Add2() {
        assertEquals(-1, calculator.add(-8, -6));
    }

    @Test
    void testZeroPos_Pass()
    {
        assertEquals(8, calculator.add(0, 8));
    }

    @Test
    void testZeroPos_Fail()
    {
        assertEquals(5, calculator.add(0, 4));
    }

    @Test
    void testZeroNeg_Pass()
    {
        assertEquals(-9, calculator.add(0, -9));
    }

    @Test
    void testZeroNeg_Fail()
    {
        assertEquals(-4, calculator.add(0, -3));
    }

    @Test
    void testAdd3()
    {
        int sum1 = calculator.add(8, 7);
        int sum2 = calculator.add(10, 5);
        assertTrue(sum1 == sum2);
    }

    @Test
    void testAdd4() {
        int sum1 = calculator.add(3, 8);
        int sum2 = calculator.add(10, 3);
        assertFalse(sum1 == sum2);
    }

    @Test
    void testAdd5()
    {
        int result = calculator.add(4, 5);
        assertNotEquals(10, result);
    }
}
