package com.example.lvlback.dto.response;

public record AuthResponseDTO(
    String token,
    String tipo,
    UsuarioResponseDTO usuario
) {
    public AuthResponseDTO(String token, UsuarioResponseDTO usuario) {
        this(token, "Bearer", usuario);
    }
}
