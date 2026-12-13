# Boost Level — Backend EFT

API REST de Boost Level para el Examen Final Transversal DSY1104. Implementada con Java, Spring Boot, Spring Security, JPA y PostgreSQL.

## Equipo

- Jordan Guzmán
- Mario Tepe
- Luis Contreras

## Procedencia e historial

Este repositorio independiente se preparó a partir del backend actualizado del monorepo [Boost-Level--EP3](https://github.com/Jordan1798/Boost-Level--EP3), cuya versión base corresponde al commit `49e4811017a7e6add8acf7e62127b1c7221a5f68`. El historial filtrado conserva los commits que afectaron al backend dentro del monorepo, junto con sus autores y fechas. Los commits de otras carpetas del monorepo no forman parte del historial de este componente.

El frontend del EFT se mantiene separado en [Boost-Level-EFT-Frontend](https://github.com/Jordan1798/Boost-Level-EFT-Frontend). Ambos repositorios pueden evolucionar y publicarse independientemente.

## Ejecución local

Configura las variables de entorno a partir de `.env.example` usando una base PostgreSQL de desarrollo con el esquema del proyecto. Spring no carga archivos `.env` automáticamente. No uses credenciales de producción para pruebas.

En PowerShell desde la raíz:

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

La suite usa el perfil de test con H2 en memoria. No apunta a Supabase ni a AWS.

## Documentación

- [Integración frontend](docs/INTEGRACION_FRONTEND.md)
- [Provisionamiento inicial de administrador](docs/PRIMER_ADMIN.md)
