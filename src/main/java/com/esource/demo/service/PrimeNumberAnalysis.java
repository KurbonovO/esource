package com.esource.demo.service;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class PrimeNumberAnalysis {

    public Optional<Integer> largestPrime(List<Integer> values) {

        if (values == null || values.isEmpty()) {
            return Optional.empty();
        }
        return values.stream()
                .sorted(Comparator.reverseOrder())
                .filter(this::ifPrime)
                .findFirst();
    }

    private boolean ifPrime(int num) {

        if (num < 2) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

}
