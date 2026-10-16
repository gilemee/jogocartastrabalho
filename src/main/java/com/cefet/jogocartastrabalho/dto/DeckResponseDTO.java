package com.cefet.jogocartastrabalho.dto;

import java.util.List;

import com.cefet.jogocartastrabalho.entity.Deck;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DeckResponseDTO {

    private Long id;
    private String nome;
    private Long usuarioId;
    private List<Long> monstrosId;

    public DeckResponseDTO(Deck deck, List<Long> monstrosId) {
        this.id = deck.getId();
        this.nome = deck.getNome();
        this.usuarioId = deck.getUsuario().getId();
        this.monstrosId = monstrosId;
    }

}