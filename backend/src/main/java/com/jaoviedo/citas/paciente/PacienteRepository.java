package com.jaoviedo.citas.paciente;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Spring Data arma el SQL a partir del nombre del método
    List<Paciente> findByIdentificacion(String identificacion);
    List<Paciente> findAll();
}

