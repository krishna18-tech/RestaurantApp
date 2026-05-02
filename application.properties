# 🍽️ Restaurant App – KLEF FSAD Exam

> **Spring Boot + JPA** project performing **POST** (Add Restaurant) and **GET** (View Restaurants) operations using MySQL (`fsadexam` database).

---

## 🗂️ Project Structure

```
RestaurantApp/
├── pom.xml
├── db_setup.sql
└── src/main/
    ├── java/com/klef/fsad/exam/
    │   ├── RestaurantAppApplication.java     ← Main Class
    │   ├── model/
    │   │   └── Restaurant.java               ← Entity Class
    │   ├── repository/
    │   │   └── RestaurantRepository.java     ← JPA Repository
    │   ├── service/
    │   │   └── RestaurantService.java        ← Service Layer
    │   └── controller/
    │       └── RestaurantController.java     ← REST Controller
    └── resources/
        └── application.properties            ← DB Configuration
```

---

## 🧩 Entity: `Restaurant`

| Column                | Java Field      | Type        | Notes              |
|-----------------------|-----------------|-------------|--------------------|
| `restaurant_id`       | `restaurantId`  | `int`       | PK · Manual · NOT NULL |
| `restaurant_name`     | `name`          | `String`    | NOT NULL           |
| `restaurant_date`     | `date`          | `LocalDate` |                    |
| `restaurant_status`   | `status`        | `String`    |                    |
| `restaurant_location` | `location`      | `String`    |                    |
| `restaurant_cuisine`  | `cuisine`       | `String`    |                    |
| `restaurant_contact`  | `contact`       | `String`    |                    |
| `restaurant_rating`   | `rating`        | `double`    |                    |
| `restaurant_capacity` | `capacity`      | `int`       |                    |

---

## 🔗 API Endpoints

| Operation | Method | URL | Description |
|-----------|--------|-----|-------------|
| Add Restaurant | `POST` | `/api/restaurants/add` | Insert new restaurant |
| Get All Restaurants | `GET` | `/api/restaurants/getall` | Fetch all restaurants |
| Get by ID | `GET` | `/api/restaurants/get/{id}` | Fetch single restaurant |

---

## 🧪 Postman Testing

### POST – Add Restaurant
- **URL:** `http://localhost:8080/api/restaurants/add`
- **Method:** POST
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
  "restaurantId": 101,
  "name": "Spice Garden",
  "date": "2024-03-11",
  "status": "Open",
  "location": "Hyderabad, Telangana",
  "cuisine": "Indian",
  "contact": "9876543210",
  "rating": 4.5,
  "capacity": 120
}
```
- **Expected Response:**
```
Restaurant Added Successfully! ID: 101
```

### GET – All Restaurants
- **URL:** `http://localhost:8080/api/restaurants/getall`
- **Method:** GET
- **Expected Response:** JSON array of all restaurants

---

## 🚀 How to Run

### 1. Setup MySQL
```sql
CREATE DATABASE fsadexam;
```

### 2. Update Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### 3. Build & Run
```bash
mvn clean install
mvn spring-boot:run
```

### 4. Test in Postman
Use the POST and GET endpoints listed above.

---

## ⚙️ Tech Stack

| Technology       | Version       |
|------------------|---------------|
| Java             | 17            |
| Spring Boot      | 3.2.3         |
| Spring Data JPA  | (included)    |
| MySQL            | 8.x           |
| Maven            | 3.6+          |

---

## 📌 Package: `com.klef.fsad.exam`

---

## 👤 Author

**KLEF Student** — Full Stack Application Development (FSAD) Exam
