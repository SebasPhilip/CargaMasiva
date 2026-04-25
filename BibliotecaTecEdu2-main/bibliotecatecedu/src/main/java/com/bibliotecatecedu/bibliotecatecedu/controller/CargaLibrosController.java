package com.bibliotecatecedu.bibliotecatecedu.controller;

import com.bibliotecatecedu.bibliotecatecedu.dto.CargaLibrosDto;
import com.bibliotecatecedu.bibliotecatecedu.services.CargaLibrosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cargalibros")
public class CargaLibrosController {

    @Autowired
    private CargaLibrosService service;

    @PostMapping("/masivo")
    public ResponseEntity<?> cargar(@RequestBody List<CargaLibrosDto> cargaLibros) {
        try {
            if (cargaLibros == null || cargaLibros.isEmpty()) {
                return ResponseEntity.badRequest().body("La lista está vacía");
            }

            long inicio = System.currentTimeMillis();
            service.procesarCarga(cargaLibros);
            long fin = System.currentTimeMillis();

            return ResponseEntity.ok("Éxito: " + cargaLibros.size() + " procesados en " + (fin - inicio) + "ms");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error en la carga: " + e.getMessage());
        }
    }
}
