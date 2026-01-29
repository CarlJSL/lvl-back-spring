package com.example.lvlback.dto.response;

public record UsuarioResponseDTO(
    String id,
    String email,
    String firstName,
    String lastName,
    String phoneNumber,
    String profileImage,
    RolResponseDTO role,
    EmpresaResponseDTO company
) {}
