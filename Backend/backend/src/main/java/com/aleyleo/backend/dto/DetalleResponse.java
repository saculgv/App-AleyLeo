package com.aleyleo.backend.dto;

public record DetalleResponse(
        Long productoId,
        String productoNombre,
        Integer cantidad,
        Integer precioUnitario
) {
}
