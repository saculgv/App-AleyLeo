package com.aleyleo.backend.dto;

import jakarta.validation.constraints.NotNull;

public record StockRequest(
        @NotNull(message = "La cantidad es obligatoria") Integer cantidad
) {
}
