package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParallelSampleTest {

    @Test
    void slowTest1() throws InterruptedException {
        System.out.println("slowTest1 thread: " + Thread.currentThread().getName());
        Thread.sleep(500);
        assertTrue(true);
    }

    @Test
    void slowTest2() throws InterruptedException {
        System.out.println("slowTest2 thread: " + Thread.currentThread().getName());
        Thread.sleep(500);
        assertTrue(true);
    }
}
