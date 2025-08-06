package com.example.initial.controllers;

import com.example.initial.dto.AuthDto;
import com.example.initial.dto.UserDto;
import com.example.initial.entity.User;
import com.example.initial.services.impl.AuthServiceImpl;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthServiceImpl authService;

    @GetMapping("/login")
    public ResponseEntity<AuthDto> loginUser(@RequestParam(required = true) String email, @RequestParam(required = true) String password) {
        AuthDto authDto;
        try {
            authDto = authService.loginUser(email, password);
            return new ResponseEntity<AuthDto>(authDto, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new AuthDto(false, "An exception occurred: " + e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PostMapping("/createUser")
    public ResponseEntity<AuthDto> registerUser(@RequestBody UserDto user) {
        AuthDto authDto;
        try {
            authDto = authService.registerUser(user.getEmail(), user.getPassword(), user.getName(), user.getPhone());
            return new ResponseEntity<AuthDto>(authDto, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new AuthDto(false, "An exception occurred: " + e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
