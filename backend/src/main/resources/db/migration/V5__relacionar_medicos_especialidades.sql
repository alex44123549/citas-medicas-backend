CREATE TABLE medico_especialidades (
    medico_id       BIGINT PRIMARY KEY REFERENCES medicos (id),
    especialidad_id BIGINT NOT NULL REFERENCES especialidades (id)
);

CREATE INDEX idx_medico_especialidades_especialidad_id
    ON medico_especialidades (especialidad_id);
