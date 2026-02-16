# Alumni LinkedIn Profile Searcher

Spring Boot application to search LinkedIn profiles of alumni using PhantomBuster API.

## Technologies
- Spring Boot 4.0.2
- Java 21
- PostgreSQL / H2
- Spring Data JPA
- Maven

## Setup

### Run with H2 (in-memory database)
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

### Run with PostgreSQL
1. Create database: `CREATE DATABASE alumni_db;`
2. Update credentials in `application-local.properties`
3. Run: `./mvnw spring-boot:run -Dspring-boot.run.profiles=local`

## API Endpoints

### Search Alumni
```
POST /api/alumni/search
Content-Type: application/json

{
  "university": "University Name",
  "designation": "Software Engineer",
  "passoutYear": 2024
}
```

### Get All Alumni
```
GET /api/alumni/all
```

## Testing
```bash
./mvnw test
```

Or import `Alumni_API_Postman_Collection.json` into Postman.
