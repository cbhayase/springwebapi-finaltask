package com.example.springwebapifinaltask.mapper;

import com.example.springwebapifinaltask.dto.Training;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TrainingMapper {

    @Select("SELECT id, training_date, menu, comment, created_at FROM trainings ORDER BY created_at DESC")
    List<Training> findAll();
}
