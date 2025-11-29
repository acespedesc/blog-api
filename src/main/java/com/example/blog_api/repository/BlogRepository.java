package com.example.blog_api.repository;
import com.example.blog_api.model.Blog;
import org.springframework.stereotype.Repository;

import java.util.*;
/**
 * Repositorio en memoria para la gestión de blogs.
 *
 * Nota:
 * - No utiliza base de datos.
 * - Los blogs se almacenan en un Map<UUID, Blog>.
 * - Proporciona operaciones CRUD básicas:
 *   save, findById, findAll, delete.
 */
@Repository
public class BlogRepository {
    private final Map<UUID, Blog> blogs = new HashMap<>();

    public Blog save(Blog blog) {
        blogs.put(blog.getId(), blog);
        return blog;
    }

    public Optional<Blog> findById(UUID id) {
        return Optional.ofNullable(blogs.get(id));
    }

    public List<Blog> findAll() {
        return new ArrayList<>(blogs.values());
    }

    public void delete(UUID id) {
        blogs.remove(id);
    }
}
