package com.example.lvlback.service;

import com.example.lvlback.dto.request.RolRequestDTO;
import com.example.lvlback.dto.response.RolResponseDTO;
import com.example.lvlback.entity.Rol;
import com.example.lvlback.repository.RolRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class RolService {

    private final RolRepository rolRepository;

    @Transactional
    public RolResponseDTO crearRol(RolRequestDTO request) {
        if (rolRepository.findByName(request.name()).isPresent()) {
            throw new IllegalArgumentException("El rol ya existe");
        }

        Rol rol = new Rol();
        rol.setName(request.name());
        rol.setDescription(request.description());

        Rol guardado = rolRepository.save(rol);
        return mapEntityToResponse(guardado);
    }

    @Transactional(readOnly = true)
    public Page<RolResponseDTO> listarRoles(Pageable pageable) {
        return rolRepository.findAll(pageable)
                .map(this::mapEntityToResponse);
    }

    @Transactional(readOnly = true)
    public RolResponseDTO obtenerRolPorId(String id) {
        Rol rol = rolRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rol no encontrado con ID: " + id));
        return mapEntityToResponse(rol);
    }

    @Transactional
    public RolResponseDTO actualizarRol(String id, RolRequestDTO request) {
        Rol rol = rolRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rol no encontrado con ID: " + id));

        if (request.name() != null) rol.setName(request.name());
        if (request.description() != null) rol.setDescription(request.description());

        Rol actualizado = rolRepository.save(rol);
        return mapEntityToResponse(actualizado);
    }

    @Transactional
    public void eliminarRol(String id) {
        if (!rolRepository.existsById(id)) {
            throw new EntityNotFoundException("Rol no encontrado con ID: " + id);
        }
        rolRepository.deleteById(id);
    }

    private RolResponseDTO mapEntityToResponse(Rol rol) {
        return new RolResponseDTO(
            rol.getId(),
            rol.getName(),
            rol.getDescription()
        );
    }
}

