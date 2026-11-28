package com.platinum.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.platinum.backend.models.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

}
