package com.bookit.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clienteNombre;
    private String clienteCorreo;
    private String fecha;
    private String hora;

    @Enumerated(EnumType.STRING)
    private Status estado;

    @ManyToOne
    private ServiceEntity servicio;
}
