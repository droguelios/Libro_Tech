package com.example.LibroTech.controller;

import com.example.LibroTech.dto.LibroCreateDTO;
import com.example.LibroTech.dto.LibroResponseDTO;
import com.example.LibroTech.dto.LibroResumenDTO;
import com.example.LibroTech.model.Libro;
import com.example.LibroTech.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/libros")
@Tag(name = "Libros", description = "Operaciones relacionadas con la gestión de libros")
public class LibroController {

    private final LibroService libroService;

    @GetMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> obtenerLibro(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<LibroResponseDTO> crearLibro(@RequestBody LibroCreateDTO dto) {
        LibroResponseDTO nuevoLibro = libroService.crearLibro(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoLibro);
    }

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    @Operation(summary = "Obtener catálogo de libros con paginación Slice", description = "Retorna un fragmento (Slice) del catálogo con DTOs de resumen y metadatos de navegación.")
    @ApiResponse(responseCode = "200", description = "Operación exitosa")
    public ResponseEntity<Map<String, Object>> getCatalogo(
            @RequestParam(defaultValue = "0") int page) {

        Slice<LibroResumenDTO> slice = libroService.getCatalogo(page);

        // Construimos una respuesta con metadatos de navegación
        Map<String, Object> response = new HashMap<>();
        response.put("libros", slice.getContent());
        response.put("currentPage", slice.getNumber());
        response.put("pageSize", slice.getSize());
        response.put("hasNext", slice.hasNext());
        response.put("hasPrevious", slice.hasPrevious());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/paginated")
    @Operation(summary = "Obtener libros con paginación", description = "Permite listar libros divididos por páginas")
    public Page<Libro> getAllPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return libroService.findAll(page, size);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un libro por su ID")
    public Libro update(@PathVariable Long id, @RequestBody Libro libro) {
        return libroService.update(id, libro);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un libro por su ID (soft delete)")
    @ApiResponse(responseCode = "200", description = "Libro eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        Libro libro = libroService.softDelete(id);
        if (libro == null) {
            return ResponseEntity.notFound().build();
        }
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Libro eliminado correctamente");
        return ResponseEntity.ok(response);
    }

}
