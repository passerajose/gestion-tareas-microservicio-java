package com.josepassera.microservicio_gestion_tareas.entity;

import com.josepassera.microservicio_gestion_tareas.entity.TareaEntity;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor // añade constructo vacío
public class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id se auto-incrementa el meter el registro en la BD
    private Long id;

    @Column
    private String nombre;

    @Column
    private Boolean activo;

    @OneToMany(mappedBy = "usuario")
    private List<TareaEntity> tareas;

    // constructors

    public UsuarioEntity(String nombre, Boolean activo, List<TareaEntity> tareas) {
        this.nombre = nombre;
        this.activo = activo;
        this.tareas = tareas;
    }

    // getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public List<TareaEntity> getTareas() {
        return tareas;
    }

    public void setTareas(List<TareaEntity> tareas) {
        this.tareas = tareas;
    }
}
