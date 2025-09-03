package com.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class LifecycleTest {

    @BeforeAll
    static void beforeAll() {
        System.out.println("BeforeAll");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("BeforeEach");
    }

    @Test
    void equalityTest() {
        int expected = 4;
        int actual = 2 + 2;
        assertEquals(expected, actual);
    }

    @Test
    void booleanTests() {
        int even = 2;
        int odd = 3;
        assertTrue(even % 2 == 0, "even should be divisible by 2");
        assertFalse(odd % 2 == 0, "odd should not be divisible by 2");
    }

    @Test
    void exceptionTest() {
        assertThrows(NumberFormatException.class, () -> Integer.parseInt("not-a-number"));
    }

    @AfterEach
    void afterEach() {
        System.out.println("AfterEach");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("AfterAll");
    }
}