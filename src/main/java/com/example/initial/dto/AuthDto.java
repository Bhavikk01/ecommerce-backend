package com.example.initial.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthDto {

    private boolean status;
    private String authCode;
    private String UID;
    private String message;

    public AuthDto(boolean status, String message) {
        this.status = status;
        this.message = message;
    }
}
