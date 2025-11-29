package com.example.blog_api.service;
import com.example.blog_api.dto.CommentDTO;
import com.example.blog_api.dto.request.CreateCommentRequest;
import com.example.blog_api.exception.BadRequestException;
import com.example.blog_api.exception.ResourceNotFoundException;
import com.example.blog_api.model.Blog;
import com.example.blog_api.model.Comment;
import com.example.blog_api.repository.BlogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class CommentServiceImplTest {
    @Mock
    private BlogRepository blogRepository;

    @InjectMocks
    private CommentServiceImpl commentService;

    private Blog blog;
    private UUID blogId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        blogId = UUID.randomUUID();
        blog = Blog.builder()
                .id(blogId)
                .comentarios(new ArrayList<>())
                .permiteComentarios(true)
                .build();
    }

    @Test
    void agregarComentario_deberiaAgregarComentario() {
        CreateCommentRequest request = new CreateCommentRequest();
        request.setNombre("Carlos");
        request.setCorreo("carlos@example.com");
        request.setPais("Chile");
        request.setContenido("Excelente blog");
        request.setPuntuacion(9);

        when(blogRepository.findById(blogId)).thenReturn(Optional.of(blog));
        when(blogRepository.save(blog)).thenReturn(blog);

        CommentDTO commentDTO = commentService.agregarComentario(blogId.toString(), request);

        assertNotNull(commentDTO.getId());
        assertEquals("Carlos", commentDTO.getNombre());
        assertEquals(1, blog.getComentarios().size());
    }

    @Test
    void agregarComentario_noPermiteComentarios_deberiaLanzarExcepcion() {
        blog.setPermiteComentarios(false);
        when(blogRepository.findById(blogId)).thenReturn(Optional.of(blog));

        CreateCommentRequest request = new CreateCommentRequest();
        request.setNombre("Carlos");
        request.setCorreo("carlos@example.com");
        request.setPais("Chile");
        request.setContenido("Excelente blog");
        request.setPuntuacion(9);

        assertThrows(BadRequestException.class,
                () -> commentService.agregarComentario(blogId.toString(), request));
    }

    @Test
    void obtenerComentariosPorBlog_noEncontrado_deberiaLanzarExcepcion() {
        UUID otroBlogId = UUID.randomUUID();
        when(blogRepository.findById(otroBlogId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> commentService.obtenerComentariosPorBlog(otroBlogId.toString()));
    }
}
