package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * RestaurantRepository
 * Extends JpaRepository to provide built-in CRUD operations on Restaurant entity.
 * Primary Key type : Integer
 */
@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
    // JpaRepository provides:
    //   save()       → INSERT / UPDATE
    //   findById()   → SELECT by ID
    //   findAll()    → SELECT all records
    //   deleteById() → DELETE by ID
    //   count()      → COUNT all records
}
