package com.esource.demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class PrimeNumberAnalysisTest {

    private PrimeNumberAnalysis primeNumberAnalysis;

    @BeforeEach
    void setUp() {

        primeNumberAnalysis = new PrimeNumberAnalysis();
    }

    @Test
    void Test1() {

        List<Integer> values = List.of(4, 11, 15, 13, 20);

        Optional<Integer> result = primeNumberAnalysis.largestPrime(values);

        assertThat(result).hasValue(13);
    }

    @Test
    void Test2() {

        List<Integer> values = List.of(-5, 0, 1, 2);

        Optional<Integer> result = primeNumberAnalysis.largestPrime(values);

        assertThat(result).hasValue(2);
    }

    @Test
    void Test3() {

        List<Integer> values = List.of(4, 6, 8, 9, 10);

        Optional<Integer> result = primeNumberAnalysis.largestPrime(values);

        assertThat(result).isEmpty();
    }

    @Test
    void Test4() {

        assertThat(primeNumberAnalysis.largestPrime(null)).isEmpty();
        assertThat(primeNumberAnalysis.largestPrime(List.of())).isEmpty();
    }

}
