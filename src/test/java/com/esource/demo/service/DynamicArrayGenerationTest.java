package com.esource.demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DynamicArrayGenerationTest {

    private DynamicArrayGeneration dynamicArrayGeneration;

    @BeforeEach
    void setUp() {

        dynamicArrayGeneration = new DynamicArrayGeneration();
    }

    @Test
    void test1() {

        int count = 3;
        int size = 5;

        List<List<Integer>> result = dynamicArrayGeneration.generate(count, size, 1, 10);

        assertThat(result).hasSize(count);
        assertThat(result).allSatisfy(innerList -> {
            assertThat(innerList).hasSize(size);
            assertThat(innerList).allMatch(val -> val >= 1 && val <= 10);
        });
    }

    @Test
    void test2() {

        List<List<Integer>> result = dynamicArrayGeneration.generate(1, 5, 1, 2);

        assertThat(result.get(0)).hasSize(5);
        assertThat(result.get(0)).allMatch(val -> val == 1 || val == 2);
    }

    @Test
    void test3() {

        assertThatThrownBy(() -> dynamicArrayGeneration.generate(0, 5, 1, 10))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> dynamicArrayGeneration.generate(5, 5, 10, 1))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
