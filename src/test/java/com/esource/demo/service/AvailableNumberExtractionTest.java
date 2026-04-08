package com.esource.demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class AvailableNumberExtractionTest {

    private AvailableNumberExtraction availableNumberExtraction;

    @BeforeEach
    void setUp() {

        availableNumberExtraction = new AvailableNumberExtraction();
    }

    @Test
    void test1() {

        List<List<Integer>> values = List.of(
                List.of(1, 2),
                List.of(4, 5)
        );

        List<Integer> result = availableNumberExtraction.findAvailable(values, 1, 6);

        assertThat(result).containsExactly(3, 6);
    }

    @Test
    void test2() {

        List<Integer> result = availableNumberExtraction.findAvailable(List.of(), 10, 12);

        assertThat(result).containsExactly(10, 11, 12);
    }

    @Test
    void test3() {

        List<List<Integer>> values = List.of(List.of(1, 2, 3));

        List<Integer> result = availableNumberExtraction.findAvailable(values, 1, 3);

        assertThat(result).isEmpty();
    }
}
