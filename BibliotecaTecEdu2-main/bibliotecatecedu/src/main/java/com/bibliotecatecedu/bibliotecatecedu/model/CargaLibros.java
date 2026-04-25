package com.bibliotecatecedu.bibliotecatecedu.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Carga Libros")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CargaLibros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL usa Identity habitualmente
    private Long id;

    private String codigo;
    private String titulo;
    private String autor;
    private String editorial;
    
}

