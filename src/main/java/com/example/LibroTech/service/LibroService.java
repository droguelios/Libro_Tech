package com.example.LibroTech.service;

import com.example.LibroTech.dto.LibroCreateDTO;
import com.example.LibroTech.dto.LibroResponseDTO;
import com.example.LibroTech.dto.LibroResumenDTO;
import com.example.LibroTech.model.Editorial;
import com.example.LibroTech.model.Genero;
import com.example.LibroTech.model.Libro;
import com.example.LibroTech.repository.EditorialRepository;
import com.example.LibroTech.repository.GeneroRepository;
import com.example.LibroTech.repository.LibroMapper;
import com.example.LibroTech.repository.LibroRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors; //  Corregido: Import que te faltaba

@Service
@RequiredArgsConstructor //  Lombok se encarga de crear el constructor único para los 4 atributos final
public class LibroService {

    private final LibroRepository libroRepository;
    private final EditorialRepository editorialRepository;
    private final GeneroRepository generoRepository;
    private final LibroMapper libroMapper;

    private static final int DEFAULT_PAGE_SIZE = 10;

    // ==========================================
    // METODOS CON DTOS (MAPSTRUCT)
    // ==========================================

    public LibroResponseDTO obtenerPorId(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
        return libroMapper.toResponseDTO(libro);
    }

    @Transactional
    public LibroResponseDTO crearLibro(LibroCreateDTO dto) {
        // 1. Mapear DTO a Entidad base
        Libro libro = libroMapper.toEntity(dto);

        // 2. Resolver la Editorial desde la BD
        Editorial editorial = editorialRepository.findById(dto.editorialId())
                .orElseThrow(() -> new RuntimeException("Editorial no existe"));
        libro.setEditorial(editorial);

        // 3. Resolver los Géneros desde la BD
        Set<Genero> generos = generoRepository.findAllById(dto.generoIds()).stream().collect(Collectors.toSet());
        libro.setGeneros(generos);

        // 4. Guardar y retornar el Response DTO
        Libro libroGuardado = libroRepository.save(libro);
        return libroMapper.toResponseDTO(libroGuardado);
    }

    public Slice<LibroResumenDTO> getCatalogo(int page) {
        Pageable pageable = PageRequest.of(page, DEFAULT_PAGE_SIZE);
        return libroRepository.findAllLibroResumenes(pageable);
    }

    // ==========================================
    // METODOS DE LOGICA DE ENTIDADES
    // ==========================================

    public Libro getLibroWithRelations(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado: " + id));
    }

    public Page<Libro> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("titulo").ascending());
        return libroRepository.findAll(pageable);
    }

    public List<Libro> getAll() {
        return libroRepository.findByDisponibleTrue();
    }

    public Libro findById(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    public Libro save(Libro libro) {
        return libroRepository.save(libro);
    }

    public Libro update(Long id, Libro libro) {
        libro.setId(id);
        return libroRepository.save(libro);
    }

    public void delete(Long id) {
        libroRepository.deleteById(id);
    }

    public Libro softDelete(Long id) {
        Libro libro = this.findById(id);
        if (libro != null) {
            libro.softDelete();
            return libroRepository.save(libro);
        }
        return null;
    }
}