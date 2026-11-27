package ru.sorm_data_loader_app.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class SormDataLoaderExceptionHandler {


    @ExceptionHandler(SormDataLoaderException.class)
    public ResponseEntity<SormDataLoaderError> handleExamException(SormDataLoaderException e) {
        SormDataLoaderError error = new SormDataLoaderError(
                e.getCode(),
                e.getMessage()
        );

        return ResponseEntity
                .status(e.getHttpStatus())
                .body(error);
    }
}