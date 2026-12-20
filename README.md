# API Design Patterns (Java / Spring Boot)

API REST simples de **produtos** e **pedidos** para demonstrar design patterns.

## Rodar
```bash
mvn spring-boot:run     # requer Java 17+ e Maven
mvn test
```

## Patterns usados
| Pattern | Onde |
|---|---|
| Repository | `repository/GenericRepository` + implementações in-memory |
| Strategy | `strategy/DiscountStrategy` (None, Percentage, Fixed) |
| Factory | `strategy/DiscountStrategyFactory` |
| Factory Method | `notification/NotifierFactory` |
| Observer | `event/OrderCreatedEvent` + `OrderNotificationListener` |
| Builder | `domain/Order.builder()` |
| Singleton / DI | beans do Spring (escopo singleton) com injeção por construtor |

## Endpoints
- `POST/GET /products`, `GET/PUT/DELETE /products/{id}`
- `POST/GET /orders`, `GET /orders/{id}`

```bash
curl -X POST localhost:8080/products -H 'Content-Type: application/json' \
  -d '{"name":"Teclado","price":150.00}'

curl -X POST localhost:8080/orders -H 'Content-Type: application/json' \
  -d '{"items":[{"productId":1,"quantity":2}],"discount":{"type":"PERCENTAGE","value":10}}'
```
