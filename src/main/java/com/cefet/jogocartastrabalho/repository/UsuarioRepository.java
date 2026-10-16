package com.cefet.jogocartastrabalho.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cefet.jogocartastrabalho.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{	
	
	boolean existsByLogin(String login);
	boolean existsByLoginAndIdNot(String login, Long id);
	
	Usuario findByLoginAndSenha(String login, String senha);

	Usuario findByLogin(String login);


}