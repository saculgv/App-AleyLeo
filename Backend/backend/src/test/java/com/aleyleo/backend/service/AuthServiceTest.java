package com.aleyleo.backend.service;

import com.aleyleo.backend.dto.AuthResponse;
import com.aleyleo.backend.dto.LoginRequest;
import com.aleyleo.backend.dto.RegistroRequest;
import com.aleyleo.backend.entity.Usuario;
import com.aleyleo.backend.exception.CorreoDuplicadoException;
import com.aleyleo.backend.exception.CredencialesInvalidasException;
import com.aleyleo.backend.repository.UsuarioRepository;
import com.aleyleo.backend.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void registrarCreaClienteConClaveEncriptada() {
        when(usuarioRepository.existsByMail("ana@correo.cl")).thenReturn(false);
        when(passwordEncoder.encode("secreta1")).thenReturn("hash");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(i -> i.getArgument(0));
        when(jwtService.generarToken(any(Usuario.class))).thenReturn("token");

        AuthResponse respuesta = authService.registrar(
                new RegistroRequest("Ana", "ANA@correo.cl", "secreta1", "Calle 1"));

        assertEquals("CLIENTE", respuesta.rol());
        assertEquals("ana@correo.cl", respuesta.mail());
        assertEquals("token", respuesta.token());
    }

    @Test
    void registrarConCorreoExistenteFalla() {
        when(usuarioRepository.existsByMail("ana@correo.cl")).thenReturn(true);

        assertThrows(CorreoDuplicadoException.class, () -> authService.registrar(
                new RegistroRequest("Ana", "ana@correo.cl", "secreta1", "Calle 1")));

        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void loginCorrectoEntregaToken() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Ana");
        usuario.setMail("ana@correo.cl");
        usuario.setPassword("hash");
        usuario.setDireccion("Calle 1");
        usuario.setRol("CLIENTE");

        when(usuarioRepository.findByMail("ana@correo.cl")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("secreta1", "hash")).thenReturn(true);
        when(jwtService.generarToken(usuario)).thenReturn("token");

        AuthResponse respuesta = authService.login(new LoginRequest("ana@correo.cl", "secreta1"));

        assertEquals("token", respuesta.token());
    }

    @Test
    void loginConClaveIncorrectaFalla() {
        Usuario usuario = new Usuario();
        usuario.setMail("ana@correo.cl");
        usuario.setPassword("hash");

        when(usuarioRepository.findByMail("ana@correo.cl")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("mala", "hash")).thenReturn(false);

        assertThrows(CredencialesInvalidasException.class,
                () -> authService.login(new LoginRequest("ana@correo.cl", "mala")));
    }
}
