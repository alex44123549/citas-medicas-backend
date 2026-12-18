package com.jaoviedo.citas.especialidades;

import java.util.List;

public record EspecialidadConMedicosResponse(
        Long id,
        String nombre,
        String descripcion,
        List<MedicoResumen> medicos) {

    public record MedicoResumen(Long id, String nombre) {
    }
}
