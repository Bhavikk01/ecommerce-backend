package com.example.initial.repository;

import com.example.initial.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo {

    public User getUserById(String userId);

    public User getUserByName(String name);

    public User getUserByPhone(String phone);
}
