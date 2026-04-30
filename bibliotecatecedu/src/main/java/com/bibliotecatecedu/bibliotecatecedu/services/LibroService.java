package com.bibliotecatecedu.bibliotecatecedu.services;

import com.bibliotecatecedu.bibliotecatecedu.dto.LibroCargaMasivaRequest;
import com.bibliotecatecedu.bibliotecatecedu.model.Libro;
import com.bibliotecatecedu.bibliotecatecedu.repository.LibroRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class LibroService {

    private final LibroRepository libroRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> findAll() {
        return libroRepository.findAll();
    }

    public Libro findById(Integer id) {
        return libroRepository.findById(id).orElse(null);
    }

    public Libro save(Libro libro) {
        return libroRepository.save(libro);
    }

    public int cargarMasivo(List<LibroCargaMasivaRequest> libros) {
        int batchSize = 50;

        for (int i = 0; i < libros.size(); i++) {
            LibroCargaMasivaRequest request = libros.get(i);
            Libro libro = new Libro();
            libro.setTitulo(request.getTitulo());
            libro.setNombreAutor(request.getNombreAutor());
            libro.setEditorial(request.getEditorial());
            libro.setFechaLanzamiento(request.getFechaLanzamiento());
            libro.setFechaEdicion(request.getFechaEdicion());

            entityManager.persist(libro);

            if ((i + 1) % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }

        entityManager.flush();
        entityManager.clear();
        return libros.size();
    }

    public boolean deleteById(Integer id) {
        if (!libroRepository.existsById(id)) {
            return false;
        }
        libroRepository.deleteById(id);
        return true;
    }
}
