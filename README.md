# Lab 10 — Spring Cloud Microservices and AI Integration

## Project Overview

This project extends the existing Customer and Order microservices with Spring Cloud infrastructure, AI-powered question answering, and database-backed reporting.

## Technologies

- Java 21
- Spring Boot 4.2.0
- Spring Cloud 2026.0.0
- Spring AI 2.1.0
- Spring Cloud Config Server
- Netflix Eureka
- Spring Cloud Gateway (WebFlux)
- MySQL
- MongoDB
- Ollama (Llama 3.2)
- Maven

## Microservices Architecture

| Component | Port | Purpose |
|---|---|---|
| API Gateway | 8080 | Single entry point and request routing |
| Customer Service | 8081 | Customer management with MongoDB |
| Order Service | 8082 | Order management with MySQL |
| AI Service | 8083 | Natural-language questions about order data |
| Reporting Service | 8084 | Order statistics and sales reports |
| Eureka Server | 8761 | Service discovery |
| Config Server | 8888 | Centralized Git-backed configuration |
| Ollama | 11434 | Local AI model runtime |

## API Endpoints

All business APIs are accessible through API Gateway on port 8080.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/customers` | Retrieve customers |
| GET | `/orders` | Retrieve orders |
| POST | `/ai/ask` | Ask questions about stored orders |
| GET | `/reports/overview` | Overall order statistics |
| GET | `/reports/products` | Product-level sales report |
| GET | `/reports/customer/{customerId}` | Customer-specific order report |

### Example AI Request

```json
{
  "question": "How many orders are in the database?"
}
```

### Example Reporting Response

```json
{
  "totalOrders": 1,
  "totalUnits": 2,
  "totalSales": 1700.00
}
```

The reporting example uses the sample database records. Results change as orders are added or modified.

## Configuration

Service configuration files are centrally managed in the `config-repo` directory and loaded through Spring Cloud Config Server.

Database passwords are supplied through the `DB_PASSWORD` environment variable rather than stored in configuration files.

## Running the Project

1. Start MySQL and MongoDB.
2. Start Ollama and ensure the `llama3.2` model is available.
3. Start Config Server on port 8888.
4. Start Eureka Server on port 8761.
5. Start Customer Service, Order Service, AI Service, and Reporting Service.
6. Start API Gateway on port 8080.
7. Test the APIs using HTTP requests or PowerShell.

For the local Git-backed configuration, set `CONFIG_GIT_URI` to the local repository location before launching Config Server. Set `DB_PASSWORD` in each database-dependent service's environment.

## Integration Test Results

The automated PowerShell integration test completed successfully on December 4, 2026.

- Tests passed: **9**
- Tests failed: **0**
- Pass rate: **100%**

Verified components include Config Server, Eureka Server, Customer Service, Order Service, API Gateway routing, Reporting Service, and a database-grounded AI question.

These are integration smoke tests; they do not replace comprehensive CRUD, error-handling, or security tests.

## GitHub Branch

`lab-10-cloud-infrastructure-ai`
## Quality and Build Notes

The root `pom.xml` is a legacy JDBC lab and intentionally remains unchanged.
For Lab 10, use the separate `lab10-pom.xml` aggregator:

```powershell
mvn -f lab10-pom.xml -DskipTests package
```

Run focused unit tests in Reporting Service:

```powershell
cd reporting-service
.\mvnw.cmd -Dtest=ReportingServiceTest test
```

The other generated Spring Boot context tests require local infrastructure (Config Server,
Eureka and databases). The 9/9 PowerShell result is an integration smoke test,
not comprehensive unit or security coverage.

AI database-wide totals are computed in SQL; up to 200 order records are passed
as sample context to Ollama. If there are more than 200 orders, the model must
not claim that an unlisted product or customer is absent from the database.

The sample setup uses local services and trusted development databases. It is
not configured for public production deployment. Protect the gateway with
appropriate authorization and use separate read-only MySQL credentials for
reporting and AI before deploying outside localhost.
