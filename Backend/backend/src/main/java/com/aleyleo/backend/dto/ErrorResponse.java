package com.aleyleo.backend.dto;

public record ErrorResponse(
        int status,
        String mensaje
) {
}
