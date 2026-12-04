package com.example.springwebapifinaltask.exception;

public class TrainingNotFoundException extends RuntimeException {
    public TrainingNotFoundException(int id) {
        super("指定されたIDのノートが見つかりません： " + id);
    }
}
