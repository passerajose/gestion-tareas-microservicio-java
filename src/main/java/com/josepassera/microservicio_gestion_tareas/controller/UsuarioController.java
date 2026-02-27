package com.josepassera.microservicio_gestion_tareas.controller;

import com.josepassera.microservicio_gestion_tareas.dto.*;
import com.josepassera.microservicio_gestion_tareas.entity.UsuarioEntity;
import com.josepassera.microservicio_gestion_tareas.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Listar todos los usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listarUsuarios () {
        List<UsuarioDto> usuarioDtoList = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarioDtoList);
    }

    // Obtener todos los usuarios con PAGINACION
    // @RequestParam -> http://localhost:8080/api/usuarios/page?page=0&size=5 -> obtiene la primera página con 5 items por página
    @GetMapping("/page")
    public ResponseEntity<Page<UsuarioEntity>> listarUsuariosPaginacion (@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size); // page: nro de página; size: tamaño de la página
        return ResponseEntity.ok(usuarioService.listarUsuariosPaginacion(pageable));
    }

    // Mostrar usuario por id
    @GetMapping("/{user_id}")
    public ResponseEntity<UsuarioDto> mostrarUsuarioPorId(@PathVariable Long user_id) {
        return ResponseEntity.ok(usuarioService.mostrarUsuarioPorId(user_id));
    }

    // Retorna el número total de tareas por usuario
    // Tiene: un query custom con @Query, un DTO propio UsuarioTareasCountDTO
    @GetMapping("/tareas")
    public ResponseEntity<List<UsuarioTareasCountDTO>> countTareasByUsuario () {
        return ResponseEntity.ok(usuarioService.countTareasByUsuario());
    }

    // Mostrar las tareas de un usuario por su id
    @GetMapping("/tareas/{user_id}")
    public ResponseEntity<List<TareaDto>> listarTareasPorUsuarioId(@PathVariable Long user_id) {
        return ResponseEntity.ok(usuarioService.listarTareasPorUsuarioId(user_id));
    }

    // Crear usuario
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // para no usar ResponseEntity.ok() // también muy utilizado en excepciones
    public UsuarioDto crearUsuario (@Valid @RequestBody CrearUsuarioDto dto) {
        UsuarioDto usuarioDto = usuarioService.crearUsuarioService(dto);
        return usuarioDto;
    }

    // Crear usuario ---- otra forma con ResponseEntity para retornar status http
//    @PostMapping
//    public ResponseEntity<UsuarioDto> crearUsuario2 (@Valid @RequestBody CrearUsuarioDto dto) {
//        UsuarioDto usuarioDto = usuarioService.crearUsuarioService(dto);
//        return ResponseEntity.ok(usuarioDto);
//    }

    // Actualizar un usuario por su id
    @PutMapping("/{user_id}")
    public ResponseEntity<UsuarioDto> actualizarUsuarioPorId (@PathVariable Long user_id, @Valid @RequestBody ActualizarUsuarioDto dto) {
        UsuarioDto usuarioDto = usuarioService.actualizarUsuarioPorIdService(user_id, dto);
        return ResponseEntity.ok(usuarioDto);
    }

    // Eliminar un usuario por su id
    @DeleteMapping("/{user_id}")
    public void eliminarUsuarioPorId (@PathVariable Long user_id) {
        usuarioService.eliminarUsuarioPorIdService(user_id);
    }
}

