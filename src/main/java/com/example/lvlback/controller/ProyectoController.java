package com.example.lvlback.controller;

import com.example.lvlback.dto.request.ProyectoRequestDTO;
import com.example.lvlback.dto.response.ProyectoResponseDTO;
import com.example.lvlback.service.ProyectoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProyectoController {
    
    private final ProyectoService proyectoService;
    
    @PostMapping
    public ResponseEntity<ProyectoResponseDTO> crearProyecto(
            @Valid @RequestBody ProyectoRequestDTO requestDTO) {
        ProyectoResponseDTO proyecto = proyectoService.crearProyecto(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(proyecto);
    }
    
    @GetMapping
    public ResponseEntity<Page<ProyectoResponseDTO>> listarProyectos(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        
        int pageIndex = Math.max(0, page - 1);
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageIndex, limit, Sort.by(sortDirection, sortBy));
        
        Page<ProyectoResponseDTO> proyectos = proyectoService.listarProyectos(pageable);
        return ResponseEntity.ok(proyectos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProyectoResponseDTO> obtenerProyectoPorId(@PathVariable String id) {
        ProyectoResponseDTO proyecto = proyectoService.obtenerProyectoPorId(id);
        return ResponseEntity.ok(proyecto);
    }
    
    @GetMapping("/search")
    public ResponseEntity<Page<ProyectoResponseDTO>> search(
            @RequestParam(required = false) String code,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String startDateFrom,
            @RequestParam(required = false) String startDateTo,
            @RequestParam(required = false) String endDateFrom,
            @RequestParam(required = false) String endDateTo,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String icon,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        
        java.time.LocalDateTime startFrom = startDateFrom != null ? java.time.LocalDate.parse(startDateFrom).atStartOfDay() : null;
        java.time.LocalDateTime startTo = startDateTo != null ? java.time.LocalDate.parse(startDateTo).atTime(23, 59, 59) : null;
        java.time.LocalDateTime endFrom = endDateFrom != null ? java.time.LocalDate.parse(endDateFrom).atStartOfDay() : null;
        java.time.LocalDateTime endTo = endDateTo != null ? java.time.LocalDate.parse(endDateTo).atTime(23, 59, 59) : null;
        
        int pageIndex = Math.max(0, page - 1);
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageIndex, limit, Sort.by(sortDirection, sortBy));
        
        Page<ProyectoResponseDTO> proyectos = proyectoService.search(
            code, name, status, startFrom, startTo, endFrom, endTo, category, icon, pageable);
        return ResponseEntity.ok(proyectos);
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<Page<ProyectoResponseDTO>> busquedaAvanzada(
            @RequestParam String texto,
            @PageableDefault(size = 10, sort = "name", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<ProyectoResponseDTO> proyectos = proyectoService.busquedaAvanzada(texto, pageable);
        return ResponseEntity.ok(proyectos);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<ProyectoResponseDTO> actualizarProyecto(
            @PathVariable String id,
            @RequestBody ProyectoRequestDTO requestDTO) {
        ProyectoResponseDTO proyecto = proyectoService.actualizarProyecto(id, requestDTO);
        return ResponseEntity.ok(proyecto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProyecto(@PathVariable String id) {
        proyectoService.eliminarProyecto(id);
        return ResponseEntity.noContent().build();
    }
}
