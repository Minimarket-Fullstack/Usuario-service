# Usuario Service

Microservicio de usuarios con la misma estructura usada en Producto:

```text
controller
dto
globalException
model
repository
service
```

## Base de datos

```sql
CREATE DATABASE usuario_service;
```

## Puerto

```properties
server.port=8183
```

## Endpoints principales

- POST `/api/usuarios`
- GET `/api/usuarios`
- GET `/api/usuarios/{id}`
- GET `/api/usuarios/admin?rol=ADMIN`
- GET `/api/usuarios/admin/{id}?rol=ADMIN`
- PUT `/api/usuarios/{id}`
- DELETE `/api/usuarios/{id}`

Si alguien que no es ADMIN intenta ver contraseñas, responde:


{
  "error": "Solo el administrador puede ver las contraseñas"
}
```
