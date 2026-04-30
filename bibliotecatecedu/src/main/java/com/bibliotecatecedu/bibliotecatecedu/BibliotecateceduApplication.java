package com.bibliotecatecedu.bibliotecatecedu;

import com.bibliotecatecedu.bibliotecatecedu.model.Rol;
import com.bibliotecatecedu.bibliotecatecedu.model.Usuario;
import com.bibliotecatecedu.bibliotecatecedu.repository.UsuarioRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BibliotecateceduApplication {

	public static void main(String[] args) {
		SpringApplication.run(BibliotecateceduApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (usuarioRepository.findByUsername("admin").isEmpty()) {
				Usuario usuario = new Usuario();
				usuario.setUsername("admin");
				usuario.setPassword(passwordEncoder.encode("1234"));
				usuario.setRol(Rol.ROLE_ADMIN);
				usuarioRepository.save(usuario);
			}
		};
	}

}
