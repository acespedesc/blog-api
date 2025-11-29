package com.example.blog_api.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthorDTO {
    private String id; // UUID como String
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private LocalDate fechaNacimiento;
    private String paisResidencia;
    private String correo;
}
