package com.cefet.jogocartastrabalho.dto;

import com.cefet.jogocartastrabalho.entity.Monstro;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MonstroResponseDTO {

	private Long id;
	private String nome;
	private Integer vidaBase;
	private Integer ataqueBase;
	private Integer magiaBase;
	private Integer pontosPorDerrota;
	private Long origemEvolucaoId;
	private Long elemento1Id;
	private Long elemento2Id;
	private String urlImagem;

	public MonstroResponseDTO(Monstro monstro) {
		this.id = monstro.getId();
		this.nome = monstro.getNome();
		this.vidaBase = monstro.getVidaBase();
		this.ataqueBase = monstro.getAtaqueBase();
		this.magiaBase = monstro.getMagiaBase();
		this.pontosPorDerrota = monstro.getPontosPorDerrota();
		
		if (monstro.getOrigemEvolucao() != null) {
			this.origemEvolucaoId = monstro.getOrigemEvolucao().getId();
		}
		
		this.elemento1Id = monstro.getElemento1().getId();
		
		if (monstro.getElemento2() != null) {
			this.elemento2Id = monstro.getElemento2().getId();
		}

		this.urlImagem = monstro.getUrlImagem();
	}

}