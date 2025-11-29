package com.example.blog_api.controller;

import com.example.blog_api.dto.BlogDTO;
import com.example.blog_api.dto.request.CreateBlogRequest;
import com.example.blog_api.dto.request.UpdateBlogRequest;
import com.example.blog_api.service.BlogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {
    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @PostMapping
    public ResponseEntity<BlogDTO> crearBlog(@Valid @RequestBody CreateBlogRequest request) {
        BlogDTO blogDTO = blogService.crearBlog(request);
        return new ResponseEntity<>(blogDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlogDTO> actualizarBlog(
            @PathVariable String id,
            @Valid @RequestBody UpdateBlogRequest request) {
        BlogDTO blogDTO = blogService.actualizarBlog(id, request);
        return ResponseEntity.ok(blogDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogDTO> obtenerBlog(@PathVariable String id) {
        BlogDTO blogDTO = blogService.obtenerBlogPorId(id);
        return ResponseEntity.ok(blogDTO);
    }

    @GetMapping
    public ResponseEntity<List<BlogDTO>> listarBlogs() {
        List<BlogDTO> blogs = blogService.obtenerTodosLosBlogs();
        return ResponseEntity.ok(blogs);
    }
}
