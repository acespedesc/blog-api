package com.example.blog_api.dto;
import com.example.blog_api.model.Periodicity;
import lombok.Data;

import java.util.List;

@Data
public class BlogDTO {
    private String id; // UUID como String
    private AuthorDTO author; // información del autor
    private String titulo;
    private String tema;
    private String contenido;
    private Periodicity periodicidad;
    private boolean permiteComentarios;
    private List<CommentDTO> comentarios; // lista de comentarios

    // Resumen de puntuaciones
    private int puntuacionMin;
    private int puntuacionMax;
    private double puntuacionPromedio;
}
