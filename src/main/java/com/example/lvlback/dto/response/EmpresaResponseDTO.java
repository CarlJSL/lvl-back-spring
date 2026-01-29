package com.example.lvlback.dto.response;

public record EmpresaResponseDTO(
    String id,
    String name,
    String logo,
    String address,
    String phone,
    String website
) {}
