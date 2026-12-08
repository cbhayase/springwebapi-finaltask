package com.example.springwebapifinaltask.service;

import com.example.springwebapifinaltask.dto.Training;
import com.example.springwebapifinaltask.exception.TrainingArgumentNotValidException;
import com.example.springwebapifinaltask.exception.TrainingNotFoundException;
import com.example.springwebapifinaltask.repository.TrainingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        if (training.getComment() == null || training.getComment().isEmpty()) {
            throw new TrainingArgumentNotValidException("なし");
        }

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

    public boolean delete(int id) {
        if (!trainingRepository.delete(id)) {
            throw new TrainingNotFoundException(id);
        }
        return true;
    }

    @Transactional
    public Training update(Training training, int id) {
        if (training.getComment() == null || training.getComment().isEmpty()) {
            throw new TrainingArgumentNotValidException("なし");
        }

        Training targetTraining = trainingRepository.findById(id);
        if (targetTraining == null) {
            throw new TrainingNotFoundException(id);
        }

        training.setId(id);
        training.setCreatedAt(targetTraining.getCreatedAt());
        return trainingRepository.update(training);
    }
}
