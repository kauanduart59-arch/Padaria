package com.padaria.kauan.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tb_compra")
public class Compra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "tb_compra_produto",
            joinColumns = @JoinColumn(name = "compra_id"),
            inverseJoinColumns = @JoinColumn(name = "padaria_id")
    )
    @Builder.Default
    private List<Padaria> produtos = new ArrayList<>();
    // --- FIM DA CORREÇÃO (Seu código original mantido aqui) ---


    @Column(name = "data_compra")
    private LocalDateTime dataCompra;

    @Column(name = "valor_total", nullable = false)
    private Double valorTotal;
}