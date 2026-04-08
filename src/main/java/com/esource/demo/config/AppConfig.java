package com.esource.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${arrays:5}")
    private int numArrays;

    @Value("${size:21}")
    private int arraySize;

    @Value("${min:0}")
    private int rangeMin;

    @Value("${max:25}")
    private int rangeMax;

    public int getNumArrays() {

        return numArrays;
    }

    public int getArraySize() {

        return arraySize;
    }

    public int getRangeMin() {

        return rangeMin;
    }

    public int getRangeMax() {

        return rangeMax;
    }

}
