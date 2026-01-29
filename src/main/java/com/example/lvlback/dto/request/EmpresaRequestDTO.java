package com.example.lvlback.dto.request;

import jakarta.validation.constraints.NotBlank;

public record EmpresaRequestDTO(
    @NotBlank(message = "El nombre de la empresa es obligatorio")
    String name,
    
    String logo,
    String address,
    String phone,
    String website
) {}
