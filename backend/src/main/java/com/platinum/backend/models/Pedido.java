package com.platinum.backend.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;

@Entity 
@Getter 
public class Pedido {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int clienteId;

    @OneToMany(mappedBy = "pedido", orphanRemoval = true)
    private List<ItemPedido> itens = new ArrayList<>();
}
