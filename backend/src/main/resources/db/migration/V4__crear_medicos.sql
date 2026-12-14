CREATE TABLE medicos (
    id          BIGSERIAL    PRIMARY KEY,
    nombre     VARCHAR(120) NOT NULL,
    identificacion    VARCHAR(120) NOT NULL,
    edad       VARCHAR(20)  NOT NULL,   -- WHATSAPP, SMS, CORREO
    fecha_nacimiento  TIMESTAMP    NOT NULL,
    estado      VARCHAR(20)  NOT NULL,   -- PROGRAMADA, CONFIRMADA, CANCELADA
    creada_en   TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE INDEX idx_medicos_identificacion ON medicos (identificacion);
