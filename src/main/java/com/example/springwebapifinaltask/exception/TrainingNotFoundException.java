package com.example.springwebapifinaltask.exception;

public class TrainingNotFoundException extends RuntimeException {
    public TrainingNotFoundException(int id) {
        super("指定されたIDの練習記録が見つかりません： " + id);
    }
}
