package com.aleyleo.backend.dto;

import com.aleyleo.backend.entity.EstadoPedido;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
        Long id,
        LocalDateTime fecha,
        Integer total,
        String direccion,
        EstadoPedido estado,
        String cliente,
        List<DetalleResponse> detalles
) {
}
