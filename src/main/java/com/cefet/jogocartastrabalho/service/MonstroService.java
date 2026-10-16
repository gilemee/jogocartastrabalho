package com.cefet.jogocartastrabalho.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.cefet.jogocartastrabalho.dto.MonstroResponseDTO;
import com.cefet.jogocartastrabalho.entity.Monstro;
import com.cefet.jogocartastrabalho.entity.MonstroSimbolo;
import com.cefet.jogocartastrabalho.exception.ResourceNotFoundException;
import com.cefet.jogocartastrabalho.repository.MonstroRepository;
import com.cefet.jogocartastrabalho.repository.MonstroSimboloRepository;

@Service
public class MonstroService {
	@Autowired
	private MonstroRepository monstroRepository;
	@Autowired
	private MonstroSimboloRepository monstroSimboloRepository;
	
	@Transactional(readOnly = true)
	public List<MonstroResponseDTO> listar() {
		List<Monstro> monstros = monstroRepository.findAll();
		return monstros.stream().map(MonstroResponseDTO::new).toList();
	}
	
    @Transactional(readOnly = true)
    public MonstroResponseDTO buscarPorId(Long id) {
    	Monstro monstro = monstroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Monstro não encontrado. Id: " + id));

        return new MonstroResponseDTO(monstro);
    }
    
    public List<MonstroResponseDTO> buscarPorElementoId(Long elementoId) {
    	List<Monstro> monstros = monstroRepository.findByElemento1Id(elementoId);
    	monstros.addAll(monstroRepository.findByElemento2Id(elementoId));
    	
		return monstros.stream().map(MonstroResponseDTO::new).toList();
    }
    
    public List<MonstroResponseDTO> buscarPorSimboloId(Long simboloId) {
    	List<MonstroSimbolo> monstroSimbolos = monstroSimboloRepository.findBySimboloId(simboloId);
    	List<Monstro> monstros = new ArrayList<Monstro>();
    	
    	for (MonstroSimbolo monstroSimbolo : monstroSimbolos) {
			monstros.add(monstroRepository.findById(monstroSimbolo.getMonstro().getId()).orElse(null));
		}
    	
		return monstros.stream().map(MonstroResponseDTO::new).toList();
    }
}
