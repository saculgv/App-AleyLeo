package com.aleyleo.backend.service;

import com.aleyleo.backend.dto.AuthResponse;
import com.aleyleo.backend.dto.LoginRequest;
import com.aleyleo.backend.dto.RegistroRequest;
import com.aleyleo.backend.entity.Usuario;
import com.aleyleo.backend.exception.CorreoDuplicadoException;
import com.aleyleo.backend.exception.CredencialesInvalidasException;
import com.aleyleo.backend.repository.UsuarioRepository;
import com.aleyleo.backend.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse registrar(RegistroRequest request) {
        String mail = request.mail().trim().toLowerCase();

        if (usuarioRepository.existsByMail(mail)) {
            throw new CorreoDuplicadoException("Ese correo ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(request.nombre().trim());
        usuario.setMail(mail);
        usuario.setPassword(passwordEncoder.encode(request.password()));
        usuario.setDireccion(request.direccion().trim());
        usuario.setRol("CLIENTE");

        return respuesta(usuarioRepository.save(usuario));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByMail(request.mail().trim().toLowerCase())
                .orElseThrow(() -> new CredencialesInvalidasException("Correo o contraseña incorrectos"));

        if (!passwordEncoder.matches(request.password(), usuario.getPassword())) {
            throw new CredencialesInvalidasException("Correo o contraseña incorrectos");
        }

        return respuesta(usuario);
    }

    private AuthResponse respuesta(Usuario usuario) {
        return new AuthResponse(
                jwtService.generarToken(usuario),
                usuario.getId(),
                usuario.getNombre(),
                usuario.getMail(),
                usuario.getDireccion(),
                usuario.getRol());
    }
}
