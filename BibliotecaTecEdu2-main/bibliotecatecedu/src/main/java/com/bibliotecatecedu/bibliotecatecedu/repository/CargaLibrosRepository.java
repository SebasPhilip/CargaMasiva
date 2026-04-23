package com.bibliotecatecedu.bibliotecatecedu.repository;

import com.bibliotecatecedu.bibliotecatecedu.model.CargaLibros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CargaLibrosRepository extends JpaRepository<CargaLibros, Long> {
}
