package com.example.initial.repository.impl;

import com.example.initial.dto.AuthDto;
import com.example.initial.entity.User;
import com.example.initial.repository.AuthRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AuthRepoImpl implements AuthRepo {

    List<User> allUsers = new ArrayList<>();
    User user;

    @Override
    public boolean checkUserExist(String email) {
        try {
            for (User user : allUsers) {
                if (user.getEmail().equals(email)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            System.out.println("Getting Exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public AuthDto registerUser(String email, String password, String name, String phone) {
        try {
            User user = new User();
            if (checkUserExist(email)) {
                return new AuthDto(false, "User Already exist");
            } else {
                user.setEmail(email);
                user.setName(name);
                user.setPassword(password);
                user.setPhone(phone);
                String uid = UUID.randomUUID().toString();
                user.setUserId(uid);
                allUsers.add(user);
                this.user = user;
                return new AuthDto(true, "", this.user.getUserId(), "User Created Successfully");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AuthDto loginUser(String email, String password) {
        try {
            for (User user : allUsers) {
                if (user.getEmail().equals(email)) {
                    if (!user.getPassword().equals(password)) {
                        return new AuthDto(false, "Incorrect user password");
                    } else {
                        this.user = user;
                        return new AuthDto(true, "", this.user.getUserId(), "User login successfully");
                    }
                }
            }
            return new AuthDto(false, "User not available");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
