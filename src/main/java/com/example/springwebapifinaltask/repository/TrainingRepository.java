package com.example.springwebapifinaltask.repository;

import com.example.springwebapifinaltask.dto.Training;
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
}
