package com.example.springwebapifinaltask.service;

import com.example.springwebapifinaltask.dto.Training;
import com.example.springwebapifinaltask.exception.TrainingNotFoundException;
import com.example.springwebapifinaltask.repository.TrainingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingService {
    private final TrainingRepository trainingRepository;

    public TrainingService(TrainingRepository trainingRepository) {
        this.trainingRepository = trainingRepository;
    }

    public List<Training> findAll() {
        return trainingRepository.findAll();
    }

    public Training save(Training training) {
        trainingRepository.insertTraining(training);
        return training;
    }

    public Training findById(int id) {
        Training training = trainingRepository.findById(id);

        if (training == null) {
            throw new TrainingNotFoundException(id);
        }

        return training;
    }
}
