package com.example.LibroTech.repository;

import com.example.LibroTech.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Pageable;
import com.example.LibroTech.dto.LibroResumenDTO;

import java.util.Optional;
import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    boolean existsByIsbn(String isbn);
    /**
     * Proyección JPQL con constructor de Record.
     * - Usa "new" para construir el DTO directamente en la consulta.
     * - JOIN con Editorial para obtener nombre y país en UNA sola query.
     * - Ordena por fecha de publicación descendente.
     * - Retorna Slice para evitar COUNT innecesario.
     */
    @Query("""
        SELECT new com.example.LibroTech.dto.LibroResumenDTO(
            l.id,
            l.titulo,
            l.fechaPublicacion,
            l.precio,
            l.editorial.nombre,
            l.editorial.pais
        )
        FROM Libro l
        JOIN l.editorial
        ORDER BY l.fechaPublicacion DESC
        """)
    Slice<LibroResumenDTO> findAllLibroResumenes(Pageable pageable);

    /**
     * Carga un libro con sus relaciones (Editorial + Géneros) en UNA sola query.
     * Sin @EntityGraph, acceder a libro.getEditorial() o libro.getGeneros()
     * dispararía consultas adicionales (N+1).
     */
    @EntityGraph(attributePaths = {"editorial", "generos"})
    Optional<Libro> findById(Long id);

    /**
     * Lista completa con carga ansiosa de relaciones.
     * Útil para el panel de administración donde se necesitan todos los datos.
     */
    @EntityGraph(attributePaths = {"editorial", "generos"})
    @Query("SELECT l FROM Libro l ORDER BY l.fechaPublicacion DESC")
    List<Libro> findAllWithRelations();

    List<Libro> findByDisponibleTrue();

}






