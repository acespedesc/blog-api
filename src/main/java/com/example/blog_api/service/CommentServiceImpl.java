package com.example.blog_api.service;

import com.example.blog_api.dto.CommentDTO;
import com.example.blog_api.dto.request.CreateCommentRequest;
import com.example.blog_api.exception.BadRequestException;
import com.example.blog_api.exception.ResourceNotFoundException;
import com.example.blog_api.model.Blog;
import com.example.blog_api.model.Comment;
import com.example.blog_api.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService{
    private final BlogRepository blogRepository;



    @Override
    public CommentDTO agregarComentario(String blogId,CreateCommentRequest request) {
        Blog blog = blogRepository.findById(UUID.fromString(blogId))
                .orElseThrow(() -> new ResourceNotFoundException("Blog no encontrado"));

        if (!blog.isPermiteComentarios()) {
            throw new BadRequestException("Este blog no permite comentarios");
        }

        Comment comment = Comment.builder()
                .id(UUID.randomUUID())
                .nombre(request.getNombre())
                .correo(request.getCorreo())
                .pais(request.getPais())
                .contenido(request.getContenido())
                .puntuacion(request.getPuntuacion())
                .build();

        blog.getComentarios().add(comment);
        blogRepository.save(blog);

        return mapToDTO(comment);
    }

    @Override
    public List<CommentDTO> obtenerComentariosPorBlog(String blogId) {
        Blog blog = blogRepository.findById(UUID.fromString(blogId))
                .orElseThrow(() -> new ResourceNotFoundException("Blog no encontrado"));

        List<CommentDTO> comentariosDTO = new ArrayList<>();
        for (var comment : blog.getComentarios()) {
            comentariosDTO.add(mapToDTO(comment));
        }
        return comentariosDTO;
    }

    private CommentDTO mapToDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId().toString());
        dto.setNombre(comment.getNombre());
        dto.setCorreo(comment.getCorreo());
        dto.setPais(comment.getPais());
        dto.setContenido(comment.getContenido());
        dto.setPuntuacion(comment.getPuntuacion());
        return dto;
    }

    @Override
    public CommentDTO obtenerComentarioPorId(String blogId, String comentarioId) {
        Blog blog = blogRepository.findById(UUID.fromString(blogId))
                .orElseThrow(() -> new ResourceNotFoundException("Blog no encontrado"));

        Comment comentario = blog.getComentarios().stream()
                .filter(c -> c.getId().toString().equals(comentarioId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Comentario no encontrado"));

        return mapToDTO(comentario);
    }
}
