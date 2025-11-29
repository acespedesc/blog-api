package com.example.blog_api.dto.request;
import com.example.blog_api.model.Periodicity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateBlogRequest {
    @NotBlank(message = "Id del autor es obligatorio")
    private String authorId;  // UUID del autor como String

    @NotBlank(message = "Título es obligatorio")
    private String titulo;

    private String tema;

    private String contenido;

    @NotNull(message = "Periodicidad es obligatoria")
    private Periodicity periodicidad;

    private boolean permiteComentarios;
}
