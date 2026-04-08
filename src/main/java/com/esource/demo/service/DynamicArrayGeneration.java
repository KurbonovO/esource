package com.esource.demo.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DynamicArrayGeneration {

    private final Random random = new Random();

    public List<List<Integer>> generate(int count, int size, int min, int max) {

        if (count <= 0 || size <= 0 || min > max) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        List<List<Integer>> output = new ArrayList<>();
        int range = max - min + 1;

        for (int i = 0; i < count; i++) {
            if (size > range) {
                output.add(random.ints(size, min, max + 1)
                        .boxed()
                        .collect(Collectors.toList()));
            } else {
                Set<Integer> set = new LinkedHashSet<>();
                while (set.size() < size) {
                    set.add(min + random.nextInt(range));
                }
                output.add(new ArrayList<>(set));
            }
        }
        return output;
    }

}
