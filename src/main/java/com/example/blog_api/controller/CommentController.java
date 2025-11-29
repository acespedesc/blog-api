package com.example.blog_api.controller;

import com.example.blog_api.dto.CommentDTO;
import com.example.blog_api.dto.request.CreateCommentRequest;
import com.example.blog_api.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comentarios")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // Agregar comentario a un blog
    @PostMapping("/blog/{blogId}")
    public ResponseEntity<CommentDTO> agregarComentario(@PathVariable String blogId,
                                                        @Valid @RequestBody CreateCommentRequest request) {
        CommentDTO comentarioDTO = commentService.agregarComentario(blogId, request);
        return ResponseEntity.ok(comentarioDTO);
    }

    // Obtener todos los comentarios de un blog
    @GetMapping("/blog/{blogId}")
    public ResponseEntity<List<CommentDTO>> obtenerComentariosPorBlog(@PathVariable String blogId) {
        List<CommentDTO> comentarios = commentService.obtenerComentariosPorBlog(blogId);
        return ResponseEntity.ok(comentarios);
    }

    // Obtener un comentario individual
    @GetMapping("/blog/{blogId}/{comentarioId}")
    public ResponseEntity<CommentDTO> obtenerComentarioPorId(@PathVariable String blogId,
                                                             @PathVariable String comentarioId) {
        CommentDTO comentario = commentService.obtenerComentarioPorId(blogId, comentarioId);
        return ResponseEntity.ok(comentario);
    }




}
