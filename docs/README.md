# LibroTech - Sistema de Gestión de Bibliotecas

Proyecto Spring Boot 4.x con JPA, Thymeleaf, H2/PostgreSQL, Swagger.

## Endpoints
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/libros` | Listar libros |
| GET | `/api/libros/{id}` | Libro por ID |
| POST | `/api/libros` | Crear libro |
| PUT | `/api/libros/{id}` | Actualizar |
| DELETE | `/api/libros/{id}` | Eliminar |
| GET | `/admin/libros` | UI catálogo |
| GET | `/docs` | Swagger UI |
| GET | `/h2-console` | H2 console |

## Ejecutar
```bash
cd Downloads\LibroTech\LibroTech
.\mvnw spring-boot:run
```
