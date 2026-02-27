package com.josepassera.microservicio_gestion_tareas.exception;

public class TareaAlreadyCompletedException extends RuntimeException {
    public TareaAlreadyCompletedException(Long id) {
        super("La tarea con id " + id + " ya ha sido completada.");
    }
}
