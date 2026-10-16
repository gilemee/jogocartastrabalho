package com.cefet.jogocartastrabalho.dto;

import com.cefet.jogocartastrabalho.entity.Elemento;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ElementoResponseDTO {

    private Long id;
    private String nome;

    public ElementoResponseDTO(Elemento elemento) {
        this.id = elemento.getId();
        this.nome = elemento.getNome();
    }

}