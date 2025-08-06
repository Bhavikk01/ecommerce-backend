package com.example.initial.services;

import com.example.initial.dto.AuthDto;
import com.example.initial.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthService {

    public AuthDto registerUser(User user);

    public AuthDto loginUser(String email, String password);

}
