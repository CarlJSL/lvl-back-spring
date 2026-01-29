package com.example.lvlback.service;

import com.example.lvlback.dto.request.UsuarioRequestDTO;
import com.example.lvlback.dto.response.EmpresaResponseDTO;
import com.example.lvlback.dto.response.RolResponseDTO;
import com.example.lvlback.dto.response.UsuarioResponseDTO;
import com.example.lvlback.entity.Empresa;
import com.example.lvlback.entity.Rol;
import com.example.lvlback.entity.Usuario;
import com.example.lvlback.repository.EmpresaRepository;
import com.example.lvlback.repository.RolRepository;
import com.example.lvlback.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final EmpresaRepository empresaRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponseDTO crearUsuario(UsuarioRequestDTO request) {
        if (usuarioRepository.findByEmail(request.email()).isPresent()) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        Usuario usuario = new Usuario();
        mapRequestToEntity(request, usuario);
        usuario.setPassword(passwordEncoder.encode(request.password()));

        Usuario guardado = usuarioRepository.save(usuario);
        return mapEntityToResponse(guardado);
    }

    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> listarUsuarios(Pageable pageable) {
        return usuarioRepository.findAll(pageable)
                .map(this::mapEntityToResponse);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO obtenerUsuarioPorId(String id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con ID: " + id));
        return mapEntityToResponse(usuario);
    }

    @Transactional
    public UsuarioResponseDTO actualizarUsuario(String id, UsuarioRequestDTO request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con ID: " + id));

        if (!usuario.getEmail().equals(request.email()) &&
                usuarioRepository.findByEmail(request.email()).isPresent()) {
            throw new IllegalArgumentException("El email ya está en uso por otro usuario");
        }

        mapRequestToEntity(request, usuario);
        
        if (request.password() != null && !request.password().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(request.password()));
        }

        Usuario actualizado = usuarioRepository.save(usuario);
        return mapEntityToResponse(actualizado);
    }

    @Transactional
    public UsuarioResponseDTO actualizarPerfil(String email, UsuarioRequestDTO request) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
        
        if (request.firstName() != null) usuario.setFirstName(request.firstName());
        if (request.lastName() != null) usuario.setLastName(request.lastName());
        if (request.phoneNumber() != null) usuario.setPhoneNumber(request.phoneNumber());
        
        return mapEntityToResponse(usuarioRepository.save(usuario));
    }
    
    @Transactional
    public void actualizarFotoPerfil(String email, String url) {
         Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
         usuario.setProfileImage(url);
         usuarioRepository.save(usuario);
    }
    
    @Transactional
    public void eliminarFotoPerfil(String email) {
         Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
         usuario.setProfileImage(null);
         usuarioRepository.save(usuario);
    }

    @Transactional
    public void eliminarUsuario(String id) {
        if (!usuarioRepository.existsById(id)) {
            throw new EntityNotFoundException("Usuario no encontrado con ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    private void mapRequestToEntity(UsuarioRequestDTO request, Usuario usuario) {
        usuario.setEmail(request.email());
        usuario.setFirstName(request.firstName());
        usuario.setLastName(request.lastName());
        usuario.setPhoneNumber(request.phoneNumber());
        usuario.setProfileImage(request.profileImage());

        if (request.roleId() != null) {
            Rol rol = rolRepository.findById(request.roleId())
                    .orElseThrow(() -> new EntityNotFoundException("Rol no encontrado con ID: " + request.roleId()));
            usuario.setRole(rol);
        } else if (usuario.getRole() == null) {
            Rol rol = rolRepository.findByName("USER").or(() -> rolRepository.findByName("User"))
                    .orElseGet(() -> rolRepository.findAll().stream().findFirst().orElse(null));
            usuario.setRole(rol);
        }

        if (request.companyId() != null) {
            Empresa empresa = empresaRepository.findById(request.companyId())
                    .orElseThrow(() -> new EntityNotFoundException("Empresa no encontrada con ID: " + request.companyId()));
            usuario.setCompany(empresa);
        }
    }

    private UsuarioResponseDTO mapEntityToResponse(Usuario usuario) {
        RolResponseDTO rolDTO = null;
        if (usuario.getRole() != null) {
            rolDTO = new RolResponseDTO(
                usuario.getRole().getId(),
                usuario.getRole().getName(),
                usuario.getRole().getDescription()
            );
        }

        EmpresaResponseDTO empresaDTO = null;
        if (usuario.getCompany() != null) {
            empresaDTO = new EmpresaResponseDTO(
                usuario.getCompany().getId(),
                usuario.getCompany().getName(),
                usuario.getCompany().getLogo(),
                usuario.getCompany().getAddress(),
                usuario.getCompany().getPhone(),
                usuario.getCompany().getWebsite()
            );
        }

        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getEmail(),
            usuario.getFirstName(),
            usuario.getLastName(),
            usuario.getPhoneNumber(),
            usuario.getProfileImage(),
            rolDTO,
            empresaDTO
        );
    }
}

