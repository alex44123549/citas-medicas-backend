package com.jaoviedo.citas.especialidades;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {

    List<Especialidad> findAll();
}