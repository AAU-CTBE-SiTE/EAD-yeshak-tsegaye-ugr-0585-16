# Lab 10 grading and demonstration checklist

This checklist is a guide, **not an instructor-issued rubric**. Mark items only after running them locally.

## Required project features

- [ ] Config Server serves configuration from the `config-repo` Git directory (8888).
- [ ] Eureka dashboard lists customer, order, gateway, AI and reporting services (8761).
- [ ] Gateway routes `GET /customers` and `GET /orders` on port 8080.
- [ ] Gateway routes `POST /ai/ask` and reporting endpoints on port 8080.
- [ ] Customer CRUD reads/writes MongoDB; Order CRUD reads/writes MySQL.
- [ ] `GET /customers/{id}/orders` demonstrates REST client and discovery.
- [ ] Ollama `llama3.2` answers a database-grounded question correctly.
- [ ] AI responds cautiously when asked about records not in its sample.
- [ ] Reporting overview, product and customer totals are correct.
- [ ] Secrets are provided through environment variables, not committed.
- [ ] `mvn ... clean test` succeeds, with saved build output.
- [ ] API smoke tests are rerun after the latest code changes.

## Repeatable focused tests (do not require running servers)

```powershell
cd C:\Projects\ESP\EAD-Lab3
.\order-service\mvnw.cmd -f lab10-pom.xml -pl order-service,customer-service,ai-service,reporting-service '-Dtest=OrderServiceTest,CustomerServiceTest,AiQuestionControllerTest,ReportingServiceTest,ReportingServiceEdgeCaseTest' '-Dsurefire.failIfNoSpecifiedTests=false' test
```

## Manual review / evidence

- GitHub branch: `lab-10-cloud-infrastructure-ai`
- Present sample data / SQL statements required by the instructor.
- Save output of successful test run and gateway API requests.
- Retain screenshots demonstrating Eureka registrations and AI response.
- Verify actual requirements against the original instructor assignment sheet.
- Production-grade authentication and database least privilege are out of scope for a localhost lab unless requested; document limitations.
