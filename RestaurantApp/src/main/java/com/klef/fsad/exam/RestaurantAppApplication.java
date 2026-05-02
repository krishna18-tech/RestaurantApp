package com.klef.fsad.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * RestaurantAppApplication
 * Main entry point for the Spring Boot application.
 *
 * Package  : com.klef.fsad.exam
 * Database : fsadexam
 */
@SpringBootApplication
public class RestaurantAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantAppApplication.class, args);
        System.out.println("====================================================");
        System.out.println("  RestaurantApp is Running!                         ");
        System.out.println("  Base URL : http://localhost:8080/api/restaurants  ");
        System.out.println("====================================================");
    }
}
