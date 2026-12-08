package com.bank.transaction.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> runTimeExceptionHandler(RuntimeException exception) {
        Map<String, Object> map = Map.of("message", exception.getMessage());
        return ResponseEntity.ok(map);

    }
}
