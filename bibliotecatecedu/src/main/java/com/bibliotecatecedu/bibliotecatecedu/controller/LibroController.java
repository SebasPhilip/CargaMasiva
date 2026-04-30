package com.bibliotecatecedu.bibliotecatecedu.controller;

import com.bibliotecatecedu.bibliotecatecedu.dto.LibroCargaMasivaRequest;
import com.bibliotecatecedu.bibliotecatecedu.model.Libro;
import com.bibliotecatecedu.bibliotecatecedu.services.LibroService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/v1/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public ResponseEntity<List<Libro>> listar() {
        List<Libro> libros = libroService.findAll();
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Integer id) {
        Libro libro = libroService.findById(id);
        if (libro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(libro);
    }

    @PostMapping
    public ResponseEntity<Libro> guardar(@RequestBody Libro libro) {
        Libro libroGuardado = libroService.save(libro);
        return ResponseEntity.status(201).body(libroGuardado);
    }

    @PostMapping("/masivo")
    public ResponseEntity<String> cargarMasivo(
            @RequestBody @NotEmpty List<@Valid LibroCargaMasivaRequest> libros) {
        long inicio = System.currentTimeMillis();
        int totalProcesado = libroService.cargarMasivo(libros);
        long fin = System.currentTimeMillis();

        return ResponseEntity.ok("Exito: " + totalProcesado + " libros cargados en " + (fin - inicio) + "ms");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = libroService.deleteById(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
