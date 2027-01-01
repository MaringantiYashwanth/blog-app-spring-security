package com.dev.blog.services;

import com.dev.blog.domain.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
