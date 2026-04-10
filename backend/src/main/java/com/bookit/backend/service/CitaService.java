package com.bookit.backend.service;

import com.bookit.backend.model.Cita;
import com.bookit.backend.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaService {

    private final CitaRepository repo;

    public CitaService(CitaRepository repo) {
        this.repo = repo;
    }

    public List<Cita> listar() {
        return repo.findAll();
    }

    public Cita guardar(Cita cita) {
        cita.setEstado("ACTIVA");
        return repo.save(cita);
    }

    public Cita actualizarEstado(Long id, String estado) {
        Cita c = repo.findById(id).orElseThrow();
        c.setEstado(estado);
        return repo.save(c);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}