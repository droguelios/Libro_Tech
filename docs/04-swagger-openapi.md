# Laboratorio: Documentación con Swagger & OpenAPI 3

## Configuración
Agregar springdoc-openapi-starter-webmvc-ui al pom.xml.
Acceder a: `http://localhost:8080/swagger-ui.html`

## Personalización
```java
@Configuration
@OpenAPIDefinition(
    info = @Info(title = "LibroTech API", version = "1.0")
)
public class SwaggerConfig {}
```

## Reto
Documenta endpoints con @Operation, @ApiResponse, @Tag.
Cambia la ruta a /docs con `springdoc.swagger-ui.path`.
