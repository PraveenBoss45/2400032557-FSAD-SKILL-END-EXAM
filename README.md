# Payment JPA API

Spring Boot application for Payment entity operations using POST and GET requests with JPA.

## Package

`com.klef.fsad.exam`

## Database

Create the MySQL database:

```sql
CREATE DATABASE fsadendexam;
```

Update `src/main/resources/application.properties` if your MySQL username or password is different.

## Run

```bash
mvn spring-boot:run
```

## Postman APIs

### Add Payment

`POST http://localhost:8080/payment/add`

```json
{
  "paymentId": 101,
  "name": "Praveen",
  "date": "2026-05-02",
  "status": "SUCCESS",
  "amount": 1500.0,
  "mode": "UPI"
}
```

### Get All Payments

`GET http://localhost:8080/payment/all`

### Get Payment By ID

`GET http://localhost:8080/payment/101`
