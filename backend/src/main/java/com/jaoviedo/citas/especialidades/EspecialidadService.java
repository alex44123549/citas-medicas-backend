package com.jaoviedo.citas.especialidades;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EspecialidadService {

    private final EspecialidadRepository repo;

    public EspecialidadService(EspecialidadRepository repo) {
        this.repo = repo;
    }

    public List<EspecialidadConMedicosResponse> listarConMedicos() {
        Map<Long, EspecialidadConMedicosResponse> agrupadas = new LinkedHashMap<>();

        for (EspecialidadMedicoFila fila : repo.findAllEspecialidadesWithMedicos()) {
            EspecialidadConMedicosResponse especialidad =
                    agrupadas.computeIfAbsent(
                            fila.getEspecialidadId(),
                            id -> new EspecialidadConMedicosResponse(
                                    id,
                                    fila.getEspecialidadNombre(),
                                    fila.getEspecialidadDescripcion(),
                                    new ArrayList<>()));

            especialidad.medicos().add(
                    new EspecialidadConMedicosResponse.MedicoResumen(
                            fila.getMedicoId(),
                            fila.getMedicoNombre()));
        }

        return new ArrayList<>(agrupadas.values());
    }
}