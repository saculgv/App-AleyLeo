package com.aleyleo.backend.controller;

import com.aleyleo.backend.dto.EstadoRequest;
import com.aleyleo.backend.dto.PedidoRequest;
import com.aleyleo.backend.dto.PedidoResponse;
import com.aleyleo.backend.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> crear(Authentication autenticacion,
                                                @Valid @RequestBody PedidoRequest request) {
        PedidoResponse pedido = pedidoService.crear(autenticacion.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @GetMapping("/mios")
    public List<PedidoResponse> listarMios(Authentication autenticacion) {
        return pedidoService.listarMios(autenticacion.getName());
    }

    @GetMapping
    public List<PedidoResponse> listarTodos() {
        return pedidoService.listarTodos();
    }

    @PatchMapping("/{id}/estado")
    public PedidoResponse cambiarEstado(@PathVariable Long id,
                                        @Valid @RequestBody EstadoRequest request) {
        return pedidoService.cambiarEstado(id, request.estado());
    }
}
