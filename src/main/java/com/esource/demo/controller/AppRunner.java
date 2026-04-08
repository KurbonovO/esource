package com.esource.demo.controller;

import com.esource.demo.config.AppConfig;
import com.esource.demo.service.DynamicArrayGeneration;
import com.esource.demo.service.AvailableNumberExtraction;
import com.esource.demo.service.PrimeNumberAnalysis;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AppRunner implements CommandLineRunner {

    private final AppConfig appConfig;
    private final DynamicArrayGeneration dynamicArrayGeneration;
    private final AvailableNumberExtraction availableNumberExtraction;
    private final PrimeNumberAnalysis primeNumberAnalysis;

    public AppRunner(AppConfig appConfig,
                     DynamicArrayGeneration dynamicArrayGeneration,
                     AvailableNumberExtraction availableNumberExtraction,
                     PrimeNumberAnalysis primeNumberAnalysis) {

        this.appConfig = appConfig;
        this.dynamicArrayGeneration = dynamicArrayGeneration;
        this.availableNumberExtraction = availableNumberExtraction;
        this.primeNumberAnalysis = primeNumberAnalysis;
    }

    @Override
    public void run(String... args) {

        int count = appConfig.getNumArrays();
        int size = appConfig.getArraySize();
        int min = appConfig.getRangeMin();
        int max = appConfig.getRangeMax();

        System.out.printf("Arrays: %d Size: %d Range: [%d, %d]",
                count, size, min, max);
        System.out.println("-------");

        List<List<Integer>> arrays = dynamicArrayGeneration.generate(count, size, min, max);
        System.out.println("Dynamic Array Generation");
        for (int i = 0; i < arrays.size(); i++) {
            System.out.printf("  Array %d: %s%n", i + 1, arrays.get(i));
        }

        List<Integer> available = availableNumberExtraction.findAvailable(arrays, min, max);
        System.out.println("Available Number Extraction");
        if (available.isEmpty()) {
            System.out.println("its emty");
        } else {
            System.out.printf("available numbers: %s%n", available);
        }

        Optional<Integer> largestPrime = primeNumberAnalysis.largestPrime(available);
        System.out.println("Prime Number Analysis");
        largestPrime.ifPresentOrElse(
                p -> System.out.printf("%d%n", p),
                () -> System.out.println("No primes found")
        );
    }

}
