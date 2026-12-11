package com.aleyleo.backend.repository;

import com.aleyleo.backend.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByUsuarioMailOrderByIdDesc(String mail);

    List<Pedido> findAllByOrderByIdDesc();
}
