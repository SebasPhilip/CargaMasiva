package com.bibliotecatecedu.bibliotecatecedu.repository;

import com.bibliotecatecedu.bibliotecatecedu.model.Libros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibrosRepository extends JpaRepository<Libros, Long> {
}
