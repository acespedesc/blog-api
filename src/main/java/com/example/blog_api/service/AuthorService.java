package com.example.blog_api.service;
import com.example.blog_api.dto.AuthorDTO;
import com.example.blog_api.dto.request.CreateAuthorRequest;

import java.util.List;
public interface AuthorService {
    AuthorDTO crearAutor(CreateAuthorRequest request);
    AuthorDTO obtenerAutorPorId(String id);
    List<AuthorDTO> obtenerTodosLosAutores();
}
