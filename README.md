# Spring Boot `AbstractFailureAnalyzer` demo

This tiny app intentionally fails at startup unless `TENANT_ALPHA_URL` is provided.
When it fails, a custom **Failure Analysis** block explains what happened and how to fix it.

## Run

```bash
# Option A: show the pretty failure analysis
mvn -q spring-boot:run

# Option B: provide the env var and see a successful start
TENANT_ALPHA_URL=https://alpha.example.com mvn -q spring-boot:run
```

On Windows (PowerShell):
```powershell
mvn -q spring-boot:run
# then
$env:TENANT_ALPHA_URL = "https://alpha.example.com"
mvn -q spring-boot:run
```

## Files of interest
- `src/main/java/com/example/bootdiag/MissingTenantConfigException.java`
- `src/main/java/com/example/bootdiag/MissingTenantConfigFailureAnalyzer.java`
- `src/main/java/com/example/bootdiag/TenantBootChecks.java`
- `src/main/resources/META-INF/spring.factories` (registers the analyzer)

## How it works
- `TenantBootChecks` throws `MissingTenantConfigException` when the env var is missing.
- `MissingTenantConfigFailureAnalyzer` formats the startup error into a friendly message.
