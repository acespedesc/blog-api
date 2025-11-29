package com.example.blog_api.repository;

import com.example.blog_api.model.Author;
import org.springframework.stereotype.Repository;

import java.util.*;
/**
 * Repositorio en memoria para la gestión de autores.
 *
 * Nota:
 * - No utiliza base de datos.
 * - Los autores se almacenan en un Map<UUID, Author>.
 * - Proporciona operaciones CRUD básicas:
 *   save, findById, findAll, delete.
 */
@Repository
public class AuthorRepository {
    private final Map<UUID, Author> authors = new HashMap<>();

    public Author save(Author author) {
        authors.put(author.getId(), author);
        return author;
    }

    public Optional<Author> findById(UUID id) {
        return Optional.ofNullable(authors.get(id));
    }

    public List<Author> findAll() {
        return new ArrayList<>(authors.values());
    }

    public void delete(UUID id) {
        authors.remove(id);
    }
}
