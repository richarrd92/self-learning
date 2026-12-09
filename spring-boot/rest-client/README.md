# rest-client

A Spring Boot app that calls the [JSONPlaceholder](https://jsonplaceholder.typicode.com) Todo API and exposes it at `/todos`.

Stack: Spring Boot 4.2, Java 25, Lombok.

## Two ways to call the API

- **`RestClientService`** (implemented by `service/impl/RestClientServiceImpl`): builds each request by hand with Spring's `RestClient`. Use it when a call needs custom headers, error handling or response processing.
- **`RestClientServiceV2`**: an `@HttpExchange` interface with no hand-written implementation. Spring generates the client at runtime; it is registered in `config/HttpServiceClientConfig` with `@ImportHttpServices`. Use it for plain CRUD calls with less code.

`TodoController` uses `RestClientServiceV2`. To switch, change the type of its injected field.

## Endpoints

| Method | Path          | Action          |
|--------|---------------|-----------------|
| GET    | `/todos`      | List all todos  |
| GET    | `/todos/{id}` | Get one todo    |
| POST   | `/todos`      | Create a todo   |
| PUT    | `/todos/{id}` | Update a todo   |
| DELETE | `/todos/{id}` | Delete a todo   |

## Run

```sh
./mvnw spring-boot:run
curl localhost:8080/todos/1
```
