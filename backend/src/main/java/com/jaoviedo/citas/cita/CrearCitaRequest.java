package com.jaoviedo.citas.cita;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/** Cuerpo de POST /citas. Si algo no cumple, Spring responde 400 antes de llegar al controlador. */
public record CrearCitaRequest(
        @NotBlank @Size(max = 120) String cliente,
        @NotBlank @Size(max = 120) String contacto,
        @NotNull Canal canal,
        @NotNull @Future LocalDateTime fechaHora) {
}
