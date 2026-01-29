package com.example.lvlback.controller;

import com.example.lvlback.dto.request.UsuarioRequestDTO;
import com.example.lvlback.dto.response.UsuarioResponseDTO;
import com.example.lvlback.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> crearUsuario(@Valid @RequestBody UsuarioRequestDTO requestDTO) {
        UsuarioResponseDTO nuevoUsuario = usuarioService.crearUsuario(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @GetMapping
    public ResponseEntity<Page<UsuarioResponseDTO>> listarUsuarios(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "email") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        int pageIndex = Math.max(0, page - 1);
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageIndex, limit, Sort.by(sortDirection, sortBy));
        return ResponseEntity.ok(usuarioService.listarUsuarios(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerUsuarioPorId(@PathVariable String id) {
        return ResponseEntity.ok(usuarioService.obtenerUsuarioPorId(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> actualizarUsuario(
            @PathVariable String id,
            @RequestBody UsuarioRequestDTO requestDTO) {
        return ResponseEntity.ok(usuarioService.actualizarUsuario(id, requestDTO));
    }
    
    @PatchMapping("/profile")
    public ResponseEntity<UsuarioResponseDTO> actualizarPerfil(
            Authentication authentication,
            @RequestBody UsuarioRequestDTO requestDTO) {
        return ResponseEntity.ok(usuarioService.actualizarPerfil(authentication.getName(), requestDTO));
    }
    
    @PatchMapping("/profile-image")
    public ResponseEntity<Map<String, String>> actualizarFotoPerfil(
            Authentication authentication,
            @RequestBody Map<String, String> body) {
        usuarioService.actualizarFotoPerfil(authentication.getName(), body.get("profileImage"));
        return ResponseEntity.ok(Map.of("message", "Imagen de perfil actualizada exitosamente"));
    }
    
    @DeleteMapping("/profile-image")
    public ResponseEntity<Map<String, String>> eliminarFotoPerfil(Authentication authentication) {
        usuarioService.eliminarFotoPerfil(authentication.getName());
        return ResponseEntity.ok(Map.of("message", "Imagen de perfil eliminada exitosamente"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable String id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
