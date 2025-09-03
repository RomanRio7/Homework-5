package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ParameterizedTests {

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8})
    void isEven(int number) {
        assertTrue(number % 2 == 0, number + " should be even");
    }
}
