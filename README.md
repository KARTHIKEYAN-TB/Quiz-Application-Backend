# Quiz Application Backend

A Java Spring Boot microservices-based quiz application. The backend separates question management and quiz operations into independent services and uses Netflix Eureka for service discovery and OpenFeign for service-to-service communication.

## Technologies

- Java 25
- Spring Boot
- Spring Data JPA / Hibernate
- Spring Cloud Netflix Eureka
- Spring Cloud OpenFeign
- Spring Cloud Gateway (gateway service included)
- MySQL
- Maven

## Services

| Service | Purpose | Port |
|---|---|---:|
| Service Registry | Eureka service discovery | 8761 |
| Question Service | Create, retrieve and evaluate questions | 8080 (Spring Boot default) |
| Quiz Service | Create quizzes, retrieve quiz questions and submit answers | 8090 |
| API Gateway | Gateway application | 8765 |

> The API Gateway application is included, but gateway route configuration is not currently provided in this repository. Use the service endpoints directly unless you configure gateway routes.

## Main functionality

### Question Service

- Add questions.
- Retrieve all questions.
- Retrieve questions by category.
- Generate a list of question IDs for a category and requested question count.
- Retrieve question details by IDs.
- Calculate a score from submitted responses.

### Quiz Service

- Create a quiz using a category, number of questions and title.
- Retrieve the questions belonging to a quiz.
- Submit answers and calculate the quiz score.

## API endpoints

### Question Service — `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/allQuestions` | Get all questions |
| GET | `/category/{category}` | Get questions by category |
| POST | `/add` | Add a question |
| GET | `/generate?category={category}&numQuestions={count}` | Generate question IDs |
| POST | `/getQuestions` | Get question details for supplied IDs |
| POST | `/getscore` | Calculate score from responses |

### Quiz Service — `http://localhost:8090`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a quiz |
| POST | `/get/{id}` | Retrieve questions for a quiz |
| POST | `/submit/{id}` | Submit answers and retrieve the score |

Request bodies for these endpoints should follow the DTO/model fields defined in the source code.

## Local setup

1. Install Java 25 and MySQL.
2. Create two MySQL databases: `questiondb` and `quizdb`.
3. Configure the database credentials using the environment variables described below.
4. Start the services in this order:
   - Service Registry
   - Question Service
   - Quiz Service
   - API Gateway (if you want to run the gateway application)
5. Use Postman or another API client to call the endpoints above.

Each service is a separate Maven project and includes the Maven Wrapper. From that service's directory, run:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

## Database configuration

Set these environment variables before starting the services:

- `DB_USERNAME` — your MySQL username
- `DB_PASSWORD` — your MySQL password

The Question Service and Quiz Service `application.properties` files should use environment placeholders instead of literal credentials:

```properties
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

Do not commit real database passwords, API keys, tokens or other secrets.
