package com.bibliotecatecedu.bibliotecatecedu.services;

import com.bibliotecatecedu.bibliotecatecedu.dto.CargaUsuariosDto;
import com.bibliotecatecedu.bibliotecatecedu.model.CargaUsuarios;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CargaUsuariosService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void procesarCarga(List<CargaUsuariosDto> listaDto) {
        int batchSize = 50;

        for (int i = 0; i < listaDto.size(); i++) {
            CargaUsuariosDto dto = listaDto.get(i);
            
            CargaUsuarios  cargaUsuarios  = new CargaUsuarios();
            cargaUsuarios.setRun (dto.getRun());
            cargaUsuarios.setNombre(dto.getNombre());
            cargaUsuarios.setApellido(dto.getApellido());
        

            entityManager.persist(cargaUsuarios);

            // Cada 50 registros, enviamos a la BD y limpiamos RAM
            if (i > 0 && i % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
    }
}
