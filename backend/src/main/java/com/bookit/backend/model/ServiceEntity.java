package com.bookit.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private int duracion;
}