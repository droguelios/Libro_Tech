package com.example.LibroTech.config;

import com.example.LibroTech.model.Editorial;
import com.example.LibroTech.model.Libro;
import com.example.LibroTech.repository.EditorialRepository;
import com.example.LibroTech.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final LibroRepository libroRepository;
    private final EditorialRepository editorialRepository;

    public DataSeeder(LibroRepository libroRepository, EditorialRepository editorialRepository) {
        this.libroRepository = libroRepository;
        this.editorialRepository = editorialRepository;
    }

    @Override
    public void run(String... args) {
        if (libroRepository.count() == 0) {
            Editorial editorial = editorialRepository.save(
                new Editorial("Editorial de Prueba", "Calle Principal 123", "Colombia", 2000)
            );

            for (int i = 1; i <= 50; i++) {
                Libro libro = new Libro(
                    "Libro de Prueba " + i,
                    "Autor " + (i % 5),
                    "ISBN-" + i,
                    LocalDate.of(2020 + (i % 5), 1, 1),
                    29.99,
                    editorial
                );
                libroRepository.save(libro);
            }
            System.out.println("Datos de prueba insertados correctamente.");
        }
    }

}
