package com.padaria.kauan.repository;

import com.padaria.kauan.infrastructure.entitys.Cadastro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CadastroRepository extends JpaRepository<Cadastro, Long> {
}

