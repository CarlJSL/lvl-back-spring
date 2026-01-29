package com.example.lvlback.controller;

import com.example.lvlback.dto.request.ProjectMemberRequestDTO;
import com.example.lvlback.dto.response.ProjectMemberResponseDTO;
import com.example.lvlback.service.ProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/project-members")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProjectMemberController {

    private final ProjectMemberService projectMemberService;

    @PostMapping
    public ResponseEntity<ProjectMemberResponseDTO> agregarMiembro(@Valid @RequestBody ProjectMemberRequestDTO requestDTO) {
        ProjectMemberResponseDTO member = projectMemberService.agregarMiembro(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(member);
    }

    @GetMapping
    public ResponseEntity<Page<ProjectMemberResponseDTO>> listarTodos(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "joinedAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {
        int pageIndex = Math.max(0, page - 1);
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Pageable pageable = org.springframework.data.domain.PageRequest.of(pageIndex, limit, Sort.by(sortDirection, sortBy));
        return ResponseEntity.ok(projectMemberService.listarTodos(pageable));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProjectMemberResponseDTO>> listarMiembrosPorProyecto(@PathVariable String projectId) {
        List<ProjectMemberResponseDTO> members = projectMemberService.listarMiembrosPorProyecto(projectId);
        return ResponseEntity.ok(members);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProjectMemberResponseDTO>> listarProyectosPorUsuario(@PathVariable String userId) {
        List<ProjectMemberResponseDTO> projects = projectMemberService.listarProyectosPorUsuario(userId);
        return ResponseEntity.ok(projects);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectMemberResponseDTO> actualizarCargo(
            @PathVariable String id,
            @RequestBody ProjectMemberRequestDTO requestDTO) {
        ProjectMemberResponseDTO member = projectMemberService.actualizarCargo(id, requestDTO.getCargoId());
        return ResponseEntity.ok(member);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerMiembro(@PathVariable String id) {
        projectMemberService.removerMiembro(id);
        return ResponseEntity.noContent().build();
    }
}
