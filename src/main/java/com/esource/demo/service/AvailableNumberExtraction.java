package com.esource.demo.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class AvailableNumberExtraction {

    public List<Integer> findAvailable(List<List<Integer>> data, int start, int end) {

        if (data == null || data.isEmpty()) {
            return IntStream.rangeClosed(start, end).boxed().collect(Collectors.toList());
        }

        Set<Integer> seen = data.stream()
                .flatMap(List::stream)
                .collect(Collectors.toSet());

        return IntStream.rangeClosed(start, end)
                .parallel()
                .filter(num -> !seen.contains(num))
                .boxed()
                .sorted()
                .collect(Collectors.toList());
    }

}
