package com.padaria.kauan.PadariaService;

import com.padaria.kauan.infrastructure.entitys.Padaria;
import com.padaria.kauan.repository.PadariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PadariaService {

    @Autowired
    private PadariaRepository repository;

    public List<Padaria> listarTodos() {
        return repository.findAll();
    }

    public Optional<Padaria> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Optional<Padaria> buscarPorNome(String nome) {
        return repository.findByNome(nome);
    }

    public Padaria salvar(Padaria padaria) {
        return repository.save(padaria);
    }

    public Padaria atualizar(Long id, Padaria padariaAtualizado) {
        return repository.findById(id)
                .map(padariaExistente -> {
                    padariaExistente.setNome(padariaAtualizado.getNome());
                    padariaExistente.setPreco(padariaAtualizado.getPreco());
                    // atualize outros campos se tiver
                    return repository.save(padariaExistente);
                })
                .orElseThrow(() -> new RuntimeException("Produto não encontrado para atualização com id: " + id));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
