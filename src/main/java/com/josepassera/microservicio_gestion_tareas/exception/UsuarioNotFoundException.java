package com.josepassera.microservicio_gestion_tareas.exception;

public class UsuarioNotFoundException extends RuntimeException {
    public UsuarioNotFoundException(Long id) {
        super("El usuario con id "+id+" no existe.");
    }
}
