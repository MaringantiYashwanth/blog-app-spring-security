package com.dev.blog.services;

import com.dev.blog.domain.Post;

import java.util.List;
import java.util.UUID;

public interface PostService {
    List<Post> getAllPosts(UUID id, UUID tagId);
}
