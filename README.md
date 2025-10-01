# Spring Boot Book API

A simple REST API for managing a book catalog with full CRUD operations, built with Spring Boot, JPA, and H2 database.

## Why This Project?

This project demonstrates proficiency in Java and Spring Boot as part of a career transition from .NET to Java development. It showcases:

- RESTful API design with proper HTTP methods and status codes
- Spring Boot framework fundamentals
- JPA/Hibernate for data persistence
- Automated testing with JUnit 5 and MockMvc
- Clean architecture with layered design (Controller → Service → Repository)

## Prerequisites

- **Java 17+** (JDK 17 or higher)
- **Maven 3.8+** (or use the included Maven Wrapper `./mvnw`)

## Quick Start

### 1. Clone the Repository

```bash
git clone <repository-url>
cd book-api-demo
```

### 2. Run the Application

```bash
./mvnw spring-boot:run
```

The application will start on **http://localhost:8080**

### 3. Run Tests

```bash
./mvnw test
```

All tests should pass with a 100% success rate.

## API Endpoints

### Create a Book
**POST** `/api/books`

```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Dune","author":"Frank Herbert"}'
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "title": "Dune",
  "author": "Frank Herbert"
}
```

### Get All Books
**GET** `/api/books`

```bash
curl http://localhost:8080/api/books
```

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "title": "Dune",
    "author": "Frank Herbert"
  }
]
```

### Get Book by ID
**GET** `/api/books/{id}`

```bash
curl http://localhost:8080/api/books/1
```

**Response:** `200 OK` (or `404 Not Found` if book doesn't exist)
```json
{
  "id": 1,
  "title": "Dune",
  "author": "Frank Herbert"
}
```

### Update a Book
**PUT** `/api/books/{id}`

```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Dune Messiah","author":"Frank Herbert"}'
```

**Response:** `200 OK` (or `404 Not Found` if book doesn't exist)
```json
{
  "id": 1,
  "title": "Dune Messiah",
  "author": "Frank Herbert"
}
```

### Delete a Book
**DELETE** `/api/books/{id}`

```bash
curl -X DELETE http://localhost:8080/api/books/1
```

**Response:** `204 No Content` (or `404 Not Found` if book doesn't exist)

## Example Workflow

Here's a complete workflow demonstrating all CRUD operations:

```bash
# 1. Create a book
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Dune","author":"Frank Herbert"}'
# Response: {"id":1,"title":"Dune","author":"Frank Herbert"}

# 2. List all books
curl http://localhost:8080/api/books
# Response: [{"id":1,"title":"Dune","author":"Frank Herbert"}]

# 3. Get book by ID
curl http://localhost:8080/api/books/1
# Response: {"id":1,"title":"Dune","author":"Frank Herbert"}

# 4. Update the book title
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Dune Messiah","author":"Frank Herbert"}'
# Response: {"id":1,"title":"Dune Messiah","author":"Frank Herbert"}

# 5. Delete the book
curl -X DELETE http://localhost:8080/api/books/1
# Response: 204 No Content

# 6. Verify deletion (should return 404)
curl http://localhost:8080/api/books/1
# Response: 404 Not Found
```

## Tech Stack

- **Java 17 LTS** - Programming language
- **Spring Boot 3.2.0** - Application framework
- **Maven** - Build tool and dependency management
- **Spring Data JPA** - Data access layer
- **Hibernate** - JPA implementation
- **H2 Database** - In-memory database for development and testing
- **JUnit 5** - Testing framework
- **MockMvc** - Spring MVC testing support
- **Jackson** - JSON serialization/deserialization

## Project Structure

```
book-api-demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/bookapi/
│   │   │   ├── BookApiApplication.java       # Main application class
│   │   │   ├── controller/
│   │   │   │   └── BookController.java       # REST endpoints
│   │   │   ├── service/
│   │   │   │   └── BookService.java          # Business logic
│   │   │   ├── repository/
│   │   │   │   └── BookRepository.java       # Data access
│   │   │   └── model/
│   │   │       └── Book.java                 # JPA entity
│   │   └── resources/
│   │       └── application.properties        # Configuration
│   └── test/
│       └── java/com/example/bookapi/
│           └── BookApiTests.java             # Integration tests
├── pom.xml                                   # Maven configuration
└── README.md                                 # This file
```

## Features

- ✅ Full CRUD operations (Create, Read, Update, Delete)
- ✅ RESTful API design with proper HTTP methods and status codes
- ✅ Input validation with Bean Validation
- ✅ JPA/Hibernate for database operations
- ✅ H2 in-memory database (auto-configured)
- ✅ Comprehensive integration tests
- ✅ Clean layered architecture
- ✅ Constructor-based dependency injection

## Testing

The project includes comprehensive integration tests covering:

1. **Create and List** - POST a book, then GET all books
2. **Get Non-Existent Book** - Verify 404 handling
3. **Full CRUD Flow** - Complete lifecycle test

Run tests with:
```bash
./mvnw test
```

Expected output:
```
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Notes

- The H2 database is in-memory and resets on each application restart
- The application uses Spring Boot DevTools for automatic restart during development
- All endpoints return JSON responses
- Validation errors return 400 Bad Request with error details

## License

This is a demonstration project for portfolio purposes.
