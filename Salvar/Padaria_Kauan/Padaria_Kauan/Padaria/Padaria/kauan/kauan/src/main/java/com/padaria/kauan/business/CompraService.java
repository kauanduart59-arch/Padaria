package com.padaria.kauan.business;

import com.padaria.kauan.dto.CompraRequestDTO;
import com.padaria.kauan.infrastructure.entitys.CompradeProduto;
import com.padaria.kauan.infrastructure.entitys.Padaria;
import com.padaria.kauan.infrastructure.entitys.Usuario;
import com.padaria.kauan.repository.CompraRepository;
import com.padaria.kauan.repository.PadariaRepository;
import com.padaria.kauan.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompraService {

    private final CompraRepository compraRepository;
    private final UsuarioRepository usuarioRepository;
    private final PadariaRepository padariaRepository;


    public CompradeProduto criarCompraComDTO(CompraRequestDTO dto) {

        Usuario usuario = usuarioRepository.findById(Long.valueOf(dto.getUsuarioId()))
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));


        List<Padaria> produtos = dto.getProdutos().stream()
                .map(p -> padariaRepository.findById(p.getId())
                        .orElseThrow(() -> new RuntimeException("Produto não encontrado")))
                .collect(Collectors.toList());


        CompradeProduto compradeproduto = new CompradeProduto();
        compradeproduto.setUsuario(usuario);
        compradeproduto.setProdutos(produtos);
        compradeproduto.setDataCompra(LocalDateTime.now());

        return compraRepository.save(compradeproduto);
    }

    public Double calcularValorTotal(List<Padaria> produtos) {
        return produtos.stream()
                .mapToDouble(Padaria::getPreco)
                .sum();
    }
}
