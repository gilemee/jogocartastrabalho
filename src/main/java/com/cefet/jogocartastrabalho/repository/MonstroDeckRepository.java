package com.cefet.jogocartastrabalho.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cefet.jogocartastrabalho.entity.MonstroDeck;

public interface MonstroDeckRepository extends JpaRepository<MonstroDeck, Long>{
	List<MonstroDeck> findByDeckId(Long deckId);
	
	void deleteByDeckId(Long deckId);
}