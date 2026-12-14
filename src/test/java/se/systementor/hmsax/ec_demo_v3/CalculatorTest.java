package se.systementor.hmsax.ec_demo_v3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private CalculatorAdvanced calculator;

    private final int a = 4;
    private final int b = 2;

    @BeforeEach
    void setUp(){
        calculator = new CalculatorAdvanced();
    }

    @Test
    void multiplyShouldReturn8() {
        int result = calculator.multiply(a, b);
        assertEquals(8, result);
    }


    @Test
    void addShouldReturn6() {
        int result = calculator.add(a,b);
        assertEquals(6,result);

    }

    @Test
    void subtractShouldReturn2() {
        int result = calculator.subtract(a,b);
        assertEquals(2,result);
    }

    @Test
    void divideShouldReturn2() {
        int result = calculator.divide(a,b);
        assertEquals(2,result);
    }

    @Test
    void divideByZeroThrowsError(){
        assertThrows(ArithmeticException.class, () -> calculator.divide(5,0));
    }

}
