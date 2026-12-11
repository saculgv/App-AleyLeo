package com.aleyleo.backend.dto;

import com.aleyleo.backend.entity.EstadoPedido;
import jakarta.validation.constraints.NotNull;

public record EstadoRequest(
        @NotNull(message = "El estado es obligatorio") EstadoPedido estado
) {
}
