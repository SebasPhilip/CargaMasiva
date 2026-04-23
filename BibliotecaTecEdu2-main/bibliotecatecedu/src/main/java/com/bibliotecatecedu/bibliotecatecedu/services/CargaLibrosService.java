package com.bibliotecatecedu.bibliotecatecedu.services;

import com.bibliotecatecedu.bibliotecatecedu.dto.CargaLibrosDto;
import com.bibliotecatecedu.bibliotecatecedu.model.CargaLibros;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CargaLibrosService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void procesarCarga(List<CargaLibrosDto> listaDto) {
        int batchSize = 50;

        for (int i = 0; i < listaDto.size(); i++) {
            CargaLibrosDto dto = listaDto.get(i);
            
            CargaLibros  cargaLibros   = new CargaLibros();
            cargaLibros.setCodigo (dto.getCodigo());
            cargaLibros.setTitulo(dto.getTitulo());
            cargaLibros.setAutor(dto.getAutor());
            cargaLibros.setEditorial(dto.getEditorial());
        

            entityManager.persist(cargaLibros);

            // Cada 50 registros, enviamos a la BD y limpiamos RAM
            if (i > 0 && i % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
    }
}