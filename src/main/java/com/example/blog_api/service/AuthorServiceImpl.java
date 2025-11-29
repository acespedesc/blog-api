package com.example.blog_api.service;

import com.example.blog_api.dto.AuthorDTO;
import com.example.blog_api.dto.request.CreateAuthorRequest;
import com.example.blog_api.exception.ResourceNotFoundException;
import com.example.blog_api.model.Author;
import com.example.blog_api.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService{
    private final AuthorRepository authorRepository;

    @Override
    public AuthorDTO crearAutor(CreateAuthorRequest request) {
        Author author = Author.builder()
                .id(UUID.randomUUID())
                .nombres(request.getNombres())
                .apellidoPaterno(request.getApellidoPaterno())
                .apellidoMaterno(request.getApellidoMaterno())
                .fechaNacimiento(request.getFechaNacimiento())
                .paisResidencia(request.getPaisResidencia())
                .correo(request.getCorreo())
                .build();

        authorRepository.save(author);
        return mapToDTO(author);
    }

    @Override
    public AuthorDTO obtenerAutorPorId(String id) {
        Author author = authorRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new ResourceNotFoundException("Autor no encontrado"));
        return mapToDTO(author);
    }

    @Override
    public List<AuthorDTO> obtenerTodosLosAutores() {
        return authorRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private AuthorDTO mapToDTO(Author author) {
        AuthorDTO dto = new AuthorDTO();
        dto.setId(author.getId().toString());
        dto.setNombres(author.getNombres());
        dto.setApellidoPaterno(author.getApellidoPaterno());
        dto.setApellidoMaterno(author.getApellidoMaterno());
        dto.setFechaNacimiento(author.getFechaNacimiento());
        dto.setPaisResidencia(author.getPaisResidencia());
        dto.setCorreo(author.getCorreo());
        return dto;
    }
}
