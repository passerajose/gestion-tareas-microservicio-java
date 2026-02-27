package com.josepassera.microservicio_gestion_tareas.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
Task {
    id: Long
    title: String
    description: String
    completed: boolean
    createdAt: LocalDateTime
}
*/

@Entity
@NoArgsConstructor // añade constructor vacío
public class TareaEntity {

    @Id // Esto sólo dice que es la PK -- no hace que se incremente solo
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Esto hace que se incremente sólo el id cada vez que se agrega una tarea a la BD
    private long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private boolean completed;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonIgnoreProperties("tareas") // Para evitar recursividad infinita en la serialización JSON (hay otras formas de resolverlo, esta no es la más profesional)
    private UsuarioEntity usuario;

    // Con @PrePersist Spring/JPA setea la fecha automáticamente cuando se hace repo.save(entity)
    // Este seteo también se puede hacer de forma manual en el service crearTareaService con tarea.setCreatedAt(LocalDateTime.now());
    @PrePersist
    protected void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public TareaEntity(String title, String description, boolean completed, UsuarioEntity usuario) {
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.usuario = usuario;
    }

    public TareaEntity(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public UsuarioEntity getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioEntity usuario) {
        this.usuario = usuario;
    }
}
