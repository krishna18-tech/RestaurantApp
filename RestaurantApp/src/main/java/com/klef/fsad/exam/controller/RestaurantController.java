package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * RestaurantController
 * REST Controller exposing POST and GET endpoints for Restaurant operations.
 *
 * Base URL : http://localhost:8080/api/restaurants
 */
@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    // ══════════════════════════════════════════════════════════════════════════
    //  OPERATION 1 – POST : Add a New Restaurant
    //  URL     : POST http://localhost:8080/api/restaurants/add
    //  Body    : JSON with restaurant details
    // ══════════════════════════════════════════════════════════════════════════
    @PostMapping("/add")
    public ResponseEntity<String> addRestaurant(@RequestBody Restaurant restaurant) {
        try {
            Restaurant saved = restaurantService.addRestaurant(restaurant);
            return new ResponseEntity<>(
                "Restaurant Added Successfully! ID: " + saved.getRestaurantId(),
                HttpStatus.CREATED
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                "Failed to Add Restaurant: " + e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  OPERATION 2 – GET : Retrieve All Restaurants
    //  URL     : GET http://localhost:8080/api/restaurants/getall
    // ══════════════════════════════════════════════════════════════════════════
    @GetMapping("/getall")
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        try {
            List<Restaurant> list = restaurantService.getAllRestaurants();
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  BONUS – GET : Retrieve Restaurant by ID
    //  URL     : GET http://localhost:8080/api/restaurants/get/{id}
    // ══════════════════════════════════════════════════════════════════════════
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getRestaurantById(@PathVariable int id) {
        try {
            Optional<Restaurant> restaurant = restaurantService.getRestaurantById(id);
            if (restaurant.isPresent()) {
                return new ResponseEntity<>(restaurant.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(
                    "No Restaurant found with ID: " + id,
                    HttpStatus.NOT_FOUND
                );
            }
        } catch (Exception e) {
            return new ResponseEntity<>(
                "Error: " + e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
