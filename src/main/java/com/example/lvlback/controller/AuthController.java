package com.example.lvlback.controller;

import com.example.lvlback.dto.request.UsuarioLoginRequestDTO;
import com.example.lvlback.dto.request.UsuarioRequestDTO;
import com.example.lvlback.dto.response.AuthResponseDTO;
import com.example.lvlback.dto.response.UsuarioResponseDTO;
import com.example.lvlback.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Slf4j
public class AuthController {
    
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> registrar(@Valid @RequestBody UsuarioRequestDTO requestDTO) {
        log.info("Registrando usuario: {}", requestDTO.email());
        return ResponseEntity.ok(authService.registrar(requestDTO));
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> iniciarSesion(@Valid @RequestBody UsuarioLoginRequestDTO requestDTO) {
        log.info("Usuario autenticando: {}", requestDTO.email());       
        return ResponseEntity.ok(authService.iniciarSesion(requestDTO));
    }
    
    @GetMapping("/validate")
    public ResponseEntity<UsuarioResponseDTO> validarToken(Authentication authentication) {
        return ResponseEntity.ok(authService.obtenerPerfil(authentication.getName()));
    }
    
    @GetMapping("/profile")
    public ResponseEntity<UsuarioResponseDTO> obtenerPerfil(Authentication authentication) {
        return ResponseEntity.ok(authService.obtenerPerfil(authentication.getName()));
    }
}
