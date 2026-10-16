
package com.cefet.jogocartastrabalho.dto;

import com.cefet.jogocartastrabalho.entity.Usuario;
import lombok.Getter;

@Getter
public class AutenticacaoResponseDTO {
    private String token;

    public AutenticacaoResponseDTO(Usuario usuario, String token) {
        this.token = token;
    }
}
