package com.example.lvlback.dto.response;

import com.example.lvlback.entity.ProjectStatus;
import java.time.LocalDateTime;

public record ProyectoResponseDTO(
    String id,
    String code,
    String name,
    String description,
    String icon,
    ProjectStatus status,
    LocalDateTime startDate,
    LocalDateTime endDate,
    String category,
    Boolean isShared,
    String ownerId,
    String ownerName,
    String ownerEmail,
    String companyId,
    String companyName
) {}
