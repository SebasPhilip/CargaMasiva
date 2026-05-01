package com.bibliotecatecedu.bibliotecatecedu.services;

import com.bibliotecatecedu.bibliotecatecedu.dto.LibrosDto;
import com.bibliotecatecedu.bibliotecatecedu.model.Libros;
import com.bibliotecatecedu.bibliotecatecedu.repository.LibrosRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LibrosService {

    private final LibrosRepository repository;

    @PersistenceContext
    private EntityManager entityManager;

    public LibrosService(LibrosRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void procesarCarga(List<LibrosDto> listaDto) {
        int batchSize = 50;

        for (int i = 0; i < listaDto.size(); i++) {
            LibrosDto dto = listaDto.get(i);

            Libros libro = new Libros();
            libro.setCodigo(dto.getCodigo());
            libro.setTitulo(dto.getTitulo());
            libro.setAutor(dto.getAutor());
            libro.setEditorial(dto.getEditorial());

            entityManager.persist(libro);

            if (i > 0 && i % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
    }

    public List<Libros> obtenerTodos() {
        return repository.findAll();
    }

    public Optional<Libros> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public void actualizar(Long id, LibrosDto dto) {
        Libros libro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        libro.setCodigo(dto.getCodigo());
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setEditorial(dto.getEditorial());

        repository.save(libro);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Libro no encontrado");
        }

        repository.deleteById(id);
    }
}