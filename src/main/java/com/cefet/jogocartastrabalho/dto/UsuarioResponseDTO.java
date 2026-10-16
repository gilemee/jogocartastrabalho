package com.cefet.jogocartastrabalho.dto;

import com.cefet.jogocartastrabalho.entity.Usuario;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UsuarioResponseDTO {

	private Long id;
	private String login;
	private String perfil;
	private Long fotoId;

	public UsuarioResponseDTO(Usuario usuario) {
		this.id = usuario.getId();
		this.login = usuario.getLogin();
		this.perfil = usuario.getPerfil().name();
		if (usuario.getFoto() != null) {
			this.fotoId = usuario.getFoto().getId();
		} else {
			this.fotoId = null;
		}
	}
}