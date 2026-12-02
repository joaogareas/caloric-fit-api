package com.areas.caloric_lift_api.exception;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    public ResponseEntity<Map<String, String>> tratarErro(RuntimeException ex)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("Erro não encontrado", ex.getMessage()));
    }
}
