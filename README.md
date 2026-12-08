# Property Management API

A Java 21 and Spring Boot REST API for managing property listings. It stores listings in PostgreSQL and validates the data sent when a listing is created or updated.

## Run locally

You need JDK 21 and Docker with the Compose plugin. The repository includes Maven Wrapper.

1. Start PostgreSQL from the project directory.

   ```sh
   docker compose up -d
   ```

2. Run the application.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   On macOS or Linux, run `sh ./mvnw spring-boot:run`.

3. Check that the API is running at [localhost:8080/properties](http://localhost:8080/properties). An empty database returns `[]`.

The Compose file starts PostgreSQL on port `5432` and creates the `propertydb` database. Hibernate initializes the schema at application startup. Run `docker compose stop` when you finish to stop the database and keep its data.

Use [Swagger UI](http://localhost:8080/swagger-ui/index.html) to try the endpoints in your browser. The [OpenAPI document](http://localhost:8080/v3/api-docs) is also available as JSON.

## Endpoints

| Method | Path | Action | Success |
| --- | --- | --- | --- |
| POST | `/properties` | Create a listing | `201 Created` |
| GET | `/properties` | List all properties | `200 OK` |
| GET | `/properties/{id}` | Get a listing by ID | `200 OK` |
| PUT | `/properties/{id}` | Update a listing | `200 OK` |
| DELETE | `/properties/{id}` | Delete a listing | `204 No Content` |

Send the following JSON to `POST /properties` with `Content-Type: application/json`. The update endpoint accepts the same fields.

```json
{
  "title": "Apartment in Warsaw",
  "description": "Two-room apartment with a balcony",
  "price": 750000,
  "area": 54.5,
  "rooms": 2,
  "floor": 3,
  "yearBuilt": 2018,
  "available": true
}
```

`floor` and `yearBuilt` are optional. Invalid input returns `400 Bad Request` with details by field. Requests for an unknown listing ID return `404 Not Found`.

## Tests

Start PostgreSQL before running the full suite. The application context test connects to the database.

```powershell
.\mvnw.cmd test
```

On macOS or Linux, run `sh ./mvnw test`. The service unit tests use Mockito.
