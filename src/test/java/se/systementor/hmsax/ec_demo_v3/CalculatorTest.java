package se.systementor.hmsax.ec_demo_v3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private CalculatorAdvanced calculator;

    private final int a = 2;
    private final int b = 4;

    @BeforeEach
    void setUp(){
        calculator = new CalculatorAdvanced();
    }

    @Test
    void multiplyShouldReturn8() {
        int result = calculator.multiply(a, b);
        assertEquals(8, result);
    }


    //skriver massa tester

}
