package com.example.springwebapifinaltask.mapper;

import com.example.springwebapifinaltask.dto.Training;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TrainingMapper {

    @Select("SELECT id, training_date, menu, comment, created_at FROM trainings ORDER BY created_at DESC")
    List<Training> findAll();

    @Insert("INSERT INTO trainings (training_date, menu, comment) VALUES (#{trainingDate}, #{menu}, #{comment})")
    @Options(useGeneratedKeys = true, keyProperty = "id,createdAt", keyColumn = "id,created_at")
    int insert(Training training);

    @Select("SELECT id, training_date, menu, comment, created_at FROM trainings WHERE id =#{id}")
    Training findById(int id);

    @Delete("DELETE FROM trainings WHERE id = #{id}")
    int delete(int id);

    @Update("UPDATE trainings SET training_date = #{trainingDate}, menu = #{menu}, comment = #{comment} WHERE id = #{id}")
    int update(Training training);
}
