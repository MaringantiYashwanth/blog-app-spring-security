package com.dev.blog.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/tags")
public class TagController {
    @GetMapping
    public ResponseEntity<List<Object>> getAllTags() {
        return ResponseEntity.ok(List.of());
    }
}
