package com.demo.order_service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PriceCalculatorTest {
    
    @Test
    void totalIsCorrect() {
        assertEquals(200, new PriceCalculator().total(100, 2));
    }

}
