# Rest Client Consumer

A Spring Boot application that acts as a REST client to consume employee-related APIs from an external service using the new Spring RestClient interface.

## Project Overview
This project demonstrates how to build a REST client consumer using Spring Boot 4's RestClient, exposing endpoints to perform CRUD operations on employee data by delegating requests to an external employee service.

## Features
- Exposes REST endpoints for employee CRUD operations
- Uses Spring's RestClient interface for HTTP communication
- Clean architecture with controller, client, model, and response layers
- Lombok for reducing boilerplate code
- OpenAPI documentation support

## Technologies Used
- Java 21
- Spring Boot 4
- Spring Web MVC
- Spring RestClient
- Lombok
- Maven
- springdoc-openapi

## Getting Started

### Prerequisites
- Java 21+
- Maven 3.8+

### Build the Project
```sh
mvn clean install
```

### Run the Application
```sh
mvn spring-boot:run
```
The application will start on [http://localhost:8080/consumer-app](http://localhost:8080/consumer-app)

## API Endpoints
All endpoints are prefixed with `/employee/client`.

| Method | Path                        | Description                |
|--------|-----------------------------|----------------------------|
| GET    | `/`                         | Get all employees          |
| POST   | `/add`                      | Add a new employee         |
| PUT    | `/update`                   | Update an employee         |
| DELETE | `/delete/{id}`              | Delete an employee by ID   |

## Example Usage

**Get all employees:**
```sh
curl -X GET http://localhost:8080/consumer-app/employee/client/
```

**Add an employee:**
```sh
curl -X POST http://localhost:8080/consumer-app/employee/client/add \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","department":"IT","age":30}'
```

**Update an employee:**
```sh
curl -X PUT http://localhost:8080/consumer-app/employee/client/update \
  -H "Content-Type: application/json" \
  -d '{"id":1,"name":"John Doe","department":"HR","age":31}'
```

**Delete an employee:**
```sh
curl -X DELETE http://localhost:8080/consumer-app/employee/client/delete/1
```

## Configuration

The main configuration is in `src/main/resources/application.yaml`:
```yaml
spring:
  application:
    name: RestClientConsumer
server:
  port: 8080
  servlet:
    context-path: /consumer-app
```

The external employee service URL is hardcoded in `EmployeeClient.java` as `http://localhost:9090/producer-app/employee`. Adjust as needed.

## License
This project is for demonstration purposes. Add your license information here.

