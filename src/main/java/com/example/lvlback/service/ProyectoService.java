package com.example.lvlback.service;

import com.example.lvlback.dto.request.ProyectoRequestDTO;
import com.example.lvlback.dto.response.ProyectoResponseDTO;
import com.example.lvlback.entity.Empresa;
import com.example.lvlback.entity.ProjectMember;
import com.example.lvlback.entity.Proyecto;
import com.example.lvlback.entity.Usuario;
import com.example.lvlback.exception.ResourceNotFoundException;
import com.example.lvlback.repository.EmpresaRepository;
import com.example.lvlback.repository.ProjectMemberRepository;
import com.example.lvlback.repository.ProyectoRepository;
import com.example.lvlback.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EmpresaRepository empresaRepository;
    private final ProjectMemberRepository projectMemberRepository;

    @Transactional
    public ProyectoResponseDTO crearProyecto(ProyectoRequestDTO requestDTO) {
        String ownerId = requestDTO.ownerId();
        if (ownerId == null) {
             throw new IllegalArgumentException("El ownerId es obligatorio"); 
        }
        
        Usuario owner = usuarioRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Proyecto proyecto = new Proyecto();
        proyecto.setCode(requestDTO.code());
        proyecto.setName(requestDTO.name());
        proyecto.setDescription(requestDTO.description());
        proyecto.setIcon(requestDTO.icon() != null ? requestDTO.icon() : "Ã°Å¸â€œâ€¹");
        proyecto.setStatus(requestDTO.status());
        proyecto.setStartDate(requestDTO.startDate());
        proyecto.setEndDate(requestDTO.endDate());
        proyecto.setCategory(requestDTO.category());
        proyecto.setIsShared(requestDTO.isShared() != null ? requestDTO.isShared() : false);
        proyecto.setOwner(owner);

        if (requestDTO.companyId() != null) {
            Empresa company = empresaRepository.findById(requestDTO.companyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));
            proyecto.setCompany(company);
        }

        Proyecto proyectoGuardado = proyectoRepository.save(proyecto);

        if (proyecto.getIsShared() && proyecto.getCompany() != null) {
            autoAssignCompanyMembers(proyectoGuardado, owner);
        }

        return convertirADTO(proyectoGuardado);
    }

    @Transactional(readOnly = true)
    public Page<ProyectoResponseDTO> listarProyectos(Pageable pageable) {
        return proyectoRepository.findAll(pageable)
                .map(this::convertirADTO);
    }

    @Transactional(readOnly = true)
    public ProyectoResponseDTO obtenerProyectoPorId(String id) {
        Proyecto proyecto = proyectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
        return convertirADTO(proyecto);
    }

    @Transactional(readOnly = true)
    public Page<ProyectoResponseDTO> busquedaAvanzada(String texto, Pageable pageable) {
        return proyectoRepository.busquedaAvanzada(texto, pageable)
                .map(this::convertirADTO);
    }
    
    @Transactional(readOnly = true)
    public Page<ProyectoResponseDTO> search(
            String code, String name, String statusStr, 
            LocalDateTime startDateFrom, LocalDateTime startDateTo,
            LocalDateTime endDateFrom, LocalDateTime endDateTo,
            String category, String icon, Pageable pageable) {
        
        return proyectoRepository.search(code, name, statusStr, 
             startDateFrom, startDateTo, endDateFrom, endDateTo, category, icon, pageable)
                .map(this::convertirADTO);
    }

    @Transactional
    public ProyectoResponseDTO actualizarProyecto(String id, ProyectoRequestDTO requestDTO) {
        Proyecto proyecto = proyectoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        boolean wasShared = proyecto.getIsShared();

        if (requestDTO.name() != null) proyecto.setName(requestDTO.name());
        if (requestDTO.description() != null) proyecto.setDescription(requestDTO.description());
        if (requestDTO.icon() != null) proyecto.setIcon(requestDTO.icon());
        if (requestDTO.status() != null) proyecto.setStatus(requestDTO.status());
        if (requestDTO.startDate() != null) proyecto.setStartDate(requestDTO.startDate());
        if (requestDTO.endDate() != null) proyecto.setEndDate(requestDTO.endDate());
        if (requestDTO.category() != null) proyecto.setCategory(requestDTO.category());
        if (requestDTO.isShared() != null) proyecto.setIsShared(requestDTO.isShared());

        if (requestDTO.companyId() != null) {
            Empresa company = empresaRepository.findById(requestDTO.companyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));
            proyecto.setCompany(company);
        }

        Proyecto proyectoActualizado = proyectoRepository.save(proyecto);

        if (!wasShared && proyecto.getIsShared() && proyecto.getCompany() != null) {
            autoAssignCompanyMembers(proyectoActualizado, proyecto.getOwner());
        }

        return convertirADTO(proyectoActualizado);
    }

    @Transactional
    public void eliminarProyecto(String id) {
        if (!proyectoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Proyecto no encontrado");
        }
        projectMemberRepository.deleteByProject_Id(id);
        proyectoRepository.deleteById(id);
    }

    private void autoAssignCompanyMembers(Proyecto proyecto, Usuario owner) {
        List<Usuario> companyUsers = usuarioRepository.findByCompanyId(proyecto.getCompany().getId());

        for (Usuario user : companyUsers) {
            if (!user.getId().equals(owner.getId())) {
                if (!projectMemberRepository.existsByUser_IdAndProject_Id(user.getId(), proyecto.getId())) {
                    ProjectMember member = new ProjectMember();
                    member.setUser(user);
                    member.setProject(proyecto);
                    projectMemberRepository.save(member);
                }
            }
        }
    }

    private ProyectoResponseDTO convertirADTO(Proyecto proyecto) {
        String ownerId = proyecto.getOwner() != null ? proyecto.getOwner().getId() : null;
        String ownerName = proyecto.getOwner() != null ? 
            proyecto.getOwner().getFirstName() + " " + proyecto.getOwner().getLastName() : null;
        String ownerEmail = proyecto.getOwner() != null ? proyecto.getOwner().getEmail() : null;
        String companyId = proyecto.getCompany() != null ? proyecto.getCompany().getId() : null;
        String companyName = proyecto.getCompany() != null ? proyecto.getCompany().getName() : null;

        return new ProyectoResponseDTO(
            proyecto.getId(),
            proyecto.getCode(),
            proyecto.getName(),
            proyecto.getDescription(),
            proyecto.getIcon(),
            proyecto.getStatus(),
            proyecto.getStartDate(),
            proyecto.getEndDate(),
            proyecto.getCategory(),
            proyecto.getIsShared(),
            ownerId,
            ownerName,
            ownerEmail,
            companyId,
            companyName
        );
    }
}

