package com.josepassera.microservicio_gestion_tareas.controller;

import com.josepassera.microservicio_gestion_tareas.dto.ActualizarTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.CrearTareaDto;
import com.josepassera.microservicio_gestion_tareas.dto.TareaDto;
import com.josepassera.microservicio_gestion_tareas.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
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

    // Crear una tarea para un usuario ya existente, se pasa el JSON de la tarea y el id del usuario
    @PostMapping({"/tarea"})
    public ResponseEntity<TareaDto> crearTarea(@RequestParam Long user_id, @Valid @RequestBody CrearTareaDto crearTareaDto) {
        TareaDto dto = service.crearTareaService(user_id, crearTareaDto);

        // Esto construye la URL completa incluyendo dominio y puerto: http://localhost:8080/tareas/15 al cual el cliente puede acceder para ver la tarea creada, sería el GetMapping de la linea 24
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(dto.getId())
                .toUri();
        // Se devuelve la ubiacion donde fue creada la tarea, el código REST (201 cuando se ha creado correctamente), y el body del objeto dto
        return ResponseEntity
                .created(location)
                .body(dto);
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
