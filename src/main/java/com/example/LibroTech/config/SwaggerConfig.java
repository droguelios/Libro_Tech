package com.example.LibroTech.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "LibroTech API",
        version = "1.0",
        description = "API para la gestión de libros, editoriales y géneros.",
        contact = @Contact(name = "Soporte LibroTech", email = "soporte@librotech.com")
    )
)
public class SwaggerConfig {
}
