package com.bibliotecatecedu.bibliotecatecedu.repository;

import com.bibliotecatecedu.bibliotecatecedu.model.libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface libroRepository extends JpaRepository<libro, Integer> {
}
