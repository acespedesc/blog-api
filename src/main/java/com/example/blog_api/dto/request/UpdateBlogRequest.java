package com.example.blog_api.dto.request;
import com.example.blog_api.model.Periodicity;
import lombok.Data;

@Data
public class UpdateBlogRequest {
    private String titulo;
    private String tema;
    private String contenido;
    private Periodicity periodicidad;
    private Boolean permiteComentarios;  // puede ser null si no se quiere actualizar
}
