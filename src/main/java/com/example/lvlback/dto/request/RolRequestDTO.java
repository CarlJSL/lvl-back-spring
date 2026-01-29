package com.example.lvlback.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RolRequestDTO(
    @NotBlank(message = "El nombre del rol es obligatorio")
    String name,
    
    String description
) {}
