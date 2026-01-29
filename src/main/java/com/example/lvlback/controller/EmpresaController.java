package com.example.lvlback.controller;

import com.example.lvlback.dto.request.EmpresaRequestDTO;
import com.example.lvlback.dto.response.EmpresaResponseDTO;
import com.example.lvlback.service.EmpresaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmpresaController {
    
    private final EmpresaService empresaService;
    
    @PostMapping
    public ResponseEntity<EmpresaResponseDTO> crearEmpresa(@Valid @RequestBody EmpresaRequestDTO requestDTO) {
        EmpresaResponseDTO empresa = empresaService.crearEmpresa(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresa);
    }
    
    @GetMapping
    public ResponseEntity<Page<EmpresaResponseDTO>> listarEmpresas(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        int pageIndex = Math.max(0, page - 1);
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageIndex, limit, Sort.by(sortDirection, sortBy));
        Page<EmpresaResponseDTO> empresas = empresaService.listarEmpresas(pageable);
        return ResponseEntity.ok(empresas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EmpresaResponseDTO> obtenerEmpresaPorId(@PathVariable String id) {
        EmpresaResponseDTO empresa = empresaService.obtenerEmpresaPorId(id);
        return ResponseEntity.ok(empresa);
    }
    
    
    @PatchMapping("/{id}")
    public ResponseEntity<EmpresaResponseDTO> actualizarEmpresa(
            @PathVariable String id,
            @RequestBody EmpresaRequestDTO requestDTO) {
        EmpresaResponseDTO empresa = empresaService.actualizarEmpresa(id, requestDTO);
        return ResponseEntity.ok(empresa);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpresa(@PathVariable String id) {
        empresaService.eliminarEmpresa(id);
        return ResponseEntity.noContent().build();
    }
}
