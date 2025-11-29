package com.example.blog_api.service;
import com.example.blog_api.dto.CommentDTO;
import com.example.blog_api.dto.request.CreateCommentRequest;
import java.util.List;

public interface CommentService {
    CommentDTO agregarComentario(String blogId,CreateCommentRequest request);
    List<CommentDTO> obtenerComentariosPorBlog(String blogId);

    CommentDTO obtenerComentarioPorId(String blogId, String comentarioId);
}
