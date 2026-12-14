package com.jaoviedo.citas.especialidades;
import java.util.List;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/especialidades")
public class EspecialidadesController {

    private final EspecialidadRepository repo;

    public EspecialidadesController(EspecialidadRepository repo) {
        this.repo = repo;
    }


    /** 2) Agenda de un día: GET /citas?fecha=2026-12-10 */
    @GetMapping
    public List<Especialidad> especialidades() {
        return repo.findAll();
    }

}
