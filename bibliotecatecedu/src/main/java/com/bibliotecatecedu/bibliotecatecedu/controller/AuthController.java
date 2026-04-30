package com.bibliotecatecedu.bibliotecatecedu.controller;

import com.bibliotecatecedu.bibliotecatecedu.dto.AuthResponse;
import com.bibliotecatecedu.bibliotecatecedu.dto.LoginRequest;
import com.bibliotecatecedu.bibliotecatecedu.model.Usuario;
import com.bibliotecatecedu.bibliotecatecedu.security.CustomUserDetailsService;
import com.bibliotecatecedu.bibliotecatecedu.security.JwtService;
import com.bibliotecatecedu.bibliotecatecedu.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final CustomUserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            UsuarioService usuarioService,
            CustomUserDetailsService userDetailsService,
            JwtService jwtService,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioService = usuarioService;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        Usuario usuario;
        try {
            usuario = usuarioService.findByUsername(request.getUsername());
        } catch (UsernameNotFoundException exception) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(usuario.getUsername());
        return new AuthResponse(jwtService.generateToken(userDetails));
    }
}
