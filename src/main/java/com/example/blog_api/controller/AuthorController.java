package com.example.blog_api.controller;

import com.example.blog_api.dto.AuthorDTO;
import com.example.blog_api.dto.request.CreateAuthorRequest;
import com.example.blog_api.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autores")
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorDTO> crearAutor(@Valid @RequestBody CreateAuthorRequest request) {
        AuthorDTO autorDTO = authorService.crearAutor(request);
        return new ResponseEntity<>(autorDTO, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDTO> obtenerAutor(@PathVariable String id) {
        AuthorDTO autorDTO = authorService.obtenerAutorPorId(id);
        return ResponseEntity.ok(autorDTO);
    }

    @GetMapping
    public ResponseEntity<List<AuthorDTO>> listarAutores() {
        List<AuthorDTO> autores = authorService.obtenerTodosLosAutores();
        return ResponseEntity.ok(autores);
    }
}
