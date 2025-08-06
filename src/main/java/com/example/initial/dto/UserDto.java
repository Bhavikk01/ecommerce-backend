package com.example.initial.dto;

import lombok.*;

@Data
@AllArgsConstructor
public class UserDto {
    private String email;
    private String phone;
    private String password;
    private String name;
}
