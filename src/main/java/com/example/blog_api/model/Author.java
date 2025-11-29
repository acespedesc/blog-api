package com.example.blog_api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Representa un autor de blog.
 * <p>
 * Nota: Esta clase NO es una entidad JPA.
 * La persistencia se realiza en memoria usando repositorios basados en Map.
 * No se requiere base de datos para este proyecto de evaluación.
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Author {
    private UUID id = UUID.randomUUID();
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private LocalDate fechaNacimiento;
    private String paisResidencia;
    private String correo;
}