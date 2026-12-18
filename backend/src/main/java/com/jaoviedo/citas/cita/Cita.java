package com.jaoviedo.citas.cita;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cliente;

    @Column(nullable = false)
    private String contacto;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "cita_canales", joinColumns = @JoinColumn(name = "cita_id"))
    @Enumerated(EnumType.STRING)
    
    @Column(name = "canal", nullable = false)
    private Set<Canal> canales = new HashSet<>();

    @Column(name = "especialidad_id")
    private Long especialidadId;

    @Column(name = "medico_id")
    private Long medicoId;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoCita estado = EstadoCita.PROGRAMADA;

    @Column(name = "creada_en", nullable = false, updatable = false)
    private LocalDateTime creadaEn = LocalDateTime.now();

    protected Cita() {
        // JPA necesita un constructor vacío
    }

    public Cita(String cliente, String contacto, Set<Canal> canales, Long especialidadId,
                Long medicoId, LocalDateTime fechaHora) {
        this.cliente = cliente;
        this.contacto = contacto;
        this.canales = new HashSet<>(canales);
        this.especialidadId = especialidadId;
        this.medicoId = medicoId;
        this.fechaHora = fechaHora;
    }

    public Long getId() { return id; }
    public String getCliente() { return cliente; }
    public String getContacto() { return contacto; }
    public Set<Canal> getCanales() { return canales; }
    public Long getEspecialidadId() { return especialidadId; }
    public Long getMedicoId() { return medicoId; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public EstadoCita getEstado() { return estado; }
    public LocalDateTime getCreadaEn() { return creadaEn; }
}
