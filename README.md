# Boost Level — Backend

API REST de Boost Level construida con Java, Spring Boot, Spring Security, JPA y PostgreSQL.

## Ejecución local

Configura las variables de entorno a partir de `.env.example` en una base PostgreSQL de desarrollo con el esquema del proyecto. El backend no carga archivos `.env` automáticamente. No uses credenciales de producción para pruebas.

En PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/boostlevel"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="TU_CLAVE_LOCAL"
$env:JWT_SECRET="CLAVE_BASE64_ALEATORIA_DE_32_BYTES"
$env:FLYWAY_ENABLED="false"
$env:CORS_ALLOWED_ORIGINS="http://localhost:5173,http://127.0.0.1:5173"
.\mvnw.cmd spring-boot:run
```

Swagger UI: `http://localhost:8080/swagger-ui/index.html`.

## Pruebas

```powershell
.\mvnw.cmd test
```

Las pruebas usan el perfil de test y H2 en memoria. No modificar la base de datos de producción desde esta configuración.
