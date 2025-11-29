package com.example.blog_api.service;
import com.example.blog_api.dto.AuthorDTO;
import com.example.blog_api.dto.request.CreateAuthorRequest;
import com.example.blog_api.exception.ResourceNotFoundException;
import com.example.blog_api.model.Author;
import com.example.blog_api.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AuthorServiceImplTest {
    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author;
    private UUID authorId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        authorId = UUID.randomUUID();
        author = Author.builder()
                .id(authorId)
                .nombres("Ana")
                .apellidoPaterno("Perez")
                .apellidoMaterno("Gomez")
                .correo("ana@mail.com")
                .paisResidencia("Chile")
                .build();
    }

    @Test
    void crearAutor_deberiaGuardarAutorYDevolverDTO() {
        CreateAuthorRequest request = new CreateAuthorRequest();
        request.setNombres("Luis");
        request.setApellidoPaterno("Lopez");
        request.setApellidoMaterno("Diaz");
        request.setCorreo("luis@mail.com");
        request.setPaisResidencia("Argentina");

        // No necesitamos mockear save porque solo nos interesa que se llame
        AuthorDTO dto = authorService.crearAutor(request);

        assertEquals("Luis", dto.getNombres());
        assertNotNull(dto.getId());
        verify(authorRepository).save(any(Author.class));
    }

    @Test
    void obtenerAutorPorId_autorExistente_deberiaDevolverDTO() {
        when(authorRepository.findById(authorId)).thenReturn(Optional.of(author));

        AuthorDTO dto = authorService.obtenerAutorPorId(authorId.toString());

        assertEquals("Ana", dto.getNombres());
        assertEquals(authorId.toString(), dto.getId());
    }

    @Test
    void obtenerAutorPorId_autorNoExistente_deberiaLanzarExcepcion() {
        UUID otroId = UUID.randomUUID();
        when(authorRepository.findById(otroId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> authorService.obtenerAutorPorId(otroId.toString()));
    }

    @Test
    void obtenerTodosLosAutores_deberiaDevolverListaDeDTOs() {
        List<Author> autores = new ArrayList<>();
        autores.add(author);

        when(authorRepository.findAll()).thenReturn(autores);

        List<AuthorDTO> dtos = authorService.obtenerTodosLosAutores();

        assertEquals(1, dtos.size());
        assertEquals("Ana", dtos.get(0).getNombres());
    }
}
