# Coding session

A small Spring Boot service for orders. Requires Java 17+ and Maven.

The controller, the repository and the error handling are already done.
You will implement the business logic and answer a few questions about Java code.

Please share your entire screen and think out loud while you work.
Do not use AI assistants or copy code from the internet.

## How to run

```
mvn test               # runs the tests for Tasks 1-4
mvn spring-boot:run    # starts the service on http://localhost:8080
```

## Tasks

Your interviewer will tell you which task to start with.

| Task | Where | What |
|---|---|---|
| 1 | `service/OrderService.topCustomers` | Top customers by total amount of PAID orders |
| 2 | `service/OrderService.createOrder` | Create and validate a new order |
| 3 | `service/OrderService.pay` | Pay an order |
| 4 | `service/OrderService.refund` | Refund an order |
| 5 | `exercises/Bugs` | Read the code, explain what happens, then fix it |
| 6 | `exercises/Counter` | Shared counter in a thread pool |

The details are in the comments above each method.

## Endpoints

| Method | URL | Calls |
|---|---|---|
| GET | `/api/customers/top?limit=3` | Task 1 |
| POST | `/api/orders` with body `{"customerId": "frank", "amount": 10.50}` | Task 2 |
| POST | `/api/orders/{id}/pay` | Task 3 |
| POST | `/api/orders/{id}/refund` | Task 4 |
