package com.jaoviedo.citas.paciente;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Cuerpo de POST /pacientes. Si algo no cumple, Spring responde 400 antes de llegar
 * al controlador.
 */
public record CrearPacienteRequest(
                @NotBlank @Size(max = 120) String nombre,
                @NotBlank @Size(max = 120) String identificacion,
                @NotBlank @Size(max = 120) String edad,
                @NotNull @Future LocalDateTime fechaNacimiento) {
}
