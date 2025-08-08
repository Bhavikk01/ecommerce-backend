package com.example.initial.repository;

import com.example.initial.dto.AuthDto;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepo {

    public boolean checkUserExist(String email);
    public AuthDto registerUser(String email, String password, String name, String phone);
    public AuthDto loginUser(String email, String password);

}
