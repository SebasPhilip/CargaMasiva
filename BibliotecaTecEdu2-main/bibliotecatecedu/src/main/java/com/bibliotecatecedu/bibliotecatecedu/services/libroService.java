package com.bibliotecatecedu.bibliotecatecedu.services;

import com.bibliotecatecedu.bibliotecatecedu.model.libro;
import com.bibliotecatecedu.bibliotecatecedu.repository.libroRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class libroService {

    private final libroRepository libroRepository;

    public libroService(libroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<libro> findAll() {
        return libroRepository.findAll();
    }

    public libro findById(Integer id) {
        return libroRepository.findById(id).orElse(null);
    }

    public libro save(libro libro) {
        return libroRepository.save(libro);
    }

    public boolean deleteById(Integer id) {
        if (!libroRepository.existsById(id)) {
            return false;
        }
        libroRepository.deleteById(id);
        return true;
    }
}
