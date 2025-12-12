package com.padaria.kauan.repository;

import com.padaria.kauan.infrastructure.entitys.Padaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PadariaRepository extends JpaRepository<Padaria, Long> {
    Optional<Padaria> findByNome(String nome);
}
