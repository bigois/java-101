# Global Web Exception Handling

Demonstrates successful responses, centralized exception handling, and reporting multiple field validation errors.

## Responsibilities

1. **Application Entry Point (`WebExceptionApp`):** starts the Spring Boot application.
2. **HTTP Controller (`ExceptionController`):** returns an OK response, triggers `EntityNotFoundException`, and accepts an order request for validation.
3. **Global Handler (`GlobalExceptionHandler`):** handles field validation failures and provides a fallback for other exceptions.
4. **Response Builder (`JSONObject`, `ResponseEntity`):** creates JSON text and controls the response status and content type.

## Learning Notes

- `@RestControllerAdvice` centralizes exception handling for the controllers in this application context.
- The shared servlet prefix is `/api`.
  The controller uses `ApiRoutes.EXCEPTIONS_V1` to map `/v1/exception`.
- `GET /api/v1/exception/ok` returns HTTP 200 with a JSON message.
- `GET /api/v1/exception/entityNotFound` throws an exception; the local JSON object created before the throw is never returned.
- The fallback handler uses `badRequest()`, so this `EntityNotFoundException` produces HTTP 400.
- `JSONObject.toString()` supplies JSON text to `ResponseEntity<String>`; `MediaType.APPLICATION_JSON` declares the response format.
- `POST /api/v1/exception/validate` accepts a JSON object with a nonblank `product` and a positive `quantity`.
  A valid request returns HTTP 204.
- Try `{"product":"","quantity":0}` to get HTTP 400 and two entries in `details`, each with a field name and its validation message.
  Spring MVC raises `MethodArgumentNotValidException` before invoking the controller method.

## Concept Flow

```mermaid
flowchart LR
    Request --> Controller
    Controller --> Success["Successful Response"]
    Controller --> Exception --> Advice["Global Exception Handler"] --> Error["Error Response"]
```

## Implementation Flow

```mermaid
flowchart LR
    ExceptionController -->|ok| OK["HTTP 200 JSON"]
    ExceptionController -->|throws| EntityNotFoundException
    EntityNotFoundException --> GlobalExceptionHandler --> BadRequest["HTTP 400 JSON"]
    Validation["Request body validation"] -->|invalid fields| GlobalExceptionHandler
    GlobalExceptionHandler --> FieldErrors["HTTP 400 with field errors"]
```
