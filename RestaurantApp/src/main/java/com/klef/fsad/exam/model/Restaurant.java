package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Restaurant Entity Class
 * Table  : restaurant
 * DB     : fsadexam
 * Note   : Restaurant ID is provided MANUALLY (not auto-generated) and must NOT be null.
 */
@Entity
@Table(name = "restaurant")
public class Restaurant {

    // ── Primary Key (Manual – provided by user, NOT auto-generated) ──────────────
    @Id
    @Column(name = "restaurant_id", nullable = false)
    private int restaurantId;

    // ── Core Attributes ───────────────────────────────────────────────────────────
    @Column(name = "restaurant_name", nullable = false, length = 100)
    private String name;

    @Column(name = "restaurant_date")
    private LocalDate date;

    @Column(name = "restaurant_status", length = 50)
    private String status;

    // ── Additional Relevant Attributes ────────────────────────────────────────────
    @Column(name = "restaurant_location", length = 150)
    private String location;

    @Column(name = "restaurant_cuisine", length = 100)
    private String cuisine;

    @Column(name = "restaurant_contact", length = 15)
    private String contact;

    @Column(name = "restaurant_rating")
    private double rating;

    @Column(name = "restaurant_capacity")
    private int capacity;

    // ── Default Constructor ────────────────────────────────────────────────────────
    public Restaurant() {
        super();
    }

    // ── Parameterised Constructor ──────────────────────────────────────────────────
    public Restaurant(int restaurantId, String name, LocalDate date, String status,
                      String location, String cuisine, String contact,
                      double rating, int capacity) {
        this.restaurantId = restaurantId;
        this.name         = name;
        this.date         = date;
        this.status       = status;
        this.location     = location;
        this.cuisine      = cuisine;
        this.contact      = contact;
        this.rating       = rating;
        this.capacity     = capacity;
    }

    // ── Getters & Setters ──────────────────────────────────────────────────────────
    public int getRestaurantId() { return restaurantId; }
    public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
}
