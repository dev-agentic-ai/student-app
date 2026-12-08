package com.saatvik.studentapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class StudentAppApplicationTests {

    @Test
    void contextLoads() {
    }

//    private static final AtomicInteger attempts = new AtomicInteger(0);
//    @Test
//    void shouldReturnExpectedResponse() {
//
//        int attempt = attempts.incrementAndGet();
//
//        System.out.println("Test execution: " + attempt);
//
//        String response = attempt == 1 ? "FAILURE" : "SUCCESS";
//
//        assertEquals("SUCCESS", response);
//    }


}
