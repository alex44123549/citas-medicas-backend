ALTER TABLE citas
    ADD COLUMN especialidad_id BIGINT,
    ADD COLUMN medico_id BIGINT;

ALTER TABLE citas
    ADD CONSTRAINT fk_citas_especialidad
        FOREIGN KEY (especialidad_id) REFERENCES especialidades (id),
    ADD CONSTRAINT fk_citas_medico
        FOREIGN KEY (medico_id) REFERENCES medicos (id);

CREATE TABLE cita_canales (
    cita_id BIGINT NOT NULL REFERENCES citas (id) ON DELETE CASCADE,
    canal VARCHAR(20) NOT NULL,
    PRIMARY KEY (cita_id, canal)
);

INSERT INTO cita_canales (cita_id, canal)
SELECT id, canal
FROM citas
WHERE canal IS NOT NULL;

ALTER TABLE citas DROP COLUMN canal;
