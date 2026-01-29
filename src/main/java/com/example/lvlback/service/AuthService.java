package com.example.lvlback.service;

import com.example.lvlback.dto.request.UsuarioLoginRequestDTO;
import com.example.lvlback.dto.request.UsuarioRequestDTO;
import com.example.lvlback.dto.response.AuthResponseDTO;
import com.example.lvlback.dto.response.EmpresaResponseDTO;
import com.example.lvlback.dto.response.RolResponseDTO;
import com.example.lvlback.dto.response.UsuarioResponseDTO;
import com.example.lvlback.entity.Usuario;
import com.example.lvlback.exception.ResourceNotFoundException;
import com.example.lvlback.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UsuarioService usuarioService;

    public AuthResponseDTO iniciarSesion(UsuarioLoginRequestDTO requestDTO) {

        Usuario usuario = usuarioRepository.findByEmail(requestDTO.email())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        requestDTO.email(),
                        requestDTO.password()));

        String token = jwtService.generarToken(requestDTO.email());

        UsuarioResponseDTO usuarioDTO = convertirUsuarioADTO(usuario);

        return new AuthResponseDTO(token, usuarioDTO);
    }
    
    public AuthResponseDTO registrar(UsuarioRequestDTO requestDTO) {
        UsuarioResponseDTO usuarioDTO = usuarioService.crearUsuario(requestDTO);
        String token = jwtService.generarToken(usuarioDTO.email());
        return new AuthResponseDTO(token, usuarioDTO);
    }

    public UsuarioResponseDTO obtenerPerfil(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        return convertirUsuarioADTO(usuario);
    }

    private UsuarioResponseDTO convertirUsuarioADTO(Usuario usuario) {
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

