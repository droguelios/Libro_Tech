# Laboratorio 3: Arquitectura en Capas

## Objetivos
1. Separación Controller -> Service -> Repository
2. DTO
3. Scopes Singleton vs Prototype

## Capas
```java
@Repository
public class CoderRepository { ... }

@Service
public class CoderService {
    private final CoderRepository repository;
    public CoderService(CoderRepository repository) {
        this.repository = repository;
    }
}
```

## Reto
Limpia el controlador eliminando la lista y delegando al servicio.
