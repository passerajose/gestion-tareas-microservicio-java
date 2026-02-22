package com.josepassera.microservicio_gestion_tareas.exception;

public class TareaNotFoundException extends RuntimeException {
    public TareaNotFoundException(Long id) {
        super("Tarea no encontrada con ID: " + id);
    }
}
