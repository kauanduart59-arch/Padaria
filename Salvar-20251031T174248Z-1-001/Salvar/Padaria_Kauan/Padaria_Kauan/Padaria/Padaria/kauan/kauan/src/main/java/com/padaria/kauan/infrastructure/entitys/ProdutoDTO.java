package com.padaria.kauan.infrastructure.entitys;

import jakarta.persistence.*;

@Entity
public class ProdutoDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private Double preco;

    @ManyToOne
    @JoinColumn(name = "compra_id")
    private CompradeProduto compra;

    // ===== Getters e Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public CompradeProduto getCompra() {
        return compra;
    }

    public void setCompra(CompradeProduto compra) {
        this.compra = compra;
    }
}
