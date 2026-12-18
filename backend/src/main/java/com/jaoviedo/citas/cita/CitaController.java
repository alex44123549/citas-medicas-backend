package com.jaoviedo.citas.cita;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/citas")
public class CitaController {

    private final CitaRepository repo;

    public CitaController(CitaRepository repo) {
        this.repo = repo;
    }

    /** 1) Crear una cita. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cita crear(@Valid @RequestBody CrearCitaRequest req) {
        return repo.save(new Cita(
                req.cliente(),
                req.contacto(),
                req.canales(),
                req.especialidadId(),
                req.medicoId(),
                req.fechaHora()));
    }

    /** 2) Agenda de un día: GET /citas?fecha=2026-12-10 */
    @GetMapping
    public List<Cita> agenda(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta
    ) {
      
        return repo.findByFechaHoraBetweenOrderByFechaHora(desde.atStartOfDay(), hasta.plusDays(1).atStartOfDay());
    }

    /** 3) Una cita por id; 404 si no existe. */
    @GetMapping("/{id}")
    public Cita porId(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cita no encontrada"));
    }
}
