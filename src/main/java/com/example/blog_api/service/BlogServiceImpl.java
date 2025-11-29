package com.example.blog_api.service;
import com.example.blog_api.dto.AuthorDTO;
import com.example.blog_api.dto.BlogDTO;
import com.example.blog_api.dto.CommentDTO;
import com.example.blog_api.dto.request.CreateBlogRequest;
import com.example.blog_api.dto.request.UpdateBlogRequest;
import com.example.blog_api.exception.ResourceNotFoundException;
import com.example.blog_api.model.Blog;
import com.example.blog_api.model.Author;
import com.example.blog_api.model.Comment;
import com.example.blog_api.repository.BlogRepository;
import com.example.blog_api.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BlogServiceImpl implements BlogService{
    private final BlogRepository blogRepository;
    private final AuthorRepository authorRepository;

    @Override
    public BlogDTO crearBlog(CreateBlogRequest request) {
        Author author = authorRepository.findById(UUID.fromString(request.getAuthorId()))
                .orElseThrow(() -> new ResourceNotFoundException("Autor no encontrado"));

        Blog blog = Blog.builder()
                .id(UUID.randomUUID())
                .author(author)
                .titulo(request.getTitulo())
                .tema(request.getTema())
                .contenido(request.getContenido())
                .periodicidad(request.getPeriodicidad())
                .permiteComentarios(request.isPermiteComentarios())
                .build();

        blogRepository.save(blog);
        return mapToDTO(blog);
    }

    @Override
    public BlogDTO actualizarBlog(String blogId, UpdateBlogRequest request) {
        Blog blog = blogRepository.findById(UUID.fromString(blogId))
                .orElseThrow(() -> new ResourceNotFoundException("Blog no encontrado"));

        // Guardar historial antes de actualizar
        Blog historial = Blog.builder()
                .id(blog.getId())
                .author(blog.getAuthor())
                .titulo(blog.getTitulo())
                .tema(blog.getTema())
                .contenido(blog.getContenido())
                .periodicidad(blog.getPeriodicidad())
                .permiteComentarios(blog.isPermiteComentarios())
                .build();

        blog.getHistorialActualizaciones().add(historial);

        // Actualizar campos si vienen en request
        if (request.getTitulo() != null) blog.setTitulo(request.getTitulo());
        if (request.getTema() != null) blog.setTema(request.getTema());
        if (request.getContenido() != null) blog.setContenido(request.getContenido());
        if (request.getPeriodicidad() != null) blog.setPeriodicidad(request.getPeriodicidad());
        if (request.getPermiteComentarios() != null) blog.setPermiteComentarios(request.getPermiteComentarios());

        blogRepository.save(blog);
        return mapToDTO(blog);
    }

    @Override
    public BlogDTO obtenerBlogPorId(String blogId) {
        Blog blog = blogRepository.findById(UUID.fromString(blogId))
                .orElseThrow(() -> new ResourceNotFoundException("Blog no encontrado"));
        return mapToDTO(blog);
    }

    @Override
    public List<BlogDTO> obtenerTodosLosBlogs() {
        return blogRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private BlogDTO mapToDTO(Blog blog) {
        BlogDTO dto = new BlogDTO();

        // ID del blog
        dto.setId(blog.getId().toString());

        // Autor mapeado a AuthorDTO
        AuthorDTO authorDTO = new AuthorDTO();
        authorDTO.setId(blog.getAuthor().getId().toString());
        authorDTO.setNombres(blog.getAuthor().getNombres());
        authorDTO.setApellidoPaterno(blog.getAuthor().getApellidoPaterno());
        authorDTO.setApellidoMaterno(blog.getAuthor().getApellidoMaterno());
        authorDTO.setFechaNacimiento(blog.getAuthor().getFechaNacimiento());
        authorDTO.setPaisResidencia(blog.getAuthor().getPaisResidencia());
        authorDTO.setCorreo(blog.getAuthor().getCorreo());

        dto.setAuthor(authorDTO);

        // Información básica del blog
        dto.setTitulo(blog.getTitulo());
        dto.setTema(blog.getTema());
        dto.setContenido(blog.getContenido());
        dto.setPeriodicidad(blog.getPeriodicidad());
        dto.setPermiteComentarios(blog.isPermiteComentarios());

        // Comentarios mapeados a CommentDTO
        List<CommentDTO> comentariosDTO = new ArrayList<>();
        for (Comment comment : blog.getComentarios()) {
            CommentDTO commentDTO = new CommentDTO();
            commentDTO.setId(comment.getId().toString());
            commentDTO.setNombre(comment.getNombre());
            commentDTO.setCorreo(comment.getCorreo());
            commentDTO.setPais(comment.getPais());
            commentDTO.setContenido(comment.getContenido());
            commentDTO.setPuntuacion(comment.getPuntuacion());
            comentariosDTO.add(commentDTO);
        }
        dto.setComentarios(comentariosDTO);

        // Resumen de puntuaciones
        if (!blog.getComentarios().isEmpty()) {
            int min = blog.getComentarios().stream().mapToInt(Comment::getPuntuacion).min().orElse(0);
            int max = blog.getComentarios().stream().mapToInt(Comment::getPuntuacion).max().orElse(0);
            double avg = blog.getComentarios().stream().mapToInt(Comment::getPuntuacion).average().orElse(0.0);
            dto.setPuntuacionMin(min);
            dto.setPuntuacionMax(max);
            dto.setPuntuacionPromedio(avg);
        } else {
            dto.setPuntuacionMin(0);
            dto.setPuntuacionMax(0);
            dto.setPuntuacionPromedio(0);
        }

        return dto;
    }
}
