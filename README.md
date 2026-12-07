# Recordatorios de citas

API en Java (Spring Boot) para registrar citas y, más adelante, enviar recordatorios automáticos a los clientes.

## Tecnologías

- Java 21 + Spring Boot 3 (Web, Data JPA, Validation)
- PostgreSQL 16 + Flyway (migraciones)
- Docker / Docker Compose

## Cómo levantarlo

Solo necesitas Docker:

```bash
docker compose up -d --build
```

La API queda en `http://localhost:8080`, PostgreSQL en el puerto `5433` y
pgAdmin en `http://localhost:5050`.

Inicia sesión en pgAdmin con `admin@example.com` y `admin123` (credenciales
locales de desarrollo; puedes cambiarlas con las variables
`PGADMIN_DEFAULT_EMAIL` y `PGADMIN_DEFAULT_PASSWORD` o en un archivo `.env`).

Para registrar la base de datos en pgAdmin, selecciona **Add New Server** y
configura:

| Campo | Valor |
|---|---|
| Name | Citas |
| Host name/address | `db` |
| Port | `5432` |
| Maintenance database | `citas` |
| Username | `citas` |
| Password | `citas` |

Activa **Save password** si quieres conservar la conexión.

## Endpoints

| Método | Ruta | Qué hace |
|---|---|---|
| POST | `/citas` | Crea una cita |
| GET | `/citas?fecha=AAAA-MM-DD` | Agenda de un día |
| GET | `/citas/{id}` | Una cita (404 si no existe) |

```bash
curl -X POST http://localhost:8080/citas -H "Content-Type: application/json" \
  -d '{"cliente":"Ana Pérez","contacto":"3001234567","canal":"WHATSAPP","fechaHora":"2027-01-15T10:30:00"}'

curl "http://localhost:8080/citas?fecha=2027-01-15"

curl http://localhost:8080/citas/1
```

## Próximos pasos

- [ ] Confirmar o cancelar una cita (`PATCH /citas/{id}/estado`)
- [ ] Job programado (`@Scheduled`) que encole recordatorios 24 h y 1 h antes
- [ ] Worker que procese la cola con reintentos
- [ ] Webhook con firma HMAC para las respuestas del cliente
- [ ] Pruebas con JUnit
- [ ] Frontend en React
