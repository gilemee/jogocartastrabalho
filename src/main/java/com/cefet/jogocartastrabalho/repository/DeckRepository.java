package com.cefet.jogocartastrabalho.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cefet.jogocartastrabalho.entity.Deck;

public interface DeckRepository extends JpaRepository<Deck, Long>{
	List<Deck> findByUsuarioId(Long usuarioId); 
	
	boolean existsByNomeAndUsuarioId(String nome, Long usuarioId);
	
	boolean existsByNomeAndUsuarioIdAndIdNot(String nome, Long usuarioId, Long id);
}