package com.example.lvlback.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CargoRequestDTO(
    @NotBlank(message = "El nombre del cargo es obligatorio")
    String name,
    
    String description
) {}
