package com.example.lvlback.service;

import com.example.lvlback.dto.request.CargoRequestDTO;
import com.example.lvlback.dto.response.CargoResponseDTO;
import com.example.lvlback.entity.Cargo;
import com.example.lvlback.exception.ResourceNotFoundException;
import com.example.lvlback.repository.CargoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CargoService {
    
    private final CargoRepository cargoRepository;
    
    @Transactional
    public CargoResponseDTO crearCargo(CargoRequestDTO requestDTO) {
        Cargo cargo = new Cargo();
        cargo.setName(requestDTO.name());
        cargo.setDescription(requestDTO.description());
        
        Cargo cargoGuardado = cargoRepository.save(cargo);
        return convertirADTO(cargoGuardado);
    }
    
    @Transactional(readOnly = true)
    public Page<CargoResponseDTO> listarCargos(Pageable pageable) {
        return cargoRepository.findAll(pageable)
            .map(this::convertirADTO);
    }
    
    @Transactional(readOnly = true)
    public CargoResponseDTO obtenerCargoPorId(String id) {
        Cargo cargo = cargoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cargo no encontrado"));
        return convertirADTO(cargo);
    }
    
    @Transactional
    public CargoResponseDTO actualizarCargo(String id, CargoRequestDTO requestDTO) {
        Cargo cargo = cargoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cargo no encontrado"));
        
        cargo.setName(requestDTO.name());
        cargo.setDescription(requestDTO.description());
        
        Cargo cargoActualizado = cargoRepository.save(cargo);
        return convertirADTO(cargoActualizado);
    }
    
    @Transactional
    public void eliminarCargo(String id) {
        if (!cargoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cargo no encontrado");
        }
        cargoRepository.deleteById(id);
    }
    
    private CargoResponseDTO convertirADTO(Cargo cargo) {
        return new CargoResponseDTO(
            cargo.getId(),
            cargo.getName(),
            cargo.getDescription()
        );
    }
}

