package com.example.blog_api.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.example.blog_api.model.Periodicity;

/**
 * Representa un blog creado por un autor.
 *</>
 * Nota:
 * - Esta clase NO es una entidad JPA.
 * - La persistencia se realiza en memoria usando BlogRepository.
 * - Mantiene historial de actualizaciones y lista de comentarios.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Blog {

    /*Identificador único del blog.*/
    private UUID id = UUID.randomUUID();

    /*Autor que creó el blog.*/
    private Author author;

    /*Título del blog.*/
    private String titulo;

    /*Tema del blog.*/
    private String tema;

    /* Contenido del blog.*/
    private String contenido;

    /*Periodicidad de publicación del blog.*/
    private Periodicity periodicidad;

    /* Indica si el blog permite comentarios.*/
    private boolean permiteComentarios;

    /* Lista de comentarios asociados al blog.*/
    @Builder.Default
    private List<Comment> comentarios = new ArrayList<>();

    /* Historial de actualizaciones del blog.*/
    @Builder.Default
    private List<Blog> historialActualizaciones = new ArrayList<>();
}
