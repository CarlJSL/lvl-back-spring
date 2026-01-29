package com.example.lvlback.service;

import com.example.lvlback.dto.request.EmpresaRequestDTO;
import com.example.lvlback.dto.response.EmpresaResponseDTO;
import com.example.lvlback.entity.Empresa;
import com.example.lvlback.exception.ResourceNotFoundException;
import com.example.lvlback.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    @Transactional
    public EmpresaResponseDTO crearEmpresa(EmpresaRequestDTO requestDTO) {
        Empresa empresa = new Empresa();
        empresa.setName(requestDTO.name());
        empresa.setLogo(requestDTO.logo());
        empresa.setAddress(requestDTO.address());
        empresa.setPhone(requestDTO.phone());
        empresa.setWebsite(requestDTO.website());

        Empresa empresaGuardada = empresaRepository.save(empresa);
        return convertirADTO(empresaGuardada);
    }

    @Transactional(readOnly = true)
    public Page<EmpresaResponseDTO> listarEmpresas(Pageable pageable) {
        return empresaRepository.findAll(pageable)
                .map(this::convertirADTO);
    }

    @Transactional(readOnly = true)
    public EmpresaResponseDTO obtenerEmpresaPorId(String id) {
        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));
        return convertirADTO(empresa);
    }

    @Transactional
    public EmpresaResponseDTO actualizarEmpresa(String id, EmpresaRequestDTO requestDTO) {
        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));

        empresa.setName(requestDTO.name());
        empresa.setLogo(requestDTO.logo());
        empresa.setAddress(requestDTO.address());
        empresa.setPhone(requestDTO.phone());
        empresa.setWebsite(requestDTO.website());

        Empresa empresaActualizada = empresaRepository.save(empresa);
        return convertirADTO(empresaActualizada);
    }

    @Transactional
    public void eliminarEmpresa(String id) {
        if (!empresaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Empresa no encontrada");
        }
        empresaRepository.deleteById(id);
    }

    private EmpresaResponseDTO convertirADTO(Empresa empresa) {
        return new EmpresaResponseDTO(
            empresa.getId(),
            empresa.getName(),
            empresa.getLogo(),
            empresa.getAddress(),
            empresa.getPhone(),
            empresa.getWebsite()
        );
    }
}

