package com.bookit.backend;

import com.bookit.backend.model.ServiceEntity;
import com.bookit.backend.repository.ServiceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ServiceRepository serviceRepository;

    public DataInitializer(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (serviceRepository.count() == 0) {
            System.out.println("Creando servicios iniciales...");

            ServiceEntity s1 = new ServiceEntity();
            s1.setNombre("Corte de cabello");
            s1.setDescripcion("Corte moderno y estilizado");
            s1.setDuracion(30);
            serviceRepository.save(s1);

            ServiceEntity s2 = new ServiceEntity();
            s2.setNombre("Asesoría académica");
            s2.setDescripcion("Orientación para exámenes y tareas");
            s2.setDuracion(45);
            serviceRepository.save(s2);

            ServiceEntity s3 = new ServiceEntity();
            s3.setNombre("Consulta técnica");
            s3.setDescripcion("Soporte en informática y software");
            s3.setDuracion(60);
            serviceRepository.save(s3);

            ServiceEntity s4 = new ServiceEntity();
            s4.setNombre("Tutoría");
            s4.setDescripcion("Clases particulares personalizadas");
            s4.setDuracion(50);
            serviceRepository.save(s4);

            System.out.println("4 servicios iniciales creados correctamente");
        }
    }
}