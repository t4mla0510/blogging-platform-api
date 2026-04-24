# Blog REST API

A simple Blog REST API built with Spring Boot 4.0.6 and Java 21.

## Tech Stack

- **Spring Boot 4.0.6** - Application framework
- **Java 21** - Programming language
- **Spring Data JPA** - Database access
- **MySQL** - Relational database
- **SpringDoc OpenAPI 3.0.2** - API documentation (Swagger UI)
- **Jakarta Validation** - Input validation

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/posts` | Create a new post |
| `GET` | `/posts` | Get all posts (optional: `?term=xxx` to search) |
| `GET` | `/posts/{id}` | Get a post by ID |
| `PUT` | `/posts/{id}` | Update a post |
| `DELETE` | `/posts/{id}` | Delete a post |

## Project Structure

```
src/main/java/com/example/blog/
├── BlogApplication.java        # Main entry point
├── controller/
│   └── PostController.java      # REST endpoints
├── dto/
│   └── PostRequest.java         # Request validation
├── exception/
│   └── GlobalExceptionHandler.java  # Error handling
├── model/
│   └── Post.java                # Entity (JPA)
├── repository/
│   └── PostRepository.java      # Data access
└── service/
    └── PostService.java         # Business logic
```

## How to Run

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run
```

The server starts at **http://localhost:8000**

## Documentation

- Swagger UI: http://localhost:8000/swagger-ui.html

## API Examples

### Create Post

```bash
curl -X POST http://localhost:8000/posts \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Hello World",
    "content": "This is my first post",
    "category": "Tech",
    "tags": ["java", "spring"]
  }'
```

### Get All Posts with Search

```bash
curl http://localhost:8000/posts?term=hello
```

### Get Single Post

```bash
curl http://localhost:8000/posts/1
```

### Update Post

```bash
curl -X PUT http://localhost:8000/posts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Title",
    "content": "Updated content",
    "category": "Updated",
    "tags": ["updated"]
  }'
```

### Delete Post

```bash
curl -X DELETE http://localhost:8000/posts/1
```

## Database Configuration

- **Database**: MySQL
- **JDBC URL**: `jdbc:mysql://localhost:3306/blogdb`

## Roadmap Backend Project
Link: https://roadmap.sh/projects/blogging-platform-api