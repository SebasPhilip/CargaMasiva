package com.bibliotecatecedu.bibliotecatecedu.repository;

import com.bibliotecatecedu.bibliotecatecedu.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);
}
