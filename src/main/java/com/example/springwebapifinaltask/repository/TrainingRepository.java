package com.example.springwebapifinaltask.repository;

import com.example.springwebapifinaltask.dto.Training;
import com.example.springwebapifinaltask.exception.TrainingNotFoundException;
import com.example.springwebapifinaltask.mapper.TrainingMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TrainingRepository {
    private final TrainingMapper trainingMapper;

    public TrainingRepository(TrainingMapper trainingMapper) {
        this.trainingMapper = trainingMapper;
    }

    public List<Training> findAll() {
        return trainingMapper.findAll();
    }

    public int insertTraining(Training training) {
        return trainingMapper.insert(training);
    }

    public Training findById(int id) {
        return trainingMapper.findById(id);
    }

    public boolean delete(int id) {
        return trainingMapper.delete(id) == 1;
    }

    public Training update(Training training) {
        if (trainingMapper.update(training) == 0) {
            throw new TrainingNotFoundException(training.getId());
        }
        return training;
    }
}
