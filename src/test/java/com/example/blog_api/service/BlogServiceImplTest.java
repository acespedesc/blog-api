package com.example.blog_api.service;

import com.example.blog_api.dto.BlogDTO;
import com.example.blog_api.dto.request.CreateBlogRequest;
import com.example.blog_api.exception.ResourceNotFoundException;
import com.example.blog_api.model.Author;
import com.example.blog_api.model.Blog;
import com.example.blog_api.model.Periodicity;
import com.example.blog_api.repository.AuthorRepository;
import com.example.blog_api.repository.BlogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class BlogServiceImplTest {
    @Mock
    private BlogRepository blogRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BlogServiceImpl blogService;

    private Author author;
    private UUID authorId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        authorId = UUID.randomUUID();
        author = Author.builder()
                .id(authorId)
                .nombres("María")
                .apellidoPaterno("López")
                .apellidoMaterno("Torres")
                .correo("maria@example.com")
                .build();
    }

    @Test
    void crearBlog_deberiaRetornarBlogDTO() {
        CreateBlogRequest request = new CreateBlogRequest();
        request.setAuthorId(authorId.toString());
        request.setTitulo("Recetas Saludables");
        request.setTema("Cocina");
        request.setContenido("Contenido del blog");
        request.setPeriodicidad(Periodicity.SEMANAL);
        request.setPermiteComentarios(true);

        when(authorRepository.findById(authorId)).thenReturn(Optional.of(author));
        when(blogRepository.save(any(Blog.class))).thenAnswer(i -> i.getArguments()[0]);

        BlogDTO blogDTO = blogService.crearBlog(request);

        assertNotNull(blogDTO.getId());
        assertEquals("Recetas Saludables", blogDTO.getTitulo());
        assertEquals("María", blogDTO.getAuthor().getNombres());
    }

    @Test
    void obtenerBlogPorId_noEncontrado_deberiaLanzarExcepcion() {
        UUID blogId = UUID.randomUUID();
        when(blogRepository.findById(blogId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> blogService.obtenerBlogPorId(blogId.toString()));
    }
}
