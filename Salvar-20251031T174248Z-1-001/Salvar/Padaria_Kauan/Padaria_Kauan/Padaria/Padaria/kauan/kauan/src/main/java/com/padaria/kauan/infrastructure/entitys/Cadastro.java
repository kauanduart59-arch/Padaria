package com.padaria.kauan.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "cadastros")
@Entity
@Getter
@Setter

public class Cadastro {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column (name = "nome")
    private String nome;

    @Column(name = "idade")
    private Integer idade;


}

