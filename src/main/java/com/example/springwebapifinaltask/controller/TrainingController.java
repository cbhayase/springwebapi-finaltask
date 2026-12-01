package com.example.springwebapifinaltask.controller;

import com.example.springwebapifinaltask.dto.Training;
import com.example.springwebapifinaltask.service.TrainingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/trainings")
public class TrainingController {
    private final TrainingService trainingService;

    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @GetMapping
    public ResponseEntity<List<Training>> findAllTrainings() {
        List<Training> trainings = trainingService.findAll();
        return new ResponseEntity<>(trainings, HttpStatus.OK);
    }
}
