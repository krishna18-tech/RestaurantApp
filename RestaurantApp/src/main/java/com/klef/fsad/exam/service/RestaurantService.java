package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * RestaurantService
 * Business logic layer between Controller and Repository.
 */
@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    // ── Operation 1 : ADD Restaurant (POST) ───────────────────────────────────────
    public Restaurant addRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    // ── Operation 2 : GET All Restaurants ────────────────────────────────────────
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    // ── GET Restaurant by ID ──────────────────────────────────────────────────────
    public Optional<Restaurant> getRestaurantById(int id) {
        return restaurantRepository.findById(id);
    }
}
