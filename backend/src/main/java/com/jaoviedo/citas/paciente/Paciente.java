package com.jaoviedo.citas.paciente;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "pacientes")
public class Paciente {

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
    private EstadoPaciente estado = EstadoPaciente.ACTIVO;

    @Column(name = "creada_en", nullable = false, updatable = false)
    private LocalDateTime creadaEn = LocalDateTime.now();

    protected Paciente() {
        // JPA necesita un constructor vacío
    }

    public Paciente(String nombre, String identificacion, String edad, LocalDateTime fechaNacimiento) {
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
    public EstadoPaciente getEstado() { return estado; }
    public LocalDateTime getCreadaEn() { return creadaEn; }
}
