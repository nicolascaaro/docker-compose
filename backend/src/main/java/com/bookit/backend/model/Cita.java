package com.bookit.backend.model;

import jakarta.persistence.*;

@Entity
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cliente;
    private String fecha;
    private String estado;

    public Cita() {}

    public Cita(String cliente, String fecha, String estado) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public String getCliente() { return cliente; }
    public String getFecha() { return fecha; }
    public String getEstado() { return estado; }

    public void setId(Long id) { this.id = id; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setEstado(String estado) { this.estado = estado; }
}