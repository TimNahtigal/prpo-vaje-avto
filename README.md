## Run it

```powershell
docker compose up -d          # PostgreSQL on localhost:5432
mvn quarkus:dev               # app on http://localhost:8080/api/v1
```

## Try it

Swagger UI: <http://localhost:8080/api/v1/swagger-ui> (spec at `/api/v1/openapi`) - you can call all three endpoints from the browser.


