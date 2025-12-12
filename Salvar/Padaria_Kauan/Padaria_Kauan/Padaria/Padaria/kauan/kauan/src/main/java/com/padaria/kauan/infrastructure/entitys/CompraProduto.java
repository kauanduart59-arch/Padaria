package com.padaria.kauan.infrastructure.entitys;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_compra_produto")
public class CompraProduto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeProduto;

    private int quantidade;

    private double preco;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compra_id")
    private CompradeProduto compra;

    // ===== Getters e Setters =====

    public Long getId() {
        return id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public CompradeProduto getCompra() {
        return compra;
    }

    public void setCompra(CompradeProduto compra) {
        this.compra = compra;
    }
}
