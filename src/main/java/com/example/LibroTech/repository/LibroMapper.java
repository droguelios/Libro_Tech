package com.example.LibroTech.repository; // O el package exacto donde lo tengas guardado

import com.example.LibroTech.dto.LibroCreateDTO;
import com.example.LibroTech.dto.LibroResponseDTO;
import com.example.LibroTech.model.Genero;
import com.example.LibroTech.model.Libro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface LibroMapper {

    // 1. Mapeo de Entidad a DTO de Respuesta (El que ya tenías que funciona bien)
    @Mapping(source = "editorial.nombre", target = "nombreEditorial")
    @Mapping(source = "generos", target = "generos", qualifiedByName = "mapGenerosToNombres")
    LibroResponseDTO toResponseDTO(Libro libro);

    // 2. Mapeo de DTO de Creación a Entidad Base (¡El que te faltaba y causa el error!)
    // Le decimos que ignore 'editorial' y 'generos' porque los seteas tú a mano en el Service
    @Mapping(target = "editorial", ignore = true)
    @Mapping(target = "generos", ignore = true)
    Libro toEntity(LibroCreateDTO dto);

    // Método auxiliar para extraer solo los nombres de los géneros
    @Named("mapGenerosToNombres")
    default Set<String> mapGenerosToNombres(Set<Genero> generos) {
        if (generos == null) return null;
        return generos.stream().map(Genero::getNombre).collect(Collectors.toSet());
    }
}