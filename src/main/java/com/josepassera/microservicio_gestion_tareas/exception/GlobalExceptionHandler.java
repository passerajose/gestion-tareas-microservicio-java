package com.josepassera.microservicio_gestion_tareas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {

    // Handler de TareaNotFoundException, por ID de tarea
    @ExceptionHandler(TareaNotFoundException.class)
    public ResponseEntity<String> handleTareaNotFoundException (TareaNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    // Handler para TareaAlreadyCompletedException
    @ExceptionHandler(TareaAlreadyCompletedException.class)
    public ResponseEntity<String> handleTareaAlreadyCompletedException(TareaAlreadyCompletedException ex) {
        return ResponseEntity.status(HttpStatus.NOT_MODIFIED).body(ex.getMessage());
    }
}
