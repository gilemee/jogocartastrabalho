package com.cefet.jogocartastrabalho.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cefet.jogocartastrabalho.entity.Elemento;

public interface ElementoRepository extends JpaRepository<Elemento, Long>{
	
}