package com.bibliotecatecedu.bibliotecatecedu.controller;

import com.bibliotecatecedu.bibliotecatecedu.dto.LibrosDto;
import com.bibliotecatecedu.bibliotecatecedu.model.Libros;
import com.bibliotecatecedu.bibliotecatecedu.services.LibrosService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibrosController {

    private final LibrosService service;

    public LibrosController(LibrosService service) {
        this.service = service;
    }

    @PostMapping("/masivo")
    public ResponseEntity<?> cargarMasivo(@RequestBody List<LibrosDto> libros) {
        try {
            if (libros == null || libros.isEmpty()) {
                return ResponseEntity.badRequest().body("La lista está vacía");
            }

            long inicio = System.currentTimeMillis();

            service.procesarCarga(libros);

            long fin = System.currentTimeMillis();

            return ResponseEntity.ok(
                    "Éxito: " + libros.size() +
                    " libros procesados en " + (fin - inicio) + " ms"
            );

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error en carga masiva: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Libros>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @GetMapping("/{id}")
public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
    return service.obtenerPorId(id)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Libro no encontrado"));
}

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarLibro(
            @PathVariable Long id,
            @RequestBody LibrosDto dto) {
        try {
            service.actualizar(id, dto);
            return ResponseEntity.ok("Libro actualizado correctamente");

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarLibro(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.ok("Libro eliminado correctamente");

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}
