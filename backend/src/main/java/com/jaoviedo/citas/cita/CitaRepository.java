package com.jaoviedo.citas.cita;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    // Spring Data arma el SQL a partir del nombre del método
    List<Cita> findByFechaHoraBetweenOrderByFechaHora(LocalDateTime desde, LocalDateTime hasta);
}
