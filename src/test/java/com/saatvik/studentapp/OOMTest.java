package com.saatvik.studentapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class OOMTest {

    private static final List<byte[]> memory = new ArrayList<>();

    @Test
    void shouldSimulateOutOfMemory() {

        int i = 0;
        while (i<1) {
            memory.add(new byte[1024 * 1024]); // 1 MB
            i++;
        }
    }
}