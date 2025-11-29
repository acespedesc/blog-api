package com.example.blog_api.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.UUID;

/**
 * Representa un comentario realizado sobre un blog.
 *
 * Nota:
 * - Esta clase NO es una entidad JPA.
 * - La persistencia se realiza en memoria usando CommentRepository.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Comment {

    /*Identificador único del comentario.*/
    private UUID id = UUID.randomUUID();

    /*Nombre de la persona que realiza el comentario.*/
    private String nombre;

    /*Correo electrónico de la persona que realiza el comentario.*/
    private String correo;

    /*País de residencia de la persona que realiza el comentario.*/
    private String pais;

    /*Contenido del comentario.*/
    private String contenido;

    /*Puntuación al blog, entre 0 y 10.*/
    private int puntuacion;
}
