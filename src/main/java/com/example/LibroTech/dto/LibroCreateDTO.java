package com.example.LibroTech.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.Set;

/**
 * DTO de entrada para crear o actualizar un Libro.
 */
public record LibroCreateDTO(
        @NotBlank(message = "El título no puede estar vacío")
        @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
        String titulo,

        @NotBlank(message = "El autor es obligatorio")
        String autor,

        @NotBlank(message = "El ISBN es obligatorio")
        @Size(min = 13, max = 13, message = "El ISBN debe tener exactamente 13 caracteres")
        String isbn,

        @NotNull(message = "La fecha de publicación es obligatoria")
        LocalDate fechaPublicacion,

        @NotNull(message = "El precio es obligatorio")
        @PositiveOrZero(message = "El precio debe ser mayor o igual a 0")
        Double precio,

        @NotNull(message = "La editorial es obligatoria")
        Long editorialId,

        @NotEmpty(message = "Debe asignar al menos un género al libro")
        Set<Long> generoIds // 👈 Corregido: Ahora cierra el paréntesis del record aquí abajo
) {}