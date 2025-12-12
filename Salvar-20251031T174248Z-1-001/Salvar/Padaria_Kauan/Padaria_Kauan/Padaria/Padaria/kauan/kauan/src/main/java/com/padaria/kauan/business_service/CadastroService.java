package com.padaria.kauan.business_service;

import com.padaria.kauan.infrastructure.entitys.Cadastro;
import com.padaria.kauan.repository.CadastroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CadastroService {

    private final CadastroRepository repository;


    public CadastroService(CadastroRepository repository) {
        this.repository = repository;
    }

    //método de salvar
    public Cadastro salvar(Cadastro cadastro) {
        return repository.save(cadastro);
    }
    //método de trazer o banco
    public List<Cadastro>listarTodos(){
        return repository.findAll();

    }

}

