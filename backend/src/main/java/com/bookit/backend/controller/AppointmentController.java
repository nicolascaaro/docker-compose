package com.bookit.backend.controller;

import com.bookit.backend.model.*;
import com.bookit.backend.repository.AppointmentRepository;
import com.bookit.backend.repository.ServiceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@CrossOrigin("*")
public class AppointmentController {

    private final AppointmentRepository repo;
    private final ServiceRepository serviceRepo;

    public AppointmentController(AppointmentRepository repo, ServiceRepository serviceRepo) {
        this.repo = repo;
        this.serviceRepo = serviceRepo;
    }

    @GetMapping
    public List<Appointment> getAll(){
        return repo.findAll();
    }

    @PostMapping
    public Appointment create(@RequestBody Appointment a){
        if(a.getServicio() == null){
            throw new RuntimeException("Debe tener servicio");
        }

        a.setEstado(Status.PENDING);
        return repo.save(a);
    }

    @PatchMapping("/{id}/status")
    public Appointment updateStatus(@PathVariable Long id, @RequestParam Status status){
        Appointment a = repo.findById(id).orElseThrow();

        if(a.getEstado() == Status.CANCELLED && status == Status.DONE){
            throw new RuntimeException("No permitido");
        }

        if(a.getEstado() == Status.DONE && status == Status.CANCELLED){
            throw new RuntimeException("No permitido");
        }

        a.setEstado(status);
        return repo.save(a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        repo.deleteById(id);
    }
}