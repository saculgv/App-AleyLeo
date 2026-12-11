package com.aleyleo.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductoRequest(
        @NotBlank(message = "El nombre es obligatorio") String nombre,
        String descripcion,
        String materiales,
        @NotNull(message = "El precio es obligatorio") @Min(value = 0, message = "El precio no puede ser negativo") Integer precio,
        @NotNull(message = "El stock es obligatorio") @Min(value = 0, message = "El stock no puede ser negativo") Integer stock,
        String emoji,
        @NotNull(message = "La categoría es obligatoria") Long categoriaId
) {
}
