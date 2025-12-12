package com.padaria.kauan.controller;

import com.padaria.kauan.PadariaService.PadariaService;
import com.padaria.kauan.infrastructure.entitys.Padaria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/padaria")
public class PadariaController {

    @Autowired
    private PadariaService service;

    @GetMapping
    public List<Padaria> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Padaria> buscarPorId(@PathVariable Long id) {
        Optional<Padaria> padaria = service.buscarPorId(id);
        return padaria.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<Padaria> buscarPorNome(@RequestParam String nome) {
        Optional<Padaria> padaria = service.buscarPorNome(nome);
        return padaria.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Padaria> salvar(@RequestBody Padaria produto) {
        Padaria salvo = service.salvar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Padaria> atualizar(@PathVariable Long id, @RequestBody Padaria produtoAtualizado) {
        Padaria atualizado = service.atualizar(id, produtoAtualizado);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
