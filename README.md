# Java API

Simple Java 17+ Spring Boot API for managing users and their addresses.

## Requirements

- Java 17 or newer
- Maven 3.9 or newer

## Run

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

## Endpoints

### Users

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/api/users` | Get user list |
| `GET` | `/api/users/{id}` | Get one user |
| `POST` | `/api/users` | Create new user |
| `PUT` | `/api/users/{id}` | Update user details |

Example user body:

```json
{
  "firstName": "Jamie",
  "lastName": "Rivera",
  "email": "jamie.rivera@example.com"
}
```

### Addresses

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/api/addresses/user/{userId}` | Get addresses by user id |
| `POST` | `/api/addresses` | Create address |
| `PUT` | `/api/addresses/{id}` | Update address |
| `DELETE` | `/api/addresses/{id}` | Delete address |

Example address body:

```json
{
  "userId": 1,
  "addressLine1": "123 Main Street",
  "addressLine2": "Unit 5B",
  "zipCode": "10001"
}
```

## Notes

- Data is kept in runtime memory.
- Users and addresses are managed through separate controllers.
- Address operations validate that the target `userId` exists.
- The one-to-many flow is supported by `/api/users` for the list and `/api/addresses/user/{userId}` for a user's address management page.
