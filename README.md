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

La API queda en `http://localhost:8080` y PostgreSQL en el puerto `5433`.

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
