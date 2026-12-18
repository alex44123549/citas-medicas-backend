package com.jaoviedo.citas.especialidades;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {

    @Query(value = """
        SELECT e.id AS "especialidadId",
                   e.nombre AS "especialidadNombre",
                   e.descripcion AS "especialidadDescripcion",
                   m.id AS "medicoId",
                   m.nombre AS "medicoNombre"
            FROM especialidades e
            INNER JOIN medico_especialidades me
                ON me.especialidad_id = e.id
            INNER JOIN medicos m
                ON m.id = me.medico_id
            ORDER BY e.id, m.nombre
        """, nativeQuery = true)
    List<EspecialidadMedicoFila> findAllEspecialidadesWithMedicos();
}