# Laboratorio 1: Inmersión en el Ecosistema Spring Boot

## Objetivos
1. Inicializar un proyecto profesional con Spring Initializr
2. Comprender el ciclo de vida de los Beans gestionados por Spring
3. Implementar la comunicación entre capas usando Inyección por Constructor
4. Exponer el primer Endpoint REST funcional

## Creación del Proyecto
1. Ir a [start.spring.io](https://start.spring.io)
2. Configurar: Maven, Java 21, Spring Boot 4.x
3. Dependencias: Spring Web, Lombok, DevTools, JPA, H2, Thymeleaf, Springdoc OpenAPI

## Inyección de Dependencias
```java
@Service
public class GreetingService { ... }

@RestController
public class GreetingController {
    private final GreetingService service;
    public GreetingController(GreetingService service) {
        this.service = service;
    }
}
```

## Reto
Crear un endpoint `GET /tasks/count` usando @Service y @RestController.
