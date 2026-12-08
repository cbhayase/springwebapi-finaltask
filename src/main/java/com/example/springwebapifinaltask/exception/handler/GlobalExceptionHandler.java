package com.example.springwebapifinaltask.exception.handler;

import com.example.springwebapifinaltask.dto.Training;
import com.example.springwebapifinaltask.exception.TrainingArgumentNotValidException;
import com.example.springwebapifinaltask.exception.TrainingNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(TrainingNotFoundException.class)
    public ResponseEntity<String> handlerTrainingFoundException(TrainingNotFoundException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TrainingArgumentNotValidException.class)
    public ResponseEntity<String> handleTrainingArgumentNotValidException(TrainingArgumentNotValidException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
