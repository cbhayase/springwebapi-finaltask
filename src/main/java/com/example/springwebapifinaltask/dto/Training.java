package com.example.springwebapifinaltask.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Training {
    private int id;
    private LocalDate trainingDate;
    private String menu;
    private String comment;
    private LocalDateTime createdAt;
}
