# Cricket Player Management API

![Java](https://img.shields.io/badge/Java-21-blue)  
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-green)  
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)  

A RESTful API built with **Spring Boot** and **PostgreSQL** to manage cricket players, demonstrating core backend development and database integration skills.

---

## Features
- Full CRUD operations for cricket players (Create, Read, Update, Delete)
- REST endpoints using Spring Web (`/player`, `/player/{id}`)
- PostgreSQL integration with `JdbcTemplate` (manual SQL queries)
- Proper logging and error handling
- Tested using Postman

---

## Tech Stack
- **Backend:** Java 21, Spring Boot 3  
- **Database:** PostgreSQL  
- **Build Tool:** Maven  

---

## API Endpoints

### Get All Players
```http
GET /player
```

### Get Player by ID
```http
GET /player/{id}
```

### Add New Player
```http
POST /player
```

### Update Player by ID
```http
PUT /player/{id}
```

### Delete Player by ID
```http
DELETE /player/{id}
```

---

## Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/badrinath-26/cricket-player-api.git
cd cricket-player-api
```

### 2. Configure Database
Make sure **PostgreSQL** is installed and running.

Create a database (example: `cricket_db`):
```sql
CREATE DATABASE cricket_db;
```

Update `src/main/resources/application.properties` with your PostgreSQL credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/cricket_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run the Application
Using Maven:
```bash
mvn spring-boot:run
```

The API will start at:
`http://localhost:8080`

---

## Testing
You can use **Postman** or **cURL** to test the endpoints:

- `GET http://localhost:8080/player`  
- `POST http://localhost:8080/player` (with JSON body for new player)  
- `PUT http://localhost:8080/player/{id}`  
- `DELETE http://localhost:8080/player/{id}`  

---

## Future Enhancements
- Add Swagger/OpenAPI documentation  
- Add validation and custom error responses  
- Deploy to cloud (Heroku / Render)  
