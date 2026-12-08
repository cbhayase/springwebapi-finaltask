package com.example.springwebapifinaltask.controller;

import com.example.springwebapifinaltask.dto.Training;
import com.example.springwebapifinaltask.service.TrainingService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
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
        return ResponseEntity.ok(trainings);
    }

    @PostMapping
    public ResponseEntity<Training> saveTraining(@RequestBody Training training, UriComponentsBuilder uriBuilder) {
        Training createdTraining = trainingService.save(training);
        URI location = uriBuilder.path("/api/trainings/{id}").buildAndExpand(createdTraining.getId()).toUri();
        return ResponseEntity.created(location).body(createdTraining);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Training> findById(@PathVariable int id) {
        Training training = trainingService.findById(id);
        return ResponseEntity.ok(training);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        trainingService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Training> update(@PathVariable int id, @RequestBody Training training) {
        trainingService.update(training, id);
        return ResponseEntity.ok(training);
    }
}
