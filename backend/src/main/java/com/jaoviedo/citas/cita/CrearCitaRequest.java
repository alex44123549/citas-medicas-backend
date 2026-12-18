package com.jaoviedo.citas.cita;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.Set;

/** Cuerpo de POST /citas. Si algo no cumple, Spring responde 400 antes de llegar al controlador. */
public record CrearCitaRequest(
        @NotBlank @Size(max = 120) String cliente,
        @NotBlank @Size(max = 120) String contacto,
        @NotEmpty Set<Canal> canales,
        @NotNull Long especialidadId,
        @NotNull Long medicoId,
        @NotNull @FutureOrPresent LocalDateTime fechaHora) {
}
