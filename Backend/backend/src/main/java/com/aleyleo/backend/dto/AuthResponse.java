package com.aleyleo.backend.dto;

public record AuthResponse(
        String token,
        Long id,
        String nombre,
        String mail,
        String direccion,
        String rol
) {
}
