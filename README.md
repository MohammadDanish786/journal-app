# Journal App

Spring Boot REST API for a personal journal. Users register, authenticate with HTTP Basic Auth, and manage private journal entries stored in MongoDB Atlas.

## Tech stack

- Java 8+ (tested with Java 17)
- Spring Boot 2.7
- Spring Security + BCrypt
- MongoDB Atlas
- Maven

## Setup

1. Clone the repository.
2. Copy the config template and add your MongoDB credentials:

   ```bash
   cp journalApp/src/main/resources/application.properties.example journalApp/src/main/resources/application.properties
   ```

3. Edit `application.properties` with your MongoDB Atlas connection string.

4. Run from the `journalApp` folder:

   ```bash
   cd journalApp
   mvn spring-boot:run
   ```

The API runs at `http://localhost:8081`.

## API overview

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/public/create-user` | No | Register user |
| POST | `/user` | No* | Create user |
| PUT | `/user` | Yes | Update profile |
| DELETE | `/user` | Yes | Delete account |
| GET | `/journal` | Yes | List entries |
| POST | `/journal` | Yes | Create entry |
| GET | `/journal/id/{id}` | Yes | Get one entry |
| PUT | `/journal/id/{id}` | Yes | Update entry |
| DELETE | `/journal/id/{id}` | Yes | Delete entry |

\* Depends on Spring Security configuration.

## License

Personal learning project.
