-- ============================================================
--  KLEF FSAD EXAM – Spring Boot JPA Restaurant Project
--  Database Setup Script
-- ============================================================

CREATE DATABASE IF NOT EXISTS fsadexam;
USE fsadexam;

CREATE TABLE IF NOT EXISTS restaurant (
    restaurant_id       INT           NOT NULL,
    restaurant_name     VARCHAR(100)  NOT NULL,
    restaurant_date     DATE,
    restaurant_status   VARCHAR(50),
    restaurant_location VARCHAR(150),
    restaurant_cuisine  VARCHAR(100),
    restaurant_contact  VARCHAR(15),
    restaurant_rating   DOUBLE        DEFAULT 0.0,
    restaurant_capacity INT           DEFAULT 0,
    PRIMARY KEY (restaurant_id)
);

SHOW TABLES;
DESCRIBE restaurant;
