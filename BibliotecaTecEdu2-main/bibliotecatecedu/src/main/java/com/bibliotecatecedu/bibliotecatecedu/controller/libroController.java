package com.bibliotecatecedu.bibliotecatecedu.controller;

import com.bibliotecatecedu.bibliotecatecedu.model.libro;
import com.bibliotecatecedu.bibliotecatecedu.services.libroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
public class libroController {

    private final libroService libroService;

    public libroController(libroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public ResponseEntity<List<libro>> listar() {
        List<libro> libros = libroService.findAll();
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<libro> buscarPorId(@PathVariable Integer id) {
        libro libro = libroService.findById(id);
        if (libro == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(libro);
    }

    @PostMapping
    public ResponseEntity<libro> guardar(@RequestBody libro libro) {
        libro libroGuardado = libroService.save(libro);
        return ResponseEntity.status(201).body(libroGuardado);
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