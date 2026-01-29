package com.example.lvlback.service;

import com.example.lvlback.dto.request.ProjectMemberRequestDTO;
import com.example.lvlback.dto.response.ProjectMemberResponseDTO;
import com.example.lvlback.entity.Cargo;
import com.example.lvlback.entity.ProjectMember;
import com.example.lvlback.entity.Proyecto;
import com.example.lvlback.entity.Usuario;
import com.example.lvlback.repository.CargoRepository;
import com.example.lvlback.repository.ProjectMemberRepository;
import com.example.lvlback.repository.ProyectoRepository;
import com.example.lvlback.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectMemberService {

    private final ProjectMemberRepository projectMemberRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProyectoRepository proyectoRepository;
    private final CargoRepository cargoRepository;

    @Transactional
    public ProjectMemberResponseDTO agregarMiembro(ProjectMemberRequestDTO request) {
        Usuario user = usuarioRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        Proyecto project = proyectoRepository.findById(request.getProjectId())
                .orElseThrow(() -> new EntityNotFoundException("Proyecto no encontrado"));

        if (projectMemberRepository.existsByUser_IdAndProject_Id(request.getUserId(), request.getProjectId())) {
            throw new IllegalArgumentException("El usuario ya es miembro del proyecto");
        }

        ProjectMember member = new ProjectMember();
        member.setUser(user);
        member.setProject(project);

        if (request.getCargoId() != null) {
            Cargo cargo = cargoRepository.findById(request.getCargoId())
                    .orElseThrow(() -> new EntityNotFoundException("Cargo no encontrado"));
            member.setCargo(cargo);
        }

        ProjectMember saved = projectMemberRepository.save(member);
        return mapToDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<ProjectMemberResponseDTO> listarMiembrosPorProyecto(String projectId) {
        return projectMemberRepository.findByProject_Id(projectId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<ProjectMemberResponseDTO> listarTodos(Pageable pageable) {
        return projectMemberRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public List<ProjectMemberResponseDTO> listarProyectosPorUsuario(String userId) {
        return projectMemberRepository.findByUser_Id(userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void removerMiembro(String id) {
        if (!projectMemberRepository.existsById(id)) {
            throw new EntityNotFoundException("Miembro no encontrado");
        }
        projectMemberRepository.deleteById(id);
    }

    @Transactional
    public ProjectMemberResponseDTO actualizarCargo(String id, String cargoId) {
        ProjectMember member = projectMemberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Miembro no encontrado"));

        if (cargoId != null) {
            Cargo cargo = cargoRepository.findById(cargoId)
                    .orElseThrow(() -> new EntityNotFoundException("Cargo no encontrado"));
            member.setCargo(cargo);
        } else {
            member.setCargo(null);
        }

        ProjectMember updated = projectMemberRepository.save(member);
        return mapToDTO(updated);
    }

    private ProjectMemberResponseDTO mapToDTO(ProjectMember member) {
        ProjectMemberResponseDTO dto = new ProjectMemberResponseDTO();
        dto.setId(member.getId());
        dto.setJoinedAt(member.getJoinedAt());

        if (member.getUser() != null) {
            dto.setUserId(member.getUser().getId());
            dto.setUserName(member.getUser().getFirstName() + " " + member.getUser().getLastName());
            dto.setUserEmail(member.getUser().getEmail());
        }

        if (member.getProject() != null) {
            dto.setProjectId(member.getProject().getId());
            dto.setProjectName(member.getProject().getName());
        }

        if (member.getCargo() != null) {
            dto.setCargoId(member.getCargo().getId());
            dto.setCargoName(member.getCargo().getName());
        }

        return dto;
    }
}

