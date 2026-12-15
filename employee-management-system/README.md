# Employee Management System

A CRUD REST API for managing employee records, built with **Spring Boot**, **Spring Data JPA** and an **H2** database.

## Layered structure

| Layer | Class | Job |
|---|---|---|
| Controller | `EmployeeController` | Receives HTTP requests, returns responses |
| Service | `EmployeeService` | Business logic (find, create, update, delete) |
| Repository | `EmployeeRepository` | Database access through Spring Data JPA |
| Model | `Employee` | Employee entity with validation rules |
| Exception | `GlobalExceptionHandler` | Clear JSON errors (404, 400, 409) |

## How to run

1. Install JDK 17 and IntelliJ IDEA.
2. Open this folder in IntelliJ (it loads the Maven dependencies automatically).
3. Run `EmployeeManagementApplication`.
4. The API starts at `http://localhost:8080`.

H2 database console: `http://localhost:8080/h2-console`
(JDBC URL `jdbc:h2:mem:employeedb`, user `sa`, empty password)

## API endpoints

| Method | URL | Description |
|---|---|---|
| POST | `/api/employees` | Create an employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get one employee |
| PUT | `/api/employees/{id}` | Update an employee |
| DELETE | `/api/employees/{id}` | Delete an employee |

Sample body for POST and PUT:

```json
{
  "name": "Asha Rao",
  "email": "asha@example.com",
  "department": "Engineering",
  "salary": 55000
}
```

## Validation and errors

- Blank name, department or email, an invalid email, or a salary that is not positive returns `400` with the field errors.
- An unknown id returns `404`.
- A duplicate email returns `409`.

## Testing

Test each endpoint in Postman using the URLs and sample body above.
