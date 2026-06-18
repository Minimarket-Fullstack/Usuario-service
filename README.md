# Usuario-service
Microservicio encargado de la administración de usuarios del sistema. Permite crear usuarios, buscar por ID, username o rol, listar usuarios y realizar operaciones administrativas.
## Puerto
```
8183
```
## Tecnologías
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Eureka Client
- Swagger/OpenAPI
- HATEOAS
- Mockito/JUnit
- Docker
- Railway

## Base de datos
```
db_minimarket
```
## Endpoints V1
```
GET /api/v1/usuarios
GET /api/v1/usuarios/{id}
GET /api/v1/usuarios/username/{username}
GET /api/v1/usuarios/rol/{rol}
GET /api/v1/usuarios/admin
GET /api/v1/usuarios/admin/{id}
POST /api/v1/usuarios
PUT /api/v1/usuarios/{id}
DELETE /api/v1/usuarios/{id}
```
## Endpoints V2 HATEOAS
```
GET /api/v2/usuarios
GET /api/v2/usuarios/{id}
GET /api/v2/usuarios/username/{username}
GET /api/v2/usuarios/rol/{rol}
GET /api/v2/usuarios/admin
GET /api/v2/usuarios/admin/{id}
POST /api/v2/usuarios
PUT /api/v2/usuarios/{id}
DELETE /api/v2/usuarios/{id}
```
## Swagger
```
http://localhost:8183/doc/swagger-ui.html
```
## Ejemplo JSON
```json
{
  "username": "admin",
  "email": "admin@test.cl",
  "password": "admin123",
  "rol": "ADMIN"
}
```
## Ejecutar pruebas
```bash
mvn test
```
## Ejecutar localmente
```bash
mvn spring-boot:run
```
## Configuración Railway
```properties
server.port=${PORT:8183}
```
Variables recomendadas:

```properties
SPRING_DATASOURCE_URL=jdbc:mysql://HOST:PORT/railway?serverTimezone=UTC&allowPublicKeyRetrieval=true&useSSL=false
SPRING_DATASOURCE_USERNAME=TU_USUARIO
SPRING_DATASOURCE_PASSWORD=TU_PASSWORD
EUREKA_CLIENT_ENABLED=false
```
