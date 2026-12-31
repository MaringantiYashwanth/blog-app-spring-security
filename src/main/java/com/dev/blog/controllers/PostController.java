package com.dev.blog.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/posts")
public class PostController {
    @GetMapping
    public ResponseEntity<List<Object>> getAllPosts() {
        return ResponseEntity.ok(List.of());
    }
}
