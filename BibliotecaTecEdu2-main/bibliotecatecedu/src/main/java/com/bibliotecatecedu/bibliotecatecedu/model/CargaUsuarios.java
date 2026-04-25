package com.bibliotecatecedu.bibliotecatecedu.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Carga Usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CargaUsuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL usa Identity habitualmente
    private Long id;

    private Integer run;
    private String nombre;
    private String apellido;

}
