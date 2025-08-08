package com.example.initial.controllers;

import com.example.initial.dto.AuthDto;
import com.example.initial.dto.UserDto;
import com.example.initial.repository.AuthRepo;
import com.example.initial.repository.impl.AuthRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthRepo authRepo;

    @GetMapping("/login")
    public ResponseEntity<AuthDto> loginUser(@RequestParam String email, @RequestParam String password) {
        AuthDto authDto;
        try {
            authDto = authRepo.loginUser(email, password);
            return new ResponseEntity<AuthDto>(authDto, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new AuthDto(false, "An exception occurred: " + e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PostMapping("/createUser")
    public ResponseEntity<AuthDto> registerUser(@RequestBody UserDto user) {
        AuthDto authDto;
        try {
            authDto = authRepo.registerUser(user.getEmail(), user.getPassword(), user.getName(), user.getPhone());
            return new ResponseEntity<AuthDto>(authDto, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new AuthDto(false, "An exception occurred: " + e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
