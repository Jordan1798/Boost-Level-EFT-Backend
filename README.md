# Boost Level — Backend EFT

API REST Spring Boot del Examen Final Transversal DSY1104. Java 21, Maven Wrapper, Spring Security, JWT, JPA, PostgreSQL, Flyway, OpenAPI y JaCoCo. [Frontend EFT](https://github.com/Jordan1798/Boost-Level-EFT-Frontend).

## Equipo, procedencia y capas

Jordán Guzmán, Mario Tepe y Luis Contreras. Este repositorio deriva del directorio backend actualizado del monorepo [Boost-Level--EP3](https://github.com/Jordan1798/Boost-Level--EP3), base `49e4811017a7e6add8acf7e62127b1c7221a5f68`. La separación preservó los commits históricos que afectaron al backend. Los cambios EFT finales sin autoría individual verificable se registraron con la identidad configurada de Jordan; los commits históricos de Mario y Luis permanecen intactos. Controladores exponen `/api/v1`; servicios aplican reglas; repositorios JPA persisten entidades en PostgreSQL. H2 en memoria aísla las pruebas.

## Configuración privada y ejecución

Se requiere Java 21 y acceso autorizado a una PostgreSQL con el esquema compatible. Para la demostración EFT se usa el proyecto Supabase existente. El docente debe recibir `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` y `JWT_SECRET` por un canal privado; **no están en este repositorio**. Para subir imágenes se requieren además `SUPABASE_URL`, `SUPABASE_STORAGE_BUCKET` y `SUPABASE_SECRET_KEY`. Spring Boot no lee `.env` automáticamente. Revise `.env.example` para los nombres, sin copiar secretos a Git.

En la base existente, iniciar con `FLYWAY_ENABLED=false`, `BOOSTLEVEL_BOOTSTRAP_ADMIN_ENABLED=false` y Hibernate `ddl-auto=validate`. Antes de conectar otra base, verificar esquema y migraciones. Mantener CORS explícito para `http://localhost:5173,http://127.0.0.1:5173`. En PowerShell, cargue las variables desde un archivo privado fuera del repositorio y ejecute:

```powershell
.\mvnw.cmd spring-boot:run
```

API: http://localhost:8080/api/v1. Swagger: http://localhost:8080/swagger-ui/index.html. OpenAPI JSON: http://localhost:8080/v3/api-docs. La guía complementaria de pruebas está en el paquete de entrega, no requiere publicar tokens.

## Seguridad y permisos

`/auth/login` emite access JWT de 15 minutos y refresh token opaco de un solo uso; `/auth/refresh` lo rota y `/auth/logout` revoca la sesión. El backend comprueba la sesión y el rol vigentes para rutas privadas. CLIENTE consulta perfil e historial; VENDEDOR ve productos y pedidos administrativos; ADMIN gestiona catálogo, usuarios y reportes. Una solicitud no autenticada recibe 401 y una autenticada sin permiso 403. El pago es simulado; precio, descuento y stock se recalculan en el servidor. Las imágenes se cargan solo como ADMIN y la clave de Storage queda en backend.

## Pruebas y cobertura

```powershell
.\mvnw.cmd clean verify
```

Suite final 13-12-2026: 75 pruebas aprobadas, 0 fallidas y 0 omitidas. JaCoCo: instrucciones 89,50 %, ramas 64,74 %, líneas 92,39 %, complejidad 71,05 %, métodos 90,58 %. HTML en `target/site/jacoco/index.html`. La meta de 80 % de ramas backend fue voluntaria; no es umbral oficial de la pauta. Las pruebas usan H2, mocks y no escriben en Supabase. Documentación adicional: `docs/INTEGRACION_FRONTEND.md` y `docs/PRIMER_ADMIN.md`.
