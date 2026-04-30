package com.bibliotecatecedu.bibliotecatecedu.repository;

import com.bibliotecatecedu.bibliotecatecedu.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Integer> {
}
