package com.example.blog_api.dto;
import lombok.Data;

@Data
public class CommentDTO {
    private String id;        // UUID del comentario
    private String nombre;    // Nombre de la persona que comenta
    private String correo;    // Correo de la persona que comenta
    private String pais;      // País de residencia
    private String contenido; // Texto del comentario
    private int puntuacion;   // Puntuación del blog (0-10)
}
