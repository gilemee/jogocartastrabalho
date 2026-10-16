package com.cefet.jogocartastrabalho.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cefet.jogocartastrabalho.entity.Monstro;

public interface MonstroRepository extends JpaRepository<Monstro, Long>{
	List<Monstro> findByElemento1Id(Long idElemento1);
	
	List<Monstro> findByElemento2Id(Long idElemento2);
}