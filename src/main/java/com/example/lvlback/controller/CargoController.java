package com.example.lvlback.controller;

import com.example.lvlback.dto.request.CargoRequestDTO;
import com.example.lvlback.dto.response.CargoResponseDTO;
import com.example.lvlback.service.CargoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cargos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CargoController {
    
    private final CargoService cargoService;
    
    @PostMapping
    public ResponseEntity<CargoResponseDTO> crearCargo(@Valid @RequestBody CargoRequestDTO requestDTO) {
        CargoResponseDTO cargo = cargoService.crearCargo(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(cargo);
    }
    
    @GetMapping
    public ResponseEntity<Page<CargoResponseDTO>> listarCargos(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        int pageIndex = Math.max(0, page - 1);
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageIndex, limit, Sort.by(sortDirection, sortBy));
        Page<CargoResponseDTO> cargos = cargoService.listarCargos(pageable);
        return ResponseEntity.ok(cargos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CargoResponseDTO> obtenerCargoPorId(@PathVariable String id) {
        CargoResponseDTO cargo = cargoService.obtenerCargoPorId(id);
        return ResponseEntity.ok(cargo);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<CargoResponseDTO> actualizarCargo(
            @PathVariable String id,
            @RequestBody CargoRequestDTO requestDTO) {
        CargoResponseDTO cargo = cargoService.actualizarCargo(id, requestDTO);
        return ResponseEntity.ok(cargo);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCargo(@PathVariable String id) {
        cargoService.eliminarCargo(id);
        return ResponseEntity.noContent().build();
    }
}

