package com.example.lvlback.controller;

import com.example.lvlback.dto.request.RolRequestDTO;
import com.example.lvlback.dto.response.RolResponseDTO;
import com.example.lvlback.service.RolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RolController {

    private final RolService rolService;

    @PostMapping
    public ResponseEntity<RolResponseDTO> crearRol(@Valid @RequestBody RolRequestDTO requestDTO) {
        RolResponseDTO rol = rolService.crearRol(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(rol);
    }

    @GetMapping
    public ResponseEntity<Page<RolResponseDTO>> listarRoles(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        int pageIndex = Math.max(0, page - 1);
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageIndex, limit, Sort.by(sortDirection, sortBy));
        Page<RolResponseDTO> roles = rolService.listarRoles(pageable);
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolResponseDTO> obtenerRolPorId(@PathVariable String id) {
        RolResponseDTO rol = rolService.obtenerRolPorId(id);
        return ResponseEntity.ok(rol);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<RolResponseDTO> actualizarRol(
            @PathVariable String id,
            @RequestBody RolRequestDTO requestDTO) {
        RolResponseDTO rol = rolService.actualizarRol(id, requestDTO);
        return ResponseEntity.ok(rol);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRol(@PathVariable String id) {
        rolService.eliminarRol(id);
        return ResponseEntity.noContent().build();
    }
}
