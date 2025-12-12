package com.padaria.kauan.repository;

import com.padaria.kauan.infrastructure.entitys.CompradeProduto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompraRepository extends JpaRepository<CompradeProduto, Long> {
}
