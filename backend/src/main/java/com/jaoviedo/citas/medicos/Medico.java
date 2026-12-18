package com.jaoviedo.citas.medicos;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "medicos")
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String identificacion;

   
    @Column(nullable = false)
    private String edad;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDateTime fechaNacimiento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoMedico estado = EstadoMedico.ACTIVO;

    @Column(name = "creada_en", nullable = false, updatable = false)
    private LocalDateTime creadaEn = LocalDateTime.now();

    protected Medico() {
        // JPA necesita un constructor vacío
    }

    public Medico(String nombre, String identificacion, String edad, LocalDateTime fechaNacimiento) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getIdentificacion() { return identificacion; }
    public String getEdad() { return edad; }
    public LocalDateTime getFechaNacimiento() { return fechaNacimiento; }
    public EstadoMedico getEstado() { return estado; }
    public LocalDateTime getCreadaEn() { return creadaEn; }
}
