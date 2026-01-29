package com.example.lvlback.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDTO(
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe ser un email válido")
    String email,
    
    @NotBlank(message = "La contraseña es obligatoria")
    String password,
    
    @NotBlank(message = "El nombre es obligatorio")
    String firstName,
    
    @NotBlank(message = "El apellido es obligatorio")
    String lastName,
    
    String phoneNumber,
    String profileImage,
    String companyId,
    
    String roleId
) {}
