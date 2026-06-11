# Laboratorio 2: Controladores y Comunicación REST

## Objetivos
1. @GetMapping y @PostMapping
2. @RequestParam vs @PathVariable vs @RequestBody
3. CRUD básico

## Ejemplo
```java
@RestController
@RequestMapping("/api/coders")
public class CoderController {
    @GetMapping("/{id}")
    public Coder getById(@PathVariable Long id) { ... }

    @PostMapping
    public Coder create(@RequestBody Coder coder) { ... }
}
```

## Reto
Implementa PUT y DELETE.
