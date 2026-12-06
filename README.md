# Order Service

A small REST API for creating and managing customer orders. It uses Spring Boot, Spring Data JPA, Bean Validation, and an in-memory H2 database.

## Requirements

- Java 17 or later

## Run the service

From the project root, start the application with the Gradle wrapper:

```bash
./gradlew bootRun
```

The service listens on [http://localhost:8080](http://localhost:8080). The H2 database is in memory, so order data is reset when the application stops.

To build the project:

```bash
./gradlew build
```

## API

All endpoints use the `/api/orders` path. An order request requires a nonblank `product` (up to 200 characters), a `quantity` of at least 1, and a `unitPrice` of at least `0.01` with no more than two decimal places.

### Create an order

```bash
curl -i -X POST http://localhost:8080/api/orders \
  -H 'Content-Type: application/json' \
  -d '{"product":"Widget","quantity":2,"unitPrice":9.99}'
```

### List orders

```bash
curl http://localhost:8080/api/orders
```

### Get an order by ID

```bash
curl -i http://localhost:8080/api/orders/1
```

### Update an order

```bash
curl -i -X PUT http://localhost:8080/api/orders/1 \
  -H 'Content-Type: application/json' \
  -d '{"product":"Widget Pro","quantity":3,"unitPrice":12.50}'
```

### Delete an order

```bash
curl -i -X DELETE http://localhost:8080/api/orders/1
```
