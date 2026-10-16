package com.cefet.jogocartastrabalho.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_arquivo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Arquivo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String nomeOriginal;
	
	@Column(nullable = false)
	private String nomeArmazenado;
	
	@Column(nullable = false)
	private String tipo;
	
	@Column(nullable = false)
	private Long tamanho;
	
	@Column(nullable = false)
	private String caminho;
    
    @Column(nullable = false)
    private String url;    
}
