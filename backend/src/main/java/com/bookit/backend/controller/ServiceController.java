package com.bookit.backend.controller;

import com.bookit.backend.model.ServiceEntity;
import com.bookit.backend.repository.ServiceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
@CrossOrigin("*")
public class ServiceController {

    private final ServiceRepository repo;

    public ServiceController(ServiceRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<ServiceEntity> getAll(){
        return repo.findAll();
    }

    @PostMapping
    public ServiceEntity create(@RequestBody ServiceEntity s){
        return repo.save(s);
    }
}