package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.User;

import java.util.UUID;

public interface UserService {

    User registerUser(String email, String rawPassword);

    User getUser(UUID userId);

    User getUserByEmail(String email);

}
