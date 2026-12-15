package com.example.springwebapifinaltask.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    private int userid;
    private String username;
    private String password;
    private LocalDateTime createdAt;
}
