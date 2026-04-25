package com.bibliotecatecedu.bibliotecatecedu.controller;

import com.bibliotecatecedu.bibliotecatecedu.dto.CargaUsuariosDto;
import com.bibliotecatecedu.bibliotecatecedu.services.CargaUsuariosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cargausuarios")
public class CargaUsuariosController {

    @Autowired
    private CargaUsuariosService service;

    @PostMapping("/masivo")
    public ResponseEntity<?> cargar(@RequestBody List<CargaUsuariosDto> cargaUsuarios) {
        try {
            if (cargaUsuarios == null || cargaUsuarios.isEmpty()) {
                return ResponseEntity.badRequest().body("La lista está vacía");
            }

            long inicio = System.currentTimeMillis();
            service.procesarCarga(cargaUsuarios);
            long fin = System.currentTimeMillis();

            return ResponseEntity.ok("Éxito: " + cargaUsuarios.size() + " procesados en " + (fin - inicio) + "ms");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error en la carga: " + e.getMessage());
        }
    }
}
