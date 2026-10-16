package com.cefet.jogocartastrabalho.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cefet.jogocartastrabalho.entity.MonstroSimbolo;

public interface MonstroSimboloRepository extends JpaRepository<MonstroSimbolo, Long>{
	List<MonstroSimbolo> findBySimboloId(Long simboloId);
	
	List<MonstroSimbolo> findByMonstroId(Long monstroId);
}