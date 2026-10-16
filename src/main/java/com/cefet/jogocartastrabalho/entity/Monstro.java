package com.cefet.jogocartastrabalho.entity;

import org.springframework.beans.factory.annotation.Value;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_monstro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Monstro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200, unique = true)
    private String nome;

    @Column(nullable = false)
    private Integer vidaBase;

    @Column(nullable = false)
    private Integer ataqueBase;

    @Column(nullable = false)
    private Integer magiaBase;
    
    @Value("${some.key:1}")
    @Column(nullable = false)
    private Integer pontosPorDerrota;
    
    @ManyToOne
    @JoinColumn(name = "origem_evolucao_id", nullable = true)
    private Monstro origemEvolucao;
    
    @ManyToOne
    @JoinColumn(name = "elemento1_id", nullable = false)
    private Elemento elemento1;        
    
    @ManyToOne
    @JoinColumn(name = "elemento2_id", nullable = true)
    private Elemento elemento2;    
    
    @Column(nullable = false)
    private String urlImagem;

}