package com.example.lvlback.dto.request;

import com.example.lvlback.entity.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record ProyectoRequestDTO(
    @NotBlank(message = "El código del proyecto es obligatorio")
    @Size(max = 50, message = "El código no puede exceder 50 caracteres")
    String code,
    
    @NotBlank(message = "El nombre del proyecto es obligatorio")
    String name,
    
    String description,
    String icon,
    
    @NotNull(message = "El estado es obligatorio")
    ProjectStatus status,
    
    LocalDateTime startDate,
    LocalDateTime endDate,
    String category,
    Boolean isShared,
    String companyId,
    String ownerId
) {}
