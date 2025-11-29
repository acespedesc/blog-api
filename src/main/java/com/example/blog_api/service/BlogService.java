package com.example.blog_api.service;

import com.example.blog_api.dto.BlogDTO;
import com.example.blog_api.dto.request.CreateBlogRequest;
import com.example.blog_api.dto.request.UpdateBlogRequest;

import java.util.List;

public interface BlogService {
    BlogDTO crearBlog(CreateBlogRequest request);
    BlogDTO actualizarBlog(String blogId, UpdateBlogRequest request);
    BlogDTO obtenerBlogPorId(String blogId);
    List<BlogDTO> obtenerTodosLosBlogs();
}
