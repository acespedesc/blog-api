package com.example.blog_api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateAuthorRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombres;

    @NotBlank(message = "Apellido paterno es obligatorio")
    private String apellidoPaterno;

    @NotBlank(message = "Apellido materno es obligatorio")
    private String apellidoMaterno;

    private LocalDate fechaNacimiento;

    @NotBlank(message = "País de residencia es obligatorio")
    private String paisResidencia;

    @Email(message = "Correo inválido")
    private String correo;
}
