package com.jaoviedo.citas.paciente;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteRepository repo;

    public PacienteController(PacienteRepository repo) {
        this.repo = repo;
    }

    /** 1) Crear un paciente. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente crear(@Valid @RequestBody CrearPacienteRequest req) {
        return repo.save(new Paciente(req.nombre(), req.identificacion(), req.edad(), req.fechaNacimiento()));
    }

    /** 2) Listar pacientes por identificación: GET /pacientes?identificacion=... */
    @GetMapping
    public List<Paciente> listarPaciente(@RequestParam String identificacion) {
        return repo.findByIdentificacion(identificacion);
    }

    @GetMapping("/all")
    public List<Paciente> listarTodos() {
        return repo.findAll();
    }

    
}
