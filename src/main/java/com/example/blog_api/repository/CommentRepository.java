package com.example.blog_api.repository;

import org.springframework.stereotype.Repository;

import com.example.blog_api.model.Comment;
import java.util.*;

@Repository
public class CommentRepository {
    private final Map<UUID, Comment> comments = new HashMap<>();

    /**
     * Guarda o actualiza un comentario en memoria.
     * @param comment Comentario a guardar
     * @return Comentario guardado
     */
    public Comment save(Comment comment) {
        comments.put(comment.getId(), comment);
        return comment;
    }

    /**
     * Busca un comentario por su ID.
     * @param id UUID del comentario
     * @return Optional con el comentario encontrado, vacío si no existe
     */
    public Optional<Comment> findById(UUID id) {
        return Optional.ofNullable(comments.get(id));
    }

    /**
     * Obtiene la lista de todos los comentarios.
     * @return Lista de comentarios
     */
    public List<Comment> findAll() {
        return new ArrayList<>(comments.values());
    }

    /**
     * Elimina un comentario por su ID.
     * @param id UUID del comentario a eliminar
     */
    public void delete(UUID id) {
        comments.remove(id);
    }
}
