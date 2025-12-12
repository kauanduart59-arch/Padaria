package com.padaria.kauan.controller;

import com.padaria.kauan.dto.CompraRequestDTO;
import com.padaria.kauan.business.CompraService;
import com.padaria.kauan.infrastructure.entitys.CompradeProduto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compras")
@RequiredArgsConstructor
public class CompraController {

    private final CompraService compraService;

    @PostMapping
    public ResponseEntity<CompradeProduto> realizarCompra(@RequestBody CompraRequestDTO dto) {
        CompradeProduto novaCompra = compraService.criarCompraComDTO(dto);
        return ResponseEntity.ok(novaCompra);
    }
}
