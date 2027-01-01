package com.dev.blog.services;

import com.dev.blog.domain.CreatePostRequest;
import com.dev.blog.domain.Post;
import com.dev.blog.domain.UpdatePostRequest;
import com.dev.blog.domain.User;

import java.util.List;
import java.util.UUID;

public interface PostService {
    List<Post> getAllPosts(UUID id, UUID tagId);
    List<Post> getDraftPosts(User user); // return all draft posts for the user
    Post createPost(User user, CreatePostRequest request);
    Post updatePost(UUID id, UpdatePostRequest request);
    Post getPostById(UUID id);
    Post getPost(UUID id);
    void deletePost(UUID id);
}
