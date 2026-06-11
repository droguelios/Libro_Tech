package com.example.LibroTech.controller;

import com.example.LibroTech.dto.LibroCreateDTO;
import com.example.LibroTech.model.Editorial;
import com.example.LibroTech.model.Libro;
import com.example.LibroTech.repository.EditorialRepository;
import com.example.LibroTech.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/admin/libros")
public class LibroUIController {

    private final LibroService libroService;
    private final EditorialRepository editorialRepository;


    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        // Debemos inyectar un objeto vacío en el modelo para que el formulario se enlace
        model.addAttribute("libroCreateDTO", new LibroCreateDTO(null, null, null, null, null, null, null));
        return "libros/formulario";
    }

    @PostMapping("/guardar")
    public String guardarLibro(
            @Valid @ModelAttribute("libroCreateDTO") LibroCreateDTO dto,
            BindingResult bindingResult, // DEBE IR JUSTO DESPUÉS DEL OBJETO VALIDADO
            Model model) {

        // Si la validación falla, recargamos la MISMA VISTA
        if (bindingResult.hasErrors()) {
            // Thymeleaf usará el BindingResult automáticamente
            return "libros/formulario";
        }

        libroService.crearLibro(dto);
        return "redirect:/admin/libros"; // Patrón PRG (Post-Redirect-Get) si tiene éxito
    }






    public LibroUIController(LibroService libroService, EditorialRepository editorialRepository) {
        this.libroService = libroService;
        this.editorialRepository = editorialRepository;
    }

    @GetMapping
    public String listar(Model model) {
        List<Libro> libros = libroService.getAll();
        model.addAttribute("libros", libros);
        model.addAttribute("tituloPantalla", "Catálogo de libros - Dashboard");
        return "index";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("editoriales", editorialRepository.findAll());
        model.addAttribute("tituloPantalla", "Registrar nuevo libro");
        return "formulario";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        libroService.softDelete(id);
        return "redirect:/admin/libros";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("libro") Libro libro,
                          @RequestParam("editorialId") Long editorialId,
                          Model model) {
        LocalDate fechaActual = LocalDate.now();

        if (libro.getFechaPublicacion() != null && libro.getFechaPublicacion().isAfter(fechaActual)) {
            model.addAttribute("errorAnio", "La fecha de publicación no puede ser mayor a la fecha actual (" + fechaActual + ").");
            model.addAttribute("editoriales", editorialRepository.findAll());
            model.addAttribute("tituloPantalla", "Registrar nuevo libro (Corrección)");
            return "formulario";
        }

        // Buscar la editorial y asignarla al libro
        Editorial editorial = editorialRepository.findById(editorialId).orElse(null);
        libro.setEditorial(editorial);

        libroService.save(libro);
        return "redirect:/admin/libros";


    }

}
