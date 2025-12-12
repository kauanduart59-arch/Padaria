package com.padaria.kauan.dto;

import com.padaria.kauan.infrastructure.entitys.ProdutoDTO;

import java.util.List;


public class CompraRequestDTO {

    private Long usuarioId;
    private List<ProdutoDTO> produtos;

    public Long getUsuarioId() {
        return usuarioId;
    }

    public List<ProdutoDTO> getProdutos() {
        return produtos;
    }
}