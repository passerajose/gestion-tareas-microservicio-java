package com.josepassera.microservicio_gestion_tareas.controller;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.CrearTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.TareaDto;
import com.josepassera.microservicio_gestion_tareas.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    @Autowired
    private TareaService service;

    // Mostrar Tarea por ID, se pasa el Id de la Tarea
    @GetMapping("/{id}")
    public ResponseEntity<TareaDto> getTareaById(@PathVariable Long id) {
        TareaDto dto = service.obtenerTareaPorIdService(id);
        return ResponseEntity.ok(dto);
    }

    // Listar todas las tareas
    @GetMapping({"", "/"})
    public ResponseEntity<List<TareaDto>> listarTareas() {
        List<TareaDto> listaDto = service.listarTareasService();
        return ResponseEntity.ok(listaDto);
    }

    // Crear una tarea, se pasa el JSON de la tarea
    @PostMapping({"/tarea"})
    public ResponseEntity<TareaDto> crearTarea(@Valid @RequestBody CrearTareaDto crearTareaDto) {
        TareaDto dto = service.crearTareaService(crearTareaDto);
        return ResponseEntity.ok(dto);
    }

    // Actualizar tarea por ID
    @PutMapping("/{id}")
    public ResponseEntity<TareaDto> actualizarTarea(@PathVariable Long id, @Valid @RequestBody ActualizarTareaDto dto) {
        return ResponseEntity.ok(service.actualizarTareaService(id, dto));
    }

    @DeleteMapping("/{id}")
    public void eliminarTarea(@PathVariable Long id) {
        service.eliminarTareaPorIdService(id);
    }
}
