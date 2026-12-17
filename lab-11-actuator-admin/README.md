# Today's Lab — Spring Boot Actuator + Spring Boot Admin

This is a SEPARATE two-app demo, so it does not change the existing Lab 10 repository.

## Requirements
- Java 21
- MongoDB at `mongodb://localhost:27017` (for CRUD and Mongo health UP)
- Maven, or use your existing Lab 10 Maven wrapper.
- Network access to download Maven dependencies on first run.

## Step 1 — Extract and open PowerShell
Extract ZIP to `C:\Projects\ESP\Actuator_Admin_Today_Lab` (folder containing `admin-server` and `order-demo`).

## Step 2 — Start Admin dashboard in PowerShell window 1
```
cd C:\Projects\ESP\EAD-Lab3
.\order-service\mvnw.cmd -f C:\Projects\ESP\Actuator_Admin_Today_Lab\admin-server\pom.xml spring-boot:run
```
Wait for `Started AdminServerApplication`.
Dashboard: http://localhost:9090

## Step 3 — Start MongoDB
Start the MongoDB service in Windows Services, if it isn't already running. Verify `Test-NetConnection localhost -Port 27017`.

## Step 4 — Start Order service in PowerShell window 2
```
cd C:\Projects\ESP\EAD-Lab3
.\order-service\mvnw.cmd -f C:\Projects\ESP\Actuator_Admin_Today_Lab\order-demo\pom.xml spring-boot:run
```
Wait for `Started OrderDemoApplication`.

## Step 5 — Demo URLs
- http://localhost:8091/actuator
- http://localhost:8091/actuator/health
- http://localhost:8091/actuator/info
- http://localhost:8091/actuator/beans
- http://localhost:8091/actuator/metrics
- http://localhost:8091/actuator/metrics/jvm.memory.used
- http://localhost:9090 — Admin dashboard → order-demo → Health / Metrics / Loggers / Beans

## Step 6 — Postman request
POST http://localhost:8091/api/orders
Content-Type: application/json
```
{"customerId":"C001","product":"Laptop","amount":850.0}
```
Then GET http://localhost:8091/api/orders/allorders
You may also GET /api/orders/customer/C001, GET /api/orders/{id}, PUT /api/orders/{id}, DELETE /api/orders/{id}.

## Demonstration script
1. Explain: Actuator exposes live operational endpoints (health, info, metrics, beans).
2. Show GET `/actuator/health` and explain MongoDB + diskSpace indicators.
3. Show `/actuator/info` and `/actuator/metrics/jvm.memory.used`.
4. POST an order and GET all orders (persisted in MongoDB).
5. Open Admin dashboard, click `order-demo`, show health, metrics, loggers.
6. Explain: Actuator = endpoint data; Admin = centralized graphical monitoring; Eureka = service discovery, not a replacement for Admin.

## Troubleshooting
- Admin UI empty: start both applications; check client registration logs and port 9090.
- Mongo health DOWN: start local MongoDB. Order CRUD requires MongoDB.
- 8081/8888 already used by previous lab: this demo uses 8091/9090 intentionally.
- `*` actuator exposure is ONLY for localhost classroom demos; secure and restrict endpoints in production.
- First run may take time to resolve Maven dependencies.
- Spring Boot Admin 4.1.5 + Spring Boot 4.2.0; do not copy the older Admin 3.2.1 dependency from the handout.

## References
- Class handout: Spring Boot Actuators and Spring Boot Admin Server (20 pages)
- https://docs.spring-boot-admin.com/4.1.5/docs/getting-started/client-registration/
- https://docs.spring-boot-admin.com/4.1.4/docs/getting-started/server-setup/

## Verification
The code is provided as a ready-to-run project, but it was NOT compiled or run in the ChatGPT environment. Verify on your own machine with the commands above.
