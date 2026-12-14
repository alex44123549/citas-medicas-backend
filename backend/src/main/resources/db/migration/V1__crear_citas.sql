CREATE TABLE citas (
    id          BIGSERIAL    PRIMARY KEY,
    cliente     VARCHAR(120) NOT NULL,
    contacto    VARCHAR(120) NOT NULL,
    canal       VARCHAR(20)  NOT NULL,   -- WHATSAPP, SMS, CORREO
    fecha_hora  TIMESTAMP    NOT NULL,
    estado      VARCHAR(20)  NOT NULL,   -- PROGRAMADA, CONFIRMADA, CANCELADA
    creada_en   TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE INDEX idx_citas_fecha_hora ON citas (fecha_hora);

