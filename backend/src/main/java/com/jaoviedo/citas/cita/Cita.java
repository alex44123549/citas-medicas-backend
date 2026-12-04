package com.jaoviedo.citas.cita;

import jakarta.persistence.*;
import java.time.LocalDateTime;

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

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Canal canal;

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

    public Cita(String cliente, String contacto, Canal canal, LocalDateTime fechaHora) {
        this.cliente = cliente;
        this.contacto = contacto;
        this.canal = canal;
        this.fechaHora = fechaHora;
    }

    public Long getId() { return id; }
    public String getCliente() { return cliente; }
    public String getContacto() { return contacto; }
    public Canal getCanal() { return canal; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public EstadoCita getEstado() { return estado; }
    public LocalDateTime getCreadaEn() { return creadaEn; }
}
